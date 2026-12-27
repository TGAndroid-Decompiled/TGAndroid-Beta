package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class hs1 extends i54 {
    public final is1 P1;

    public hs1(is1 is1Var, e eVar, Activity activity, krd krdVar, ArrayList arrayList) {
        super(eVar, activity, krdVar, arrayList);
        this.P1 = is1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.P1.p.F6(false, true, 0.0f);
    }
}
