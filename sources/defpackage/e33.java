package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class e33 implements co9 {
    public final krd a;
    public final Context b;
    public final h33 c;

    public e33(h33 h33Var, krd krdVar, Context context) {
        this.c = h33Var;
        this.a = krdVar;
        this.b = context;
    }

    @Override
    public final void e(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        h33 h33Var = this.c;
        mz4 mz4Var = h33Var.b2;
        HashMap hashMap = h33Var.d2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) h33Var.X1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            mz4Var.c((cp5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = h33Var.g2;
            if (size >= i2) {
                w50.w(qo6.a0(null, null, 2131746676, Integer.valueOf(i2)), new x51(h33Var.h2, this.a), 2131624084, 36);
                return;
            }
            cp5 cp5Var = new cp5(this.b, tL_help_country);
            cp5Var.setOnClickListener(new b33(h33Var, (byte) 4));
            mz4Var.a(cp5Var);
            hashMap.put(tL_help_country.iso2, cp5Var);
            z = true;
        }
        if (view instanceof ala) {
            ((ala) view).c(z, true);
        }
        h33Var.X1.O(true);
        h33Var.Y1.c(hashMap.size(), true);
    }
}
