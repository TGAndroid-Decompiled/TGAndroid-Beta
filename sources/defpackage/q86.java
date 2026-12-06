package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class q86 implements View.OnClickListener {
    public final r86 a;

    public q86(r86 r86Var) {
        this.a = r86Var;
    }

    @Override
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((mb) view.getParent()).getCurrentChannel());
        z86 z86Var = this.a.c;
        int i = z86.N2;
        z86Var.j1(arrayList);
    }
}
