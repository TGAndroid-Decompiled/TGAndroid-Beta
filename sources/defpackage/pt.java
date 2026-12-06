package defpackage;

import android.view.KeyEvent;
import android.view.View;
import org.telegram.ui.o;
public final class pt implements vk8, sd9, m8 {
    public final o a;

    public pt(o oVar) {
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
        if (view instanceof aw) {
            rx rxVar = ((aw) view).n;
            this.a.X(rxVar.a.articles.get(rxVar.b).url);
            return true;
        }
        return false;
    }

    @Override
    public final void l(KeyEvent keyEvent) {
        o oVar;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (oVar = this.a).I) != null && o8Var.isShowing()) {
            oVar.I.d(true);
        }
    }
}
