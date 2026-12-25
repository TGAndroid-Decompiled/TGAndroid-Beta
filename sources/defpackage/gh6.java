package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class gh6 implements View.OnClickListener {
    public final hh6 a;

    public gh6(hh6 hh6Var) {
        this.a = hh6Var;
    }

    @Override
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((nb) view.getParent()).getCurrentChannel());
        ph6 ph6Var = this.a.c;
        int i = ph6.Q2;
        ph6Var.k1(arrayList);
    }
}
