package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class ta6 implements View.OnClickListener {
    public final ua6 a;

    public ta6(ua6 ua6Var) {
        this.a = ua6Var;
    }

    @Override
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((nb) view.getParent()).getCurrentChannel());
        cb6 cb6Var = this.a.c;
        int i = cb6.N2;
        cb6Var.j1(arrayList);
    }
}
