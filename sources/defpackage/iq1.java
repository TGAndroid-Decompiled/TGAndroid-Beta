package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class iq1 extends l04 {
    public final byte P1;
    public final wu1 Q1;

    public iq1(wu1 wu1Var, e eVar, Activity activity, wue wueVar, ArrayList arrayList, byte b) {
        super(eVar, activity, wueVar, arrayList);
        this.P1 = b;
        this.Q1 = wu1Var;
    }

    @Override
    public final void dismiss() {
        byte b = this.P1;
        wu1 wu1Var = this.Q1;
        switch (b) {
            case 0:
                super.dismiss();
                wu1Var.F6(false, true, 0.0f);
                return;
            case 1:
                super.dismiss();
                wu1Var.F6(false, true, 0.0f);
                return;
            default:
                super.dismiss();
                wu1Var.getClass();
                wu1Var.F6(false, true, 0.0f);
                return;
        }
    }
}
