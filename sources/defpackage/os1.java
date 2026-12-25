package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class os1 extends m54 {
    public final wx1 P1;

    public os1(wx1 wx1Var, e eVar, Activity activity, z6c z6cVar, ArrayList arrayList) {
        super(eVar, activity, z6cVar, arrayList);
        this.P1 = wx1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.P1.E6(false, true, 0.0f);
    }
}
