package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class sz2 implements hb9 {
    public final ysb a;
    public final Context b;
    public final vz2 c;

    public sz2(vz2 vz2Var, ysb ysbVar, Context context) {
        this.c = vz2Var;
        this.a = ysbVar;
        this.b = context;
    }

    @Override
    public final void c(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        vz2 vz2Var = this.c;
        us4 us4Var = vz2Var.Y1;
        HashMap hashMap = vz2Var.a2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) vz2Var.U1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            us4Var.c((ag5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = vz2Var.d2;
            if (size >= i2) {
                m00.v(ve6.a0(null, null, 2131746831, Integer.valueOf(i2)), new p31(vz2Var.e2, this.a), 2131624068, 36);
                return;
            }
            ag5 ag5Var = new ag5(this.b, tL_help_country);
            ag5Var.setOnClickListener(new pz2(vz2Var, (byte) 4));
            us4Var.a(ag5Var);
            hashMap.put(tL_help_country.iso2, ag5Var);
            z = true;
        }
        if (view instanceof q7a) {
            ((q7a) view).c(z, true);
        }
        vz2Var.U1.O(true);
        vz2Var.V1.c(hashMap.size(), true);
    }
}
