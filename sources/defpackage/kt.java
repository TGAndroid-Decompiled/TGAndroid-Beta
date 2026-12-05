package defpackage;

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;
public final class kt implements ok8, jd9, l8 {
    public final o a;

    public kt(o oVar) {
        this.a = oVar;
    }

    @Override
    public final void b(float[] fArr) {
        o oVar = this.a;
        fArr[0] = oVar.K0;
        fArr[1] = oVar.v0[0].b.getMeasuredHeight();
    }

    @Override
    public final boolean c(int i, View view) {
        if (view instanceof vv) {
            mx mxVar = ((vv) view).n;
            this.a.X(mxVar.a.articles.get(mxVar.b).url);
            return true;
        }
        return false;
    }

    @Override
    public final void m(KeyEvent keyEvent) {
        o oVar;
        n8 n8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (n8Var = (oVar = this.a).I) != null && n8Var.isShowing()) {
            oVar.I.d(true);
        }
    }
}
