package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class l86 implements View.OnClickListener {
    public final m86 a;

    public l86(m86 m86Var) {
        this.a = m86Var;
    }

    @Override
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((kb) view.getParent()).getCurrentChannel());
        u86 u86Var = this.a.c;
        int i = u86.N2;
        u86Var.j1(arrayList);
    }
}
