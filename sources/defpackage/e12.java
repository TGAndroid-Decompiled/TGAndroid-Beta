package defpackage;

import android.view.KeyEvent;
import android.widget.LinearLayout;
import org.telegram.messenger.Utilities;
public final class e12 implements zt3 {
    public final byte a = 0;
    public final boolean b;
    public final float c;
    public final float d;
    public final KeyEvent.Callback e;

    public e12(o22 o22Var, float f, float f2, boolean z) {
        this.e = o22Var;
        this.c = f;
        this.d = f2;
        this.b = z;
    }

    @Override
    public final void a(qsa qsaVar, float f, float f2) {
        byte b = this.a;
        float f3 = this.d;
        float f4 = this.c;
        boolean z = this.b;
        KeyEvent.Callback callback = this.e;
        switch (b) {
            case 0:
                o22 o22Var = (o22) callback;
                LinearLayout linearLayout = o22Var.i3;
                LinearLayout linearLayout2 = o22Var.k3;
                float f5 = f / 500.0f;
                z12 z12Var = o22Var.Y1;
                g22 g22Var = o22Var.v2;
                Float valueOf = Float.valueOf(f5);
                z12Var.getClass();
                z12Var.a(g22Var, valueOf);
                o22Var.U2.setAlpha(hm.R1(f4, f3, f5));
                o22Var.I1(o22Var.v2, 0);
                o22Var.I1(o22Var.w2, 0);
                if (!(o22Var.w2 instanceof f72) || z) {
                    f5 = 1.0f - f5;
                }
                float i = Utilities.i(f5, 1.0f, 0.0f);
                linearLayout2.setAlpha(i);
                float f6 = 1.0f - i;
                linearLayout.setAlpha(f6);
                linearLayout.setTranslationX(i * (-hm.L(16.0f)));
                linearLayout2.setTranslationX(f6 * hm.L(16.0f));
                return;
            default:
                vaa vaaVar = (vaa) callback;
                if (z) {
                    if (f > f4 / 2.0f || !vaaVar.s) {
                        return;
                    }
                } else if (f < f3 / 2.0f || !vaaVar.r) {
                    return;
                }
                vaaVar.s = !z;
                vaaVar.r = z;
                return;
        }
    }

    public e12(vaa vaaVar, boolean z, float f, float f2) {
        this.e = vaaVar;
        this.b = z;
        this.c = f;
        this.d = f2;
    }
}
