package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class cr1 extends w04 {
    public final hw1 M1;

    public cr1(hw1 hw1Var, e eVar, Activity activity, ewb ewbVar, ArrayList arrayList) {
        super(eVar, activity, ewbVar, arrayList);
        this.M1 = hw1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.M1.z6(false, true, 0.0f);
    }
}
