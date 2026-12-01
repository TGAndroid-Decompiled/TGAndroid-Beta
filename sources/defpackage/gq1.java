package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class gq1 extends uz3 {
    public final ov1 M1;

    public gq1(ov1 ov1Var, e eVar, Activity activity, ysb ysbVar, ArrayList arrayList) {
        super(eVar, activity, ysbVar, arrayList);
        this.M1 = ov1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.M1.x6(false, true, 0.0f);
    }
}
