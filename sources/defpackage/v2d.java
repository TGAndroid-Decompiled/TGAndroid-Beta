package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class v2d implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public v2d(Object obj, byte b) {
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
                ((dxc) obj).run();
                return;
            default:
                s5d s5dVar = (s5d) obj;
                ni2 ni2Var = s5dVar.a;
                ni2Var.c(!ni2Var.b(), true);
                s5dVar.c.setEnabled(s5dVar.a.b());
                ViewPropertyAnimator animate = s5dVar.c.animate();
                if (s5dVar.a.b()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f).start();
                return;
        }
    }
}
