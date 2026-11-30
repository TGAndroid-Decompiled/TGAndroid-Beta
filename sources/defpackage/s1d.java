package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
public final class s1d implements View.OnClickListener {
    public final byte a;
    public final Object b;

    public s1d(Object obj, byte b) {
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
                t1d t1dVar = (t1d) obj;
                ch2 ch2Var = t1dVar.a;
                ch2Var.c(!ch2Var.b(), true);
                t1dVar.c.setEnabled(t1dVar.a.b());
                ViewPropertyAnimator animate = t1dVar.c.animate();
                if (t1dVar.a.b()) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                animate.alpha(f).start();
                return;
            default:
                o71 o71Var = (o71) obj;
                switch (o71Var.f) {
                    case 0:
                        ((p71) o71Var.h).r.G.g(null, (d71) o71Var.getTag(), true);
                        return;
                    default:
                        ((u71) o71Var.h).n.G.g(null, (d71) o71Var.getTag(), true);
                        return;
                }
        }
    }
}
