package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class qs1 extends o54 {
    public final yx1 P1;

    public qs1(yx1 yx1Var, e eVar, Activity activity, h8c h8cVar, ArrayList arrayList) {
        super(eVar, activity, h8cVar, arrayList);
        this.P1 = yx1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.P1.E6(false, true, 0.0f);
    }
}
