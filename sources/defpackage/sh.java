package defpackage;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class sh implements View.OnClickListener {
    public final byte a = 1;
    public final int[] b;
    public final Object c;
    public final Object d;
    public final KeyEvent.Callback e;
    public final ViewGroup f;
    public final Object h;
    public final Object n;
    public final Object r;

    public sh(FrameLayout frameLayout, iwb iwbVar, vy0 vy0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, nf7 nf7Var) {
        this.c = frameLayout;
        this.d = iwbVar;
        this.e = vy0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = nf7Var;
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
                iu3 iu3Var = (iu3) obj2;
                oo6 oo6Var = (oo6) obj;
                ((boolean[]) obj5)[0] = false;
                int i = iArr[0];
                jw3 jw3Var = (jw3) iu3Var.c;
                int i2 = iu3Var.a;
                int i3 = iu3Var.b;
                Editable text = jw3Var.getText();
                ?? obj6 = new Object();
                obj6.a |= 128;
                obj6.b = i2;
                obj6.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = (int) (dk.c(null, (by7) obj4, (by7) callback, (by7) viewGroup, (by7) obj3) / 1000);
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new xr4(text.subSequence(i2, i3).toString(), obj6, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                hw3 hw3Var = jw3Var.U1;
                if (hw3Var != null) {
                    hw3Var.o();
                }
                ((vy0) oo6Var.a).w0.run();
                return;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                iwb iwbVar = (iwb) obj4;
                vy0 vy0Var = (vy0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                nf7 nf7Var = (nf7) obj;
                if (!njc.h(njc.t0).p()) {
                    new m41(frameLayout, iwbVar).Q(2131624214, 36, bm.Q2(kh6.M0(2131748232, null), -1, 2, new vc((byte) 1), null)).j();
                    return;
                }
                wz5 I = wz5.I(vy0Var.c, iwbVar, frameLayout2);
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    I.b(0, strArr[i4], new cl7(iArr2, iArr[i4], nf7Var, (byte) 2), false);
                }
                I.i = (byte) 1;
                I.c0();
                return;
        }
    }

    public sh(boolean[] zArr, by7 by7Var, by7 by7Var2, by7 by7Var3, by7 by7Var4, iu3 iu3Var, int[] iArr, oo6 oo6Var) {
        this.c = zArr;
        this.d = by7Var;
        this.e = by7Var2;
        this.f = by7Var3;
        this.h = by7Var4;
        this.n = iu3Var;
        this.b = iArr;
        this.r = oo6Var;
    }
}
