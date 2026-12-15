package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class qq1 extends m14 {
    public final rq1 M1;

    public qq1(rq1 rq1Var, e eVar, Activity activity, cyb cybVar, ArrayList arrayList) {
        super(eVar, activity, cybVar, arrayList);
        this.M1 = rq1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.M1.p.x6(false, true, 0.0f);
    }
}
