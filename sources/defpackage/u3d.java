package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class u3d implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public u3d(Object obj, byte b) {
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
                v3d v3dVar = (v3d) obj;
                ii2 ii2Var = v3dVar.a;
                ii2Var.c(!ii2Var.b(), true);
                v3dVar.c.setEnabled(v3dVar.a.b());
                ViewPropertyAnimator animate = v3dVar.c.animate();
                if (v3dVar.a.b()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f).start();
                return;
            default:
                l81 l81Var = (l81) obj;
                switch (l81Var.f) {
                    case 0:
                        ((m81) l81Var.h).r.G.h(null, (a81) l81Var.getTag(), true);
                        return;
                    default:
                        ((r81) l81Var.h).n.G.h(null, (a81) l81Var.getTag(), true);
                        return;
                }
        }
    }
}
