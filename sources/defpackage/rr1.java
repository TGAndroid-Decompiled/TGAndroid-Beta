package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class rr1 extends h44 {
    public final zw1 P1;

    public rr1(zw1 zw1Var, e eVar, Activity activity, f6c f6cVar, ArrayList arrayList) {
        super(eVar, activity, f6cVar, arrayList);
        this.P1 = zw1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.P1.E6(false, true, 0.0f);
    }
}
