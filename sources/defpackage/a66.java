package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class a66 implements View.OnClickListener {
    public final b66 a;

    public a66(b66 b66Var) {
        this.a = b66Var;
    }

    @Override
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((kb) view.getParent()).getCurrentChannel());
        j66 j66Var = this.a.c;
        int i = j66.R2;
        j66Var.p1(arrayList);
    }
}
