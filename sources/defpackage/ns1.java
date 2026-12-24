package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ns1 extends o54 {
    public final os1 P1;

    public ns1(os1 os1Var, e eVar, Activity activity, h8c h8cVar, ArrayList arrayList) {
        super(eVar, activity, h8cVar, arrayList);
        this.P1 = os1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.P1.p.E6(false, true, 0.0f);
    }
}
