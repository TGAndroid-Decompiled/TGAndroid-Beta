package defpackage;

import android.app.Activity;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class sxc implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public sxc(Object obj, byte b) {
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
                v11.w((Activity) obj, "https://fragment.com/", false);
                return;
            case 1:
                ((eyc) obj).dismiss();
                return;
            case 2:
                m0d m0dVar = (m0d) obj;
                if (!m0dVar.y && m0dVar.r && !m0dVar.h.b()) {
                    m0dVar.h.setProgress(0.0f);
                    m0dVar.h.d();
                    return;
                }
                return;
            case 3:
                y1d y1dVar = (y1d) obj;
                y1dVar.b(!y1dVar.E);
                return;
            case 4:
                k2d k2dVar = ((o2d) obj).c;
                k2dVar.requestFocus();
                am.H3(k2dVar);
                return;
            case 5:
                ((nxc) obj).run();
                return;
            default:
                b6d b6dVar = (b6d) obj;
                ri2 ri2Var = b6dVar.a;
                ri2Var.c(!ri2Var.b(), true);
                b6dVar.c.setEnabled(b6dVar.a.b());
                ViewPropertyAnimator animate = b6dVar.c.animate();
                if (b6dVar.a.b()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f).start();
                return;
        }
    }
}
