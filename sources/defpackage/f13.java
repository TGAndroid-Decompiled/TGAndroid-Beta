package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class f13 implements uf9 {
    public final cyb a;
    public final Context b;
    public final i13 c;

    public f13(i13 i13Var, cyb cybVar, Context context) {
        this.c = i13Var;
        this.a = cybVar;
        this.b = context;
    }

    @Override
    public final void c(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        i13 i13Var = this.c;
        tu4 tu4Var = i13Var.Y1;
        HashMap hashMap = i13Var.a2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) i13Var.U1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            tu4Var.c((lj5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = i13Var.d2;
            if (size >= i2) {
                o40.w(ki6.a0(null, null, 2131746754, Integer.valueOf(i2)), new m41(i13Var.e2, this.a), 2131624069, 36);
                return;
            }
            lj5 lj5Var = new lj5(this.b, tL_help_country);
            lj5Var.setOnClickListener(new c13(i13Var, (byte) 4));
            tu4Var.a(lj5Var);
            hashMap.put(tL_help_country.iso2, lj5Var);
            z = true;
        }
        if (view instanceof wba) {
            ((wba) view).c(z, true);
        }
        i13Var.U1.O(true);
        i13Var.V1.c(hashMap.size(), true);
    }
}
