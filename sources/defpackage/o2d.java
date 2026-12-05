package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class o2d implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public o2d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onClick(View view) {
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wwc) obj).run();
                return;
            default:
                l5d l5dVar = (l5d) obj;
                ii2 ii2Var = l5dVar.a;
                ii2Var.c(!ii2Var.b(), true);
                l5dVar.c.setEnabled(l5dVar.a.b());
                ViewPropertyAnimator animate = l5dVar.c.animate();
                if (l5dVar.a.b()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f).start();
                return;
        }
    }
}
