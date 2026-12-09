package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class s0d implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public s0d(Object obj, byte b) {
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
                v0d v0dVar = (v0d) obj;
                if (!v0dVar.y && v0dVar.r && !v0dVar.h.b()) {
                    v0dVar.h.setProgress(0.0f);
                    v0dVar.h.d();
                    return;
                }
                return;
            case 1:
                i2d i2dVar = (i2d) obj;
                i2dVar.b(!i2dVar.E);
                return;
            case 2:
                v2d v2dVar = ((z2d) obj).c;
                v2dVar.requestFocus();
                bm.H3(v2dVar);
                return;
            case 3:
                ((wxc) obj).run();
                return;
            default:
                l6d l6dVar = (l6d) obj;
                ri2 ri2Var = l6dVar.a;
                ri2Var.c(!ri2Var.b(), true);
                l6dVar.c.setEnabled(l6dVar.a.b());
                ViewPropertyAnimator animate = l6dVar.c.animate();
                if (l6dVar.a.b()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f).start();
                return;
        }
    }
}
