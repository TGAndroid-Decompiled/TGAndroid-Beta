package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ar1 extends m14 {
    public final gw1 M1;

    public ar1(gw1 gw1Var, e eVar, Activity activity, ayb aybVar, ArrayList arrayList) {
        super(eVar, activity, aybVar, arrayList);
        this.M1 = gw1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.M1.x6(false, true, 0.0f);
    }
}
