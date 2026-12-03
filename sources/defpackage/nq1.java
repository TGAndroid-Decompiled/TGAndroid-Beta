package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class nq1 extends o04 {
    public final bw1 M1;

    public nq1(bw1 bw1Var, e eVar, Activity activity, rtb rtbVar, ArrayList arrayList) {
        super(eVar, activity, rtbVar, arrayList);
        this.M1 = bw1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.M1.y6(false, true, 0.0f);
    }
}
