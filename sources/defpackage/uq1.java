package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class uq1 extends y04 {
    public final vq1 M1;

    public uq1(vq1 vq1Var, e eVar, Activity activity, iwb iwbVar, ArrayList arrayList) {
        super(eVar, activity, iwbVar, arrayList);
        this.M1 = vq1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.M1.p.y6(false, true, 0.0f);
    }
}
