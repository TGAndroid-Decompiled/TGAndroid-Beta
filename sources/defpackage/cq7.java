package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class cq7 implements View.OnClickListener {
    public final byte a;
    public final hq7 b;

    public cq7(hq7 hq7Var, byte b) {
        this.a = b;
        this.b = hq7Var;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        hq7 hq7Var = this.b;
        switch (b) {
            case 0:
                gq7 gq7Var = hq7Var.k2;
                HashSet hashSet = hq7Var.X1;
                if (hashSet.size() != 0 && gq7Var != null) {
                    ArrayList arrayList = new ArrayList();
                    for (k2d k2dVar : hq7Var.c2.values()) {
                        if (hashSet.contains(Long.valueOf(k2dVar.id))) {
                            arrayList.add(Long.valueOf(k2dVar.id));
                        }
                    }
                    gq7Var.a(arrayList);
                    hq7Var.dismiss();
                    return;
                }
                return;
            default:
                hq7Var.X1.clear();
                hq7Var.S1.d.b(true);
                hq7Var.X0(true, false);
                return;
        }
    }
}
