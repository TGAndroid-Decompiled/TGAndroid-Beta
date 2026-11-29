package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class swc implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public swc(Object obj, byte b) {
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
                twc twcVar = (twc) obj;
                twcVar.b(!twcVar.E);
                return;
            case 1:
                exc excVar = ((ixc) obj).c;
                excVar.requestFocus();
                hm.E3(excVar);
                return;
            default:
                m0d m0dVar = (m0d) obj;
                ai2 ai2Var = m0dVar.a;
                ai2Var.c(!ai2Var.b(), true);
                m0dVar.c.setEnabled(m0dVar.a.b());
                ViewPropertyAnimator animate = m0dVar.c.animate();
                if (m0dVar.a.b()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f).start();
                return;
        }
    }
}
