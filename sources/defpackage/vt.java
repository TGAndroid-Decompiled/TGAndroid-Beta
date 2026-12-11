package defpackage;

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;
public final class vt implements sl8, oe9, m8 {
    public final o a;

    public vt(o oVar) {
        this.a = oVar;
    }

    @Override
    public final void b(float[] fArr) {
        o oVar = this.a;
        fArr[0] = oVar.K0;
        fArr[1] = oVar.v0[0].b.getMeasuredHeight();
    }

    @Override
    public final boolean d(int i, View view) {
        if (view instanceof ew) {
            vx vxVar = ((ew) view).n;
            this.a.X(vxVar.a.articles.get(vxVar.b).url);
            return true;
        }
        return false;
    }

    @Override
    public final void h(KeyEvent keyEvent) {
        o oVar;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (oVar = this.a).I) != null && o8Var.isShowing()) {
            oVar.I.d(true);
        }
    }
}
