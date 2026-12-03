package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class jq1 extends o04 {
    public final kq1 M1;

    public jq1(kq1 kq1Var, e eVar, Activity activity, rtb rtbVar, ArrayList arrayList) {
        super(eVar, activity, rtbVar, arrayList);
        this.M1 = kq1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.M1.p.y6(false, true, 0.0f);
    }
}
