package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class v03 implements ve9 {
    public final iwb a;
    public final Context b;
    public final y03 c;

    public v03(y03 y03Var, iwb iwbVar, Context context) {
        this.c = y03Var;
        this.a = iwbVar;
        this.b = context;
    }

    @Override
    public final void d(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        y03 y03Var = this.c;
        fu4 fu4Var = y03Var.Y1;
        HashMap hashMap = y03Var.a2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) y03Var.U1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            fu4Var.c((mi5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = y03Var.d2;
            if (size >= i2) {
                k10.v(kh6.a0(null, null, 2131746778, Integer.valueOf(i2)), new m41(y03Var.e2, this.a), 2131624069, 36);
                return;
            }
            mi5 mi5Var = new mi5(this.b, tL_help_country);
            mi5Var.setOnClickListener(new s03(y03Var, (byte) 4));
            fu4Var.a(mi5Var);
            hashMap.put(tL_help_country.iso2, mi5Var);
            z = true;
        }
        if (view instanceof taa) {
            ((taa) view).c(z, true);
        }
        y03Var.U1.O(true);
        y03Var.V1.c(hashMap.size(), true);
    }
}
