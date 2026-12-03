package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class b86 implements View.OnClickListener {
    public final c86 a;

    public b86(c86 c86Var) {
        this.a = c86Var;
    }

    @Override
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((kb) view.getParent()).getCurrentChannel());
        k86 k86Var = this.a.c;
        int i = k86.N2;
        k86Var.j1(arrayList);
    }
}
