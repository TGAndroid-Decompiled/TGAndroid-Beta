package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class bh6 implements View.OnClickListener {
    public final ch6 a;

    public bh6(ch6 ch6Var) {
        this.a = ch6Var;
    }

    @Override
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((nb) view.getParent()).getCurrentChannel());
        kh6 kh6Var = this.a.c;
        int i = kh6.Q2;
        kh6Var.k1(arrayList);
    }
}
