package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class sq1 extends w04 {
    public final tq1 M1;

    public sq1(tq1 tq1Var, e eVar, Activity activity, ewb ewbVar, ArrayList arrayList) {
        super(eVar, activity, ewbVar, arrayList);
        this.M1 = tq1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.M1.p.z6(false, true, 0.0f);
    }
}
