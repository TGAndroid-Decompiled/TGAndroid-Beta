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

    public sh(FrameLayout frameLayout, cyb cybVar, vy0 vy0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, eg7 eg7Var) {
        this.c = frameLayout;
        this.d = cybVar;
        this.e = vy0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = eg7Var;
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
                xu3 xu3Var = (xu3) obj2;
                ekd ekdVar = (ekd) obj;
                ((boolean[]) obj5)[0] = false;
                int i = iArr[0];
                yw3 yw3Var = (yw3) xu3Var.c;
                int i2 = xu3Var.a;
                int i3 = xu3Var.b;
                Editable text = yw3Var.getText();
                ?? obj6 = new Object();
                obj6.a |= 128;
                obj6.b = i2;
                obj6.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = (int) (dk.c(null, (ry7) obj4, (ry7) callback, (ry7) viewGroup, (ry7) obj3) / 1000);
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new ls4(text.subSequence(i2, i3).toString(), obj6, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                ww3 ww3Var = yw3Var.U1;
                if (ww3Var != null) {
                    ww3Var.e();
                }
                ((vy0) ekdVar.a).w0.run();
                return;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                cyb cybVar = (cyb) obj4;
                vy0 vy0Var = (vy0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                eg7 eg7Var = (eg7) obj;
                if (!ilc.h(ilc.t0).p()) {
                    new m41(frameLayout, cybVar).Q(2131624214, 36, bm.Q2(ki6.M0(2131748215, null), -1, 2, new vc((byte) 1), null)).j();
                    return;
                }
                v06 I = v06.I(vy0Var.c, cybVar, frameLayout2);
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    I.b(0, strArr[i4], new sl7(iArr2, iArr[i4], eg7Var, (byte) 2), false);
                }
                I.i = (byte) 1;
                I.c0();
                return;
        }
    }

    public sh(boolean[] zArr, ry7 ry7Var, ry7 ry7Var2, ry7 ry7Var3, ry7 ry7Var4, xu3 xu3Var, int[] iArr, ekd ekdVar) {
        this.c = zArr;
        this.d = ry7Var;
        this.e = ry7Var2;
        this.f = ry7Var3;
        this.h = ry7Var4;
        this.n = xu3Var;
        this.b = iArr;
        this.r = ekdVar;
    }
}
