package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class hb6 implements View.OnClickListener {
    public final ib6 a;

    public hb6(ib6 ib6Var) {
        this.a = ib6Var;
    }

    @Override
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((nb) view.getParent()).getCurrentChannel());
        qb6 qb6Var = this.a.c;
        int i = qb6.N2;
        qb6Var.k1(arrayList);
    }
}
