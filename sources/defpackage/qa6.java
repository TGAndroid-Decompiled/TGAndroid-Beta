package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class qa6 implements View.OnClickListener {
    public final ra6 a;

    public qa6(ra6 ra6Var) {
        this.a = ra6Var;
    }

    @Override
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((nb) view.getParent()).getCurrentChannel());
        za6 za6Var = this.a.c;
        int i = za6.N2;
        za6Var.j1(arrayList);
    }
}
