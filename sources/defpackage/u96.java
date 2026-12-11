package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class u96 implements View.OnClickListener {
    public final v96 a;

    public u96(v96 v96Var) {
        this.a = v96Var;
    }

    @Override
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((mb) view.getParent()).getCurrentChannel());
        da6 da6Var = this.a.c;
        int i = da6.N2;
        da6Var.j1(arrayList);
    }
}
