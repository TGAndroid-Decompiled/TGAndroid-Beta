package defpackage;

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.l;
public final class iu implements eo8, sg9, k8 {
    public final l a;

    public iu(l lVar) {
        this.a = lVar;
    }

    @Override
    public final void b(float[] fArr) {
        l lVar = this.a;
        fArr[0] = lVar.N0;
        fArr[1] = lVar.y0[0].b.getMeasuredHeight();
    }

    @Override
    public final boolean f(int i, View view) {
        if (view instanceof rw) {
            iy iyVar = ((rw) view).n;
            this.a.X(iyVar.a.articles.get(iyVar.b).url);
            return true;
        }
        return false;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        l lVar;
        m8 m8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (m8Var = (lVar = this.a).L) != null && m8Var.isShowing()) {
            lVar.L.d(true);
        }
    }
}
