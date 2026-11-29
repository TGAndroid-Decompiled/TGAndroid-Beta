package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class iq1 extends qz3 {
    public final jq1 Q1;

    public iq1(jq1 jq1Var, e eVar, Activity activity, wqb wqbVar, ArrayList arrayList) {
        super(eVar, activity, wqbVar, arrayList);
        this.Q1 = jq1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.Q1.p.y6(false, true, 0.0f);
    }
}
