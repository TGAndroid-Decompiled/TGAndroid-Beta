package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class ks1 extends i54 {
    public final rx1 P1;

    public ks1(rx1 rx1Var, e eVar, Activity activity, krd krdVar, ArrayList arrayList) {
        super(eVar, activity, krdVar, arrayList);
        this.P1 = rx1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.P1.F6(false, true, 0.0f);
    }
}
