package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class v3d implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public v3d(Object obj, byte b) {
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
                w3d w3dVar = (w3d) obj;
                ji2 ji2Var = w3dVar.a;
                ji2Var.c(!ji2Var.b(), true);
                w3dVar.c.setEnabled(w3dVar.a.b());
                ViewPropertyAnimator animate = w3dVar.c.animate();
                if (w3dVar.a.b()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f).start();
                return;
            default:
                m81 m81Var = (m81) obj;
                switch (m81Var.f) {
                    case 0:
                        ((n81) m81Var.h).r.G.h(null, (b81) m81Var.getTag(), true);
                        return;
                    default:
                        ((s81) m81Var.h).n.G.h(null, (b81) m81Var.getTag(), true);
                        return;
                }
        }
    }
}
