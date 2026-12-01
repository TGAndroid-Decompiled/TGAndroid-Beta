package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class gq1 extends tz3 {
    public final ov1 M1;

    public gq1(ov1 ov1Var, e eVar, Activity activity, atb atbVar, ArrayList arrayList) {
        super(eVar, activity, atbVar, arrayList);
        this.M1 = ov1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.M1.y6(false, true, 0.0f);
    }
}
