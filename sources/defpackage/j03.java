package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
public final class j03 implements ye9 {
    public final wie a;
    public final Context b;
    public final m03 c;

    public j03(m03 m03Var, wie wieVar, Context context) {
        this.c = m03Var;
        this.a = wieVar;
        this.b = context;
    }

    @Override
    public final void f(int i, View view) {
        t8d t8dVar;
        m03 m03Var = this.c;
        mv4 mv4Var = m03Var.b2;
        HashMap hashMap = m03Var.d2;
        if (i == 0 || (t8dVar = (t8d) m03Var.X1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(t8dVar.iso2)) {
            mv4Var.c((pj5) hashMap.remove(t8dVar.iso2));
        } else {
            int size = hashMap.size();
            int i2 = m03Var.g2;
            if (size >= i2) {
                h50.w(ki6.a0(null, null, 2131746676, Integer.valueOf(i2)), new u41(m03Var.h2, this.a), 2131624084, 36);
                return;
            }
            pj5 pj5Var = new pj5(this.b, t8dVar);
            pj5Var.setOnClickListener(new g03(m03Var, (byte) 4));
            mv4Var.a(pj5Var);
            hashMap.put(t8dVar.iso2, pj5Var);
            z = true;
        }
        if (view instanceof yaa) {
            ((yaa) view).c(z, true);
        }
        m03Var.X1.O(true);
        m03Var.Y1.c(hashMap.size(), true);
    }
}
