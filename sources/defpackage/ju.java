package defpackage;

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.l;
public final class ju implements kj8, hb9, m8 {
    public final l a;

    public ju(l lVar) {
        this.a = lVar;
    }

    @Override
    public final void a(float[] fArr) {
        l lVar = this.a;
        fArr[0] = lVar.N0;
        fArr[1] = lVar.y0[0].b.getMeasuredHeight();
    }

    @Override
    public final boolean f(int i, View view) {
        if (view instanceof pw) {
            ey eyVar = ((pw) view).n;
            this.a.X(eyVar.a.articles.get(eyVar.b).url);
            return true;
        }
        return false;
    }

    @Override
    public final void n(KeyEvent keyEvent) {
        l lVar;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (lVar = this.a).L) != null && o8Var.isShowing()) {
            lVar.L.d(true);
        }
    }
}
