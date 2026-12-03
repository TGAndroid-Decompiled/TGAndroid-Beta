package defpackage;

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class kq1 extends p04 {
    public final lq1 M1;

    public kq1(lq1 lq1Var, e eVar, Activity activity, stb stbVar, ArrayList arrayList) {
        super(eVar, activity, stbVar, arrayList);
        this.M1 = lq1Var;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.M1.p.y6(false, true, 0.0f);
    }
}
