package defpackage;

import android.view.KeyEvent;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
public final class i02 implements et3 {
    public final byte a = 0;
    public final boolean b;
    public final float c;
    public final float d;
    public final KeyEvent.Callback e;

    public i02(s12 s12Var, float f, float f2, boolean z) {
        this.e = s12Var;
        this.c = f;
        this.d = f2;
        this.b = z;
    }

    @Override
    public final void a(pta ptaVar, float f, float f2) {
        byte b = this.a;
        float f3 = this.d;
        float f4 = this.c;
        boolean z = this.b;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                s12 s12Var = (s12) callback;
                LinearLayout linearLayout = s12Var.i3;
                LinearLayout linearLayout2 = s12Var.k3;
                float f5 = f / 500.0f;
                d12 d12Var = s12Var.Y1;
                k12 k12Var = s12Var.v2;
                d12Var.getClass();
                d12Var.b(k12Var, f5);
                s12Var.U2.setAlpha(hl.S1(f4, f3, f5));
                s12Var.I1(s12Var.v2, 0);
                s12Var.I1(s12Var.w2, 0);
                if (!(s12Var.w2 instanceof j62) || z) {
                    f5 = 1.0f - f5;
                }
                float i = Utilities.i(f5, 1.0f, 0.0f);
                linearLayout2.setAlpha(i);
                float f6 = 1.0f - i;
                linearLayout.setAlpha(f6);
                linearLayout.setTranslationX(i * (-hl.M(16.0f)));
                linearLayout2.setTranslationX(f6 * hl.M(16.0f));
                return;
            default:
                vba vbaVar = (vba) callback;
                if (z) {
                    if (f > f4 / 2.0f || !vbaVar.s) {
                        return;
                    }
                } else if (f < f3 / 2.0f || !vbaVar.r) {
                    return;
                }
                vbaVar.s = !z;
                vbaVar.r = z;
                return;
        }
    }

    public i02(vba vbaVar, boolean z, float f, float f2) {
        this.e = vbaVar;
        this.b = z;
        this.c = f;
        this.d = f2;
    }
}
