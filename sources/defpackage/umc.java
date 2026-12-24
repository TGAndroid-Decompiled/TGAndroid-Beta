package defpackage;

import android.app.Activity;
import android.view.View;
import android.view.ViewPropertyAnimator;
public final class umc implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public umc(Object obj, byte b) {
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
                ((wmc) obj).dismiss();
                return;
            case 1:
                s11.w((Activity) obj, "https://fragment.com/", false);
                return;
            case 2:
                ((q3d) obj).dismiss();
                return;
            case 3:
                y5d y5dVar = (y5d) obj;
                if (!y5dVar.y && y5dVar.r && !y5dVar.h.b()) {
                    y5dVar.h.setProgress(0.0f);
                    y5dVar.h.d();
                    return;
                }
                return;
            case 4:
                m7d m7dVar = (m7d) obj;
                m7dVar.b(!m7dVar.E);
                return;
            case 5:
                z7d z7dVar = ((d8d) obj).c;
                z7dVar.requestFocus();
                bm.I3(z7dVar);
                return;
            case 6:
                ((a3d) obj).run();
                return;
            default:
                qbd qbdVar = (qbd) obj;
                dj2 dj2Var = qbdVar.a;
                dj2Var.c(!dj2Var.b(), true);
                qbdVar.c.setEnabled(qbdVar.a.b());
                ViewPropertyAnimator animate = qbdVar.c.animate();
                if (qbdVar.a.b()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f).start();
                return;
        }
    }
}
