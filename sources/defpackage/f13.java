package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class f13 implements rf9 {
    public final yxb a;
    public final Context b;
    public final i13 c;

    public f13(i13 i13Var, yxb yxbVar, Context context) {
        this.c = i13Var;
        this.a = yxbVar;
        this.b = context;
    }

    @Override
    public final void c(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        i13 i13Var = this.c;
        su4 su4Var = i13Var.Y1;
        HashMap hashMap = i13Var.a2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) i13Var.U1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            su4Var.c((ij5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = i13Var.d2;
            if (size >= i2) {
                o40.w(hi6.a0(null, null, 2131746754, Integer.valueOf(i2)), new m41(i13Var.e2, this.a), 2131624069, 36);
                return;
            }
            ij5 ij5Var = new ij5(this.b, tL_help_country);
            ij5Var.setOnClickListener(new c13(i13Var, (byte) 4));
            su4Var.a(ij5Var);
            hashMap.put(tL_help_country.iso2, ij5Var);
            z = true;
        }
        if (view instanceof tba) {
            ((tba) view).c(z, true);
        }
        i13Var.U1.O(true);
        i13Var.V1.c(hashMap.size(), true);
    }
}
