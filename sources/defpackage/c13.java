package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class c13 implements ph9 {
    public final k0c a;
    public final Context b;
    public final f13 c;

    public c13(f13 f13Var, k0c k0cVar, Context context) {
        this.c = f13Var;
        this.a = k0cVar;
        this.b = context;
    }

    @Override
    public final void e(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        f13 f13Var = this.c;
        su4 su4Var = f13Var.Y1;
        HashMap hashMap = f13Var.a2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) f13Var.U1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            su4Var.c((wj5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = f13Var.d2;
            if (size >= i2) {
                o40.w(wi6.a0(null, null, 2131746704, Integer.valueOf(i2)), new j41(f13Var.e2, this.a), 2131624070, 36);
                return;
            }
            wj5 wj5Var = new wj5(this.b, tL_help_country);
            wj5Var.setOnClickListener(new z03(f13Var, (byte) 4));
            su4Var.a(wj5Var);
            hashMap.put(tL_help_country.iso2, wj5Var);
            z = true;
        }
        if (view instanceof rda) {
            ((rda) view).c(z, true);
        }
        f13Var.U1.O(true);
        f13Var.V1.c(hashMap.size(), true);
    }
}
