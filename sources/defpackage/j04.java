package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class j04 extends w04 {
    public final w04 M1;

    public j04(w04 w04Var, e eVar, Context context, ewb ewbVar, ArrayList arrayList) {
        super(eVar, context, ewbVar, arrayList);
        this.M1 = w04Var;
    }

    @Override
    public final void B0() {
        this.M1.dismiss();
    }
}
