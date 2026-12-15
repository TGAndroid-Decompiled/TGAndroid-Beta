package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class n2d implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public n2d(Object obj, byte b) {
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
                q2d q2dVar = (q2d) obj;
                if (!q2dVar.y && q2dVar.r && !q2dVar.h.b()) {
                    q2dVar.h.setProgress(0.0f);
                    q2dVar.h.d();
                    return;
                }
                return;
            case 1:
                e4d e4dVar = (e4d) obj;
                e4dVar.b(!e4dVar.E);
                return;
            case 2:
                q4d q4dVar = ((u4d) obj).c;
                q4dVar.requestFocus();
                bm.H3(q4dVar);
                return;
            case 3:
                ((rzc) obj).run();
                return;
            default:
                h8d h8dVar = (h8d) obj;
                dj2 dj2Var = h8dVar.a;
                dj2Var.c(!dj2Var.b(), true);
                h8dVar.c.setEnabled(h8dVar.a.b());
                ViewPropertyAnimator animate = h8dVar.c.animate();
                if (h8dVar.a.b()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f).start();
                return;
        }
    }
}
