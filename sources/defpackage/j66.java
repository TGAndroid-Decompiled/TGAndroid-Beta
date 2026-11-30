package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class j66 implements View.OnClickListener {
    public final k66 a;

    public j66(k66 k66Var) {
        this.a = k66Var;
    }

    @Override
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((kb) view.getParent()).getCurrentChannel());
        s66 s66Var = this.a.c;
        int i = s66.R2;
        s66Var.p1(arrayList);
    }
}
