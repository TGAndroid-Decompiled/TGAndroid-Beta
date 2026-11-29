package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class mq1 extends qz3 {
    public final zv1 Q1;

    public mq1(zv1 zv1Var, e eVar, Activity activity, wqb wqbVar, ArrayList arrayList) {
        super(eVar, activity, wqbVar, arrayList);
        this.Q1 = zv1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.Q1.y6(false, true, 0.0f);
    }
}
