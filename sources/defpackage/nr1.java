package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class nr1 extends h44 {
    public final or1 P1;

    public nr1(or1 or1Var, e eVar, Activity activity, f6c f6cVar, ArrayList arrayList) {
        super(eVar, activity, f6cVar, arrayList);
        this.P1 = or1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.P1.p.E6(false, true, 0.0f);
    }
}
