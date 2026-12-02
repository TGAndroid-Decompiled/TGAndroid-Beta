package defpackage;

import android.content.Context;
import android.view.View;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
public final class sz2 implements ib9 {
    public final atb a;
    public final Context b;
    public final vz2 c;

    public sz2(vz2 vz2Var, atb atbVar, Context context) {
        this.c = vz2Var;
        this.a = atbVar;
        this.b = context;
    }

    @Override
    public final void c(int i, View view) {
        TLRPC.TL_help_country tL_help_country;
        vz2 vz2Var = this.c;
        ts4 ts4Var = vz2Var.Y1;
        HashMap hashMap = vz2Var.a2;
        if (i == 0 || (tL_help_country = (TLRPC.TL_help_country) vz2Var.U1.G(i - 1).H) == null) {
            return;
        }
        boolean z = false;
        if (hashMap.containsKey(tL_help_country.iso2)) {
            ts4Var.c((zf5) hashMap.remove(tL_help_country.iso2));
        } else {
            int size = hashMap.size();
            int i2 = vz2Var.d2;
            if (size >= i2) {
                m00.v(ue6.a0(null, null, 2131746826, Integer.valueOf(i2)), new p31(vz2Var.e2, this.a), 2131624068, 36);
                return;
            }
            zf5 zf5Var = new zf5(this.b, tL_help_country);
            zf5Var.setOnClickListener(new pz2(vz2Var, (byte) 4));
            ts4Var.a(zf5Var);
            hashMap.put(tL_help_country.iso2, zf5Var);
            z = true;
        }
        if (view instanceof r7a) {
            ((r7a) view).c(z, true);
        }
        vz2Var.U1.O(true);
        vz2Var.V1.c(hashMap.size(), true);
    }
}
