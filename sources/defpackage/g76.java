package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class g76 implements View.OnClickListener {
    public final h76 a;

    public g76(h76 h76Var) {
        this.a = h76Var;
    }

    @Override
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((jb) view.getParent()).getCurrentChannel());
        p76 p76Var = this.a.c;
        int i = p76.N2;
        p76Var.j1(arrayList);
    }
}
