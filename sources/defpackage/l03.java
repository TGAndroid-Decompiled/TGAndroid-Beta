package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class l03 implements hd9 {
    public final hvb a;
    public final Context b;
    public final o03 c;

    public l03(o03 o03Var, hvb hvbVar, Context context) {
        this.c = o03Var;
        this.a = hvbVar;
        this.b = context;
    }

    @Override
    public final void c(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        o03 o03Var = this.c;
        wt4 wt4Var = o03Var.Y1;
        HashMap hashMap = o03Var.a2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) o03Var.U1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            wt4Var.c((ch5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = o03Var.d2;
            if (size >= i2) {
                a10.v(ag6.a0(null, null, 2131746786, Integer.valueOf(i2)), new c41(o03Var.e2, this.a), 2131624068, 36);
                return;
            }
            ch5 ch5Var = new ch5(this.b, tL_help_country);
            ch5Var.setOnClickListener(new i03(o03Var, (byte) 4));
            wt4Var.a(ch5Var);
            hashMap.put(tL_help_country.iso2, ch5Var);
            z = true;
        }
        if (view instanceof n9a) {
            ((n9a) view).c(z, true);
        }
        o03Var.U1.O(true);
        o03Var.V1.c(hashMap.size(), true);
    }
}
