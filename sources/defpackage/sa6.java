package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class sa6 implements View.OnClickListener {
    public final ta6 a;

    public sa6(ta6 ta6Var) {
        this.a = ta6Var;
    }

    @Override
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((nb) view.getParent()).getCurrentChannel());
        bb6 bb6Var = this.a.c;
        int i = bb6.N2;
        bb6Var.j1(arrayList);
    }
}
