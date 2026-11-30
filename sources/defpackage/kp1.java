package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class kp1 extends uy3 {
    public final lp1 Q1;

    public kp1(lp1 lp1Var, e eVar, Activity activity, kqb kqbVar, ArrayList arrayList) {
        super(eVar, activity, kqbVar, arrayList);
        this.Q1 = lp1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.Q1.p.x6(false, true, 0.0f);
    }
}
