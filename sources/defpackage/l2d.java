package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class l2d implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public l2d(Object obj, byte b) {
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
                o2d o2dVar = (o2d) obj;
                if (!o2dVar.y && o2dVar.r && !o2dVar.h.b()) {
                    o2dVar.h.setProgress(0.0f);
                    o2dVar.h.d();
                    return;
                }
                return;
            case 1:
                c4d c4dVar = (c4d) obj;
                c4dVar.b(!c4dVar.E);
                return;
            case 2:
                o4d o4dVar = ((s4d) obj).c;
                o4dVar.requestFocus();
                bm.H3(o4dVar);
                return;
            case 3:
                ((pzc) obj).run();
                return;
            default:
                f8d f8dVar = (f8d) obj;
                dj2 dj2Var = f8dVar.a;
                dj2Var.c(!dj2Var.b(), true);
                f8dVar.c.setEnabled(f8dVar.a.b());
                ViewPropertyAnimator animate = f8dVar.c.animate();
                if (f8dVar.a.b()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f).start();
                return;
        }
    }
}
