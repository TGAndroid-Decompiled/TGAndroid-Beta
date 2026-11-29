package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class dz3 extends qz3 {
    public final qz3 Q1;

    public dz3(qz3 qz3Var, e eVar, Context context, wqb wqbVar, ArrayList arrayList) {
        super(eVar, context, wqbVar, arrayList);
        this.Q1 = qz3Var;
    }

    @Override
    public final void H0() {
        this.Q1.dismiss();
    }
}
