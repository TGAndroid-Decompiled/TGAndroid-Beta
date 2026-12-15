package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class va6 implements View.OnClickListener {
    public final wa6 a;

    public va6(wa6 wa6Var) {
        this.a = wa6Var;
    }

    @Override
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((nb) view.getParent()).getCurrentChannel());
        eb6 eb6Var = this.a.c;
        int i = eb6.N2;
        eb6Var.j1(arrayList);
    }
}
