package defpackage;

import android.text.Editable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
public final class gh implements View.OnClickListener {
    public final byte a = 1;
    public final int[] b;
    public final Object c;
    public final Object d;
    public final KeyEvent.Callback e;
    public final ViewGroup f;
    public final Object h;
    public final Object n;
    public final Object r;

    public gh(FrameLayout frameLayout, stb stbVar, ly0 ly0Var, FrameLayout frameLayout2, int[] iArr, String[] strArr, int[] iArr2, dd7 dd7Var) {
        this.c = frameLayout;
        this.d = stbVar;
        this.e = ly0Var;
        this.f = frameLayout2;
        this.b = iArr;
        this.h = strArr;
        this.n = iArr2;
        this.r = dd7Var;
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
                zt3 zt3Var = (zt3) obj2;
                rfd rfdVar = (rfd) obj;
                ((boolean[]) obj5)[0] = false;
                int i = iArr[0];
                aw3 aw3Var = (aw3) zt3Var.c;
                int i2 = zt3Var.a;
                int i3 = zt3Var.b;
                Editable text = aw3Var.getText();
                ?? obj6 = new Object();
                obj6.a |= 128;
                obj6.b = i2;
                obj6.c = i3;
                TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate = new TLRPC.TL_messageEntityFormattedDate();
                tL_messageEntityFormattedDate.date = (int) (rj.c(null, (fv7) obj4, (fv7) callback, (fv7) viewGroup, (fv7) obj3) / 1000);
                tL_messageEntityFormattedDate.flags = i;
                tL_messageEntityFormattedDate.applyFlags();
                try {
                    text.setSpan(new hr4(text.subSequence(i2, i3).toString(), obj6, tL_messageEntityFormattedDate), i2, i3, 33);
                } catch (Exception unused) {
                }
                yv3 yv3Var = aw3Var.U1;
                if (yv3Var != null) {
                    yv3Var.o();
                }
                ((ly0) rfdVar.a).w0.run();
                return;
            default:
                FrameLayout frameLayout = (FrameLayout) obj5;
                stb stbVar = (stb) obj4;
                ly0 ly0Var = (ly0) callback;
                FrameLayout frameLayout2 = (FrameLayout) viewGroup;
                String[] strArr = (String[]) obj3;
                int[] iArr2 = (int[]) obj2;
                dd7 dd7Var = (dd7) obj;
                if (!ygc.h(ygc.t0).p()) {
                    new c41(frameLayout, stbVar).Q(2131624213, 36, pl.P2(qf6.M0(2131748240, null), -1, 2, new sc((byte) 1), null)).j();
                    return;
                }
                dy5 I = dy5.I(ly0Var.c, stbVar, frameLayout2);
                for (int i4 = 0; i4 < iArr.length; i4++) {
                    I.b(0, strArr[i4], new fj7(iArr2, iArr[i4], dd7Var, (byte) 2), false);
                }
                I.i = (byte) 1;
                I.c0();
                return;
        }
    }

    public gh(boolean[] zArr, fv7 fv7Var, fv7 fv7Var2, fv7 fv7Var3, fv7 fv7Var4, zt3 zt3Var, int[] iArr, rfd rfdVar) {
        this.c = zArr;
        this.d = fv7Var;
        this.e = fv7Var2;
        this.f = fv7Var3;
        this.h = fv7Var4;
        this.n = zt3Var;
        this.b = iArr;
        this.r = rfdVar;
    }
}
