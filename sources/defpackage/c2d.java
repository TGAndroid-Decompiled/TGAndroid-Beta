package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class c2d implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public c2d(Object obj, byte b) {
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
                f2d f2dVar = (f2d) obj;
                if (!f2dVar.y && f2dVar.r && !f2dVar.h.b()) {
                    f2dVar.h.setProgress(0.0f);
                    f2dVar.h.d();
                    return;
                }
                return;
            case 1:
                s3d s3dVar = (s3d) obj;
                s3dVar.b(!s3dVar.E);
                return;
            case 2:
                e4d e4dVar = ((i4d) obj).c;
                e4dVar.requestFocus();
                bm.H3(e4dVar);
                return;
            case 3:
                ((gzc) obj).run();
                return;
            default:
                v7d v7dVar = (v7d) obj;
                dj2 dj2Var = v7dVar.a;
                dj2Var.c(!dj2Var.b(), true);
                v7dVar.c.setEnabled(v7dVar.a.b());
                ViewPropertyAnimator animate = v7dVar.c.animate();
                if (v7dVar.a.b()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f).start();
                return;
        }
    }
}
