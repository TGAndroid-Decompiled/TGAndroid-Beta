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

    public sh(FrameLayout frameLayout, rxb rxbVar, vy0 vy0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, yf7 yf7Var) {
        this.c = frameLayout;
        this.d = rxbVar;
        this.e = vy0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = yf7Var;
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
                uu3 uu3Var = (uu3) obj2;
                rjd rjdVar = (rjd) obj;
                ((boolean[]) obj5)[0] = false;
                int i = iArr[0];
                vw3 vw3Var = (vw3) uu3Var.c;
                int i2 = uu3Var.a;
                int i3 = uu3Var.b;
                Editable text = vw3Var.getText();
                ?? obj6 = new Object();
                obj6.a |= 128;
                obj6.b = i2;
                obj6.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = (int) (dk.c(null, (ly7) obj4, (ly7) callback, (ly7) viewGroup, (ly7) obj3) / 1000);
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new is4(text.subSequence(i2, i3).toString(), obj6, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                tw3 tw3Var = vw3Var.U1;
                if (tw3Var != null) {
                    tw3Var.e();
                }
                ((vy0) rjdVar.a).w0.run();
                return;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                rxb rxbVar = (rxb) obj4;
                vy0 vy0Var = (vy0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                yf7 yf7Var = (yf7) obj;
                if (!wkc.h(wkc.t0).p()) {
                    new m41(frameLayout, rxbVar).Q(2131624214, 36, bm.Q2(fi6.M0(2131748215, null), -1, 2, new vc((byte) 1), null)).j();
                    return;
                }
                q06 I = q06.I(vy0Var.c, rxbVar, frameLayout2);
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    I.b(0, strArr[i4], new ml7(iArr2, iArr[i4], yf7Var, (byte) 2), false);
                }
                I.i = (byte) 1;
                I.c0();
                return;
        }
    }

    public sh(boolean[] zArr, ly7 ly7Var, ly7 ly7Var2, ly7 ly7Var3, ly7 ly7Var4, uu3 uu3Var, int[] iArr, rjd rjdVar) {
        this.c = zArr;
        this.d = ly7Var;
        this.e = ly7Var2;
        this.f = ly7Var3;
        this.h = ly7Var4;
        this.n = uu3Var;
        this.b = iArr;
        this.r = rjdVar;
    }
}
