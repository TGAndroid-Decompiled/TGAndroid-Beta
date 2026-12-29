package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class br1 extends f24 {
    public final byte P1;
    public final yv1 Q1;

    public br1(yv1 yv1Var, e eVar, Activity activity, ule uleVar, ArrayList arrayList, byte b) {
        super(eVar, activity, uleVar, arrayList);
        this.P1 = b;
        this.Q1 = yv1Var;
    }

    @Override
    public final void dismiss() {
        byte b = this.P1;
        yv1 yv1Var = this.Q1;
        switch (b) {
            case 0:
                super.dismiss();
                yv1Var.F6(false, true, 0.0f);
                return;
            default:
                super.dismiss();
                yv1Var.F6(false, true, 0.0f);
                return;
        }
    }
}
