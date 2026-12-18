package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class k23 implements pm9 {
    public final f6c a;
    public final Context b;
    public final n23 c;

    public k23(n23 n23Var, f6c f6cVar, Context context) {
        this.c = n23Var;
        this.a = f6cVar;
        this.b = context;
    }

    @Override
    public final void d(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        n23 n23Var = this.c;
        oy4 oy4Var = n23Var.b2;
        HashMap hashMap = n23Var.d2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) n23Var.X1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            oy4Var.c((eo5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = n23Var.g2;
            if (size >= i2) {
                y40.w(on6.a0(null, null, 2131746718, Integer.valueOf(i2)), new d51(n23Var.h2, this.a), 2131624083, 36);
                return;
            }
            eo5 eo5Var = new eo5(this.b, tL_help_country);
            eo5Var.setOnClickListener(new h23(n23Var, (byte) 4));
            oy4Var.a(eo5Var);
            hashMap.put(tL_help_country.iso2, eo5Var);
            z = true;
        }
        if (view instanceof pja) {
            ((pja) view).c(z, true);
        }
        n23Var.X1.O(true);
        n23Var.Y1.c(hashMap.size(), true);
    }
}
