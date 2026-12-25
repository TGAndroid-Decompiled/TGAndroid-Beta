package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ls1 extends m54 {
    public final ms1 P1;

    public ls1(ms1 ms1Var, e eVar, Activity activity, z6c z6cVar, ArrayList arrayList) {
        super(eVar, activity, z6cVar, arrayList);
        this.P1 = ms1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.P1.p.E6(false, true, 0.0f);
    }
}
