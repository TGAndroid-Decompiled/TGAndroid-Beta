package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class m33 implements io9 {
    public final h8c a;
    public final Context b;
    public final p33 c;

    public m33(p33 p33Var, h8c h8cVar, Context context) {
        this.c = p33Var;
        this.a = h8cVar;
        this.b = context;
    }

    @Override
    public final void d(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        p33 p33Var = this.c;
        sz4 sz4Var = p33Var.b2;
        HashMap hashMap = p33Var.d2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) p33Var.X1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            sz4Var.c((lp5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = p33Var.g2;
            if (size >= i2) {
                y50.w(xo6.a0(null, null, 2131746673, Integer.valueOf(i2)), new d61(p33Var.h2, this.a), 2131624084, 36);
                return;
            }
            lp5 lp5Var = new lp5(this.b, tL_help_country);
            lp5Var.setOnClickListener(new j33(p33Var, (byte) 4));
            sz4Var.a(lp5Var);
            hashMap.put(tL_help_country.iso2, lp5Var);
            z = true;
        }
        if (view instanceof ila) {
            ((ila) view).c(z, true);
        }
        p33Var.X1.O(true);
        p33Var.Y1.c(hashMap.size(), true);
    }
}
