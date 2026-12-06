package defpackage;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class mh implements View.OnClickListener {
    public final byte a = 1;
    public final int[] b;
    public final Object c;
    public final Object d;
    public final KeyEvent.Callback e;
    public final ViewGroup f;
    public final Object h;
    public final Object n;
    public final Object r;

    public mh(FrameLayout frameLayout, nvb nvbVar, qy0 qy0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, ie7 ie7Var) {
        this.c = frameLayout;
        this.d = nvbVar;
        this.e = qy0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = ie7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.r;
        Object obj2 = this.n;
        Object obj3 = this.h;
        int[] iArr = this.b;
        ViewGroup viewGroup = this.f;
        KeyEvent.Callback callback = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                eu3 eu3Var = (eu3) obj2;
                in6 in6Var = (in6) obj;
                ((boolean[]) obj5)[0] = false;
                int i = iArr[0];
                fw3 fw3Var = (fw3) eu3Var.c;
                int i2 = eu3Var.a;
                int i3 = eu3Var.b;
                Editable text = fw3Var.getText();
                ?? obj6 = new Object();
                obj6.a |= 128;
                obj6.b = i2;
                obj6.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = (int) (xj.c(null, (ww7) obj4, (ww7) callback, (ww7) viewGroup, (ww7) obj3) / 1000);
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new rr4(text.subSequence(i2, i3).toString(), obj6, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                dw3 dw3Var = fw3Var.U1;
                if (dw3Var != null) {
                    dw3Var.n();
                }
                ((qy0) in6Var.a).w0.run();
                return;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                nvb nvbVar = (nvb) obj4;
                qy0 qy0Var = (qy0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                ie7 ie7Var = (ie7) obj;
                if (!uic.h(uic.t0).p()) {
                    new h41(frameLayout, nvbVar).Q(2131624214, 36, ul.P2(fg6.M0(2131748241, null), -1, 2, new uc((byte) 1), null)).j();
                    return;
                }
                sy5 I = sy5.I(qy0Var.c, nvbVar, frameLayout2);
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    I.b(0, strArr[i4], new wj7(iArr2, iArr[i4], ie7Var, (byte) 2), false);
                }
                I.i = (byte) 1;
                I.c0();
                return;
        }
    }

    public mh(boolean[] zArr, ww7 ww7Var, ww7 ww7Var2, ww7 ww7Var3, ww7 ww7Var4, eu3 eu3Var, int[] iArr, in6 in6Var) {
        this.c = zArr;
        this.d = ww7Var;
        this.e = ww7Var2;
        this.f = ww7Var3;
        this.h = ww7Var4;
        this.n = eu3Var;
        this.b = iArr;
        this.r = in6Var;
    }
}
