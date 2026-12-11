package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class s03 implements me9 {
    public final ewb a;
    public final Context b;
    public final v03 c;

    public s03(v03 v03Var, ewb ewbVar, Context context) {
        this.c = v03Var;
        this.a = ewbVar;
        this.b = context;
    }

    @Override
    public final void d(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        v03 v03Var = this.c;
        du4 du4Var = v03Var.Y1;
        HashMap hashMap = v03Var.a2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) v03Var.U1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            du4Var.c((li5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = v03Var.d2;
            if (size >= i2) {
                j10.v(jh6.a0(null, null, 2131746770, Integer.valueOf(i2)), new m41(v03Var.e2, this.a), 2131624069, 36);
                return;
            }
            li5 li5Var = new li5(this.b, tL_help_country);
            li5Var.setOnClickListener(new p03(v03Var, (byte) 4));
            du4Var.a(li5Var);
            hashMap.put(tL_help_country.iso2, li5Var);
            z = true;
        }
        if (view instanceof laa) {
            ((laa) view).c(z, true);
        }
        v03Var.U1.O(true);
        v03Var.V1.c(hashMap.size(), true);
    }
}
