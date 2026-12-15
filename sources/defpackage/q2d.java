package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class q2d implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public q2d(Object obj, byte b) {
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
                t2d t2dVar = (t2d) obj;
                if (!t2dVar.y && t2dVar.r && !t2dVar.h.b()) {
                    t2dVar.h.setProgress(0.0f);
                    t2dVar.h.d();
                    return;
                }
                return;
            case 1:
                g4d g4dVar = (g4d) obj;
                g4dVar.b(!g4dVar.E);
                return;
            case 2:
                s4d s4dVar = ((w4d) obj).c;
                s4dVar.requestFocus();
                bm.H3(s4dVar);
                return;
            case 3:
                ((tzc) obj).run();
                return;
            default:
                j8d j8dVar = (j8d) obj;
                dj2 dj2Var = j8dVar.a;
                dj2Var.c(!dj2Var.b(), true);
                j8dVar.c.setEnabled(j8dVar.a.b());
                ViewPropertyAnimator animate = j8dVar.c.animate();
                if (j8dVar.a.b()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f).start();
                return;
        }
    }
}
