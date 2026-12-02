package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class a86 implements View.OnClickListener {
    public final b86 a;

    public a86(b86 b86Var) {
        this.a = b86Var;
    }

    @Override
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((kb) view.getParent()).getCurrentChannel());
        j86 j86Var = this.a.c;
        int i = j86.N2;
        j86Var.j1(arrayList);
    }
}
