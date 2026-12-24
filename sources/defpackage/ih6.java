package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class ih6 implements View.OnClickListener {
    public final jh6 a;

    public ih6(jh6 jh6Var) {
        this.a = jh6Var;
    }

    @Override
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((nb) view.getParent()).getCurrentChannel());
        rh6 rh6Var = this.a.c;
        int i = rh6.Q2;
        rh6Var.k1(arrayList);
    }
}
