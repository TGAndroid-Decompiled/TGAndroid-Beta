package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class l03 implements zb9 {
    public final rtb a;
    public final Context b;
    public final o03 c;

    public l03(o03 o03Var, rtb rtbVar, Context context) {
        this.c = o03Var;
        this.a = rtbVar;
        this.b = context;
    }

    @Override
    public final void c(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        o03 o03Var = this.c;
        mt4 mt4Var = o03Var.Y1;
        HashMap hashMap = o03Var.a2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) o03Var.U1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            mt4Var.c((tg5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = o03Var.d2;
            if (size >= i2) {
                z00.v(of6.a0(null, null, 2131746826, Integer.valueOf(i2)), new b41(o03Var.e2, this.a), 2131624068, 36);
                return;
            }
            tg5 tg5Var = new tg5(this.b, tL_help_country);
            tg5Var.setOnClickListener(new i03(o03Var, (byte) 4));
            mt4Var.a(tg5Var);
            hashMap.put(tL_help_country.iso2, tg5Var);
            z = true;
        }
        if (view instanceof f8a) {
            ((f8a) view).c(z, true);
        }
        o03Var.U1.O(true);
        o03Var.V1.c(hashMap.size(), true);
    }
}
