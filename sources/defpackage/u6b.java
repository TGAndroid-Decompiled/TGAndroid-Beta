package defpackage;

import android.view.View;
import java.io.Serializable;
import org.telegram.ui.StickersActivity;
public final class u6b implements wjf, xjf {
    public final StickersActivity a;

    @Override
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        StickersActivity stickersActivity = this.a;
        boolean z = false;
        if (stickersActivity.x.isEmpty() && (affVar.H instanceof dpd)) {
            stickersActivity.y0((j6b) view);
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        this.a.s0((aff) obj, (View) obj2);
    }
}
