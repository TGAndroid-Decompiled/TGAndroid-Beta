package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class l03 implements ac9 {
    public final stb a;
    public final Context b;
    public final o03 c;

    public l03(o03 o03Var, stb stbVar, Context context) {
        this.c = o03Var;
        this.a = stbVar;
        this.b = context;
    }

    @Override
    public final void c(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        o03 o03Var = this.c;
        nt4 nt4Var = o03Var.Y1;
        HashMap hashMap = o03Var.a2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) o03Var.U1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            nt4Var.c((ug5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = o03Var.d2;
            if (size >= i2) {
                z00.v(pf6.a0(null, null, 2131746826, Integer.valueOf(i2)), new b41(o03Var.e2, this.a), 2131624068, 36);
                return;
            }
            ug5 ug5Var = new ug5(this.b, tL_help_country);
            ug5Var.setOnClickListener(new i03(o03Var, (byte) 4));
            nt4Var.a(ug5Var);
            hashMap.put(tL_help_country.iso2, ug5Var);
            z = true;
        }
        if (view instanceof g8a) {
            ((g8a) view).c(z, true);
        }
        o03Var.U1.O(true);
        o03Var.V1.c(hashMap.size(), true);
    }
}
