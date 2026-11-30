package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class f56 implements View.OnClickListener {
    public final g56 a;

    public f56(g56 g56Var) {
        this.a = g56Var;
    }

    @Override
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((jb) view.getParent()).getCurrentChannel());
        o56 o56Var = this.a.c;
        int i = o56.R2;
        o56Var.p1(arrayList);
    }
}
