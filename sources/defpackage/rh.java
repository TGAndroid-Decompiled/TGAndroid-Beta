package defpackage;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class rh implements View.OnClickListener {
    public final byte a = 1;
    public final int[] b;
    public final Object c;
    public final Object d;
    public final KeyEvent.Callback e;
    public final ViewGroup f;
    public final Object h;
    public final Object n;
    public final Object r;

    public rh(FrameLayout frameLayout, ewb ewbVar, vy0 vy0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, bf7 bf7Var) {
        this.c = frameLayout;
        this.d = ewbVar;
        this.e = vy0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = bf7Var;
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
                gu3 gu3Var = (gu3) obj2;
                xhd xhdVar = (xhd) obj;
                ((boolean[]) obj5)[0] = false;
                int i = iArr[0];
                hw3 hw3Var = (hw3) gu3Var.c;
                int i2 = gu3Var.a;
                int i3 = gu3Var.b;
                Editable text = hw3Var.getText();
                ?? obj6 = new Object();
                obj6.a |= 128;
                obj6.b = i2;
                obj6.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = (int) (ck.c(null, (ox7) obj4, (ox7) callback, (ox7) viewGroup, (ox7) obj3) / 1000);
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new vr4(text.subSequence(i2, i3).toString(), obj6, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                fw3 fw3Var = hw3Var.U1;
                if (fw3Var != null) {
                    fw3Var.l();
                }
                ((vy0) xhdVar.a).w0.run();
                return;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                ewb ewbVar = (ewb) obj4;
                vy0 vy0Var = (vy0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                bf7 bf7Var = (bf7) obj;
                if (!djc.h(djc.t0).p()) {
                    new m41(frameLayout, ewbVar).Q(2131624214, 36, am.Q2(jh6.M0(2131748224, null), -1, 2, new uc((byte) 1), null)).j();
                    return;
                }
                uz5 I = uz5.I(vy0Var.c, ewbVar, frameLayout2);
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    I.b(0, strArr[i4], new pk7(iArr2, iArr[i4], bf7Var, (byte) 2), false);
                }
                I.i = (byte) 1;
                I.c0();
                return;
        }
    }

    public rh(boolean[] zArr, ox7 ox7Var, ox7 ox7Var2, ox7 ox7Var3, ox7 ox7Var4, gu3 gu3Var, int[] iArr, xhd xhdVar) {
        this.c = zArr;
        this.d = ox7Var;
        this.e = ox7Var2;
        this.f = ox7Var3;
        this.h = ox7Var4;
        this.n = gu3Var;
        this.b = iArr;
        this.r = xhdVar;
    }
}
