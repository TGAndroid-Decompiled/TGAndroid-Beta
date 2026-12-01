package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class f76 implements View.OnClickListener {
    public final g76 a;

    public f76(g76 g76Var) {
        this.a = g76Var;
    }

    @Override
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((jb) view.getParent()).getCurrentChannel());
        o76 o76Var = this.a.c;
        int i = o76.N2;
        o76Var.j1(arrayList);
    }
}
