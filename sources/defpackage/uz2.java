package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class uz2 implements i99 {
    public final wqb a;
    public final Context b;
    public final xz2 c;

    public uz2(xz2 xz2Var, wqb wqbVar, Context context) {
        this.c = xz2Var;
        this.a = wqbVar;
        this.b = context;
    }

    @Override
    public final void d(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        xz2 xz2Var = this.c;
        xr4 xr4Var = xz2Var.c2;
        HashMap hashMap = xz2Var.e2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) xz2Var.Y1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            xr4Var.c((te5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = xz2Var.h2;
            if (size >= i2) {
                b10.v(nd6.a0(null, null, 2131746807, Integer.valueOf(i2)), new d41(xz2Var.i2, this.a), 2131624068, 36);
                return;
            }
            te5 te5Var = new te5(this.b, tL_help_country);
            te5Var.setOnClickListener(new rz2(xz2Var, (byte) 4));
            xr4Var.a(te5Var);
            hashMap.put(tL_help_country.iso2, te5Var);
            z = true;
        }
        if (view instanceof n5a) {
            ((n5a) view).c(z, true);
        }
        xz2Var.Y1.O(true);
        xz2Var.Z1.c(hashMap.size(), true);
    }
}
