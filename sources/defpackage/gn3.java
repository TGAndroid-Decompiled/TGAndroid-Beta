package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class gn3 implements co9 {
    public final byte a;
    public final zp3 b;

    public gn3(zp3 zp3Var, byte b) {
        this.a = b;
        this.b = zp3Var;
    }

    @Override
    public final void e(int i, View view) {
        eq4 eq4Var;
        byte b = this.a;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                Object obj = zp3Var.G0.B0.G(i).H;
                if (obj instanceof vh7) {
                    vh7 vh7Var = (vh7) obj;
                    Bundle bundle = new Bundle();
                    int i2 = (vh7.E0(vh7Var.k) > 0L ? 1 : (vh7.E0(vh7Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = vh7Var.k;
                    if (i2 >= 0) {
                        bundle.putLong("user_id", vh7.E0(message));
                    } else {
                        bundle.putLong("chat_id", -vh7.E0(message));
                    }
                    bundle.putInt("message_id", vh7Var.i1());
                    rx1 rx1Var = new rx1(bundle);
                    zp3.J3(rx1Var, vh7Var);
                    zp3Var.presentFragment(rx1Var);
                    return;
                } else if (obj instanceof apb) {
                    apb apbVar = (apb) obj;
                    Bundle i3 = de9.i(3, "type");
                    i3.putString("hashtag", apbVar.C);
                    i3.putInt("storiesCount", apbVar.J);
                    zp3Var.presentFragment(new xz6(i3, null));
                    return;
                } else {
                    return;
                }
            default:
                zp3Var.f0.P0(true);
                ArrayList arrayList = zp3Var.f0.i3;
                if (arrayList.isEmpty()) {
                    eq4Var = gq4.n3[i];
                } else {
                    eq4Var = (eq4) arrayList.get(i);
                }
                zp3Var.I2(eq4Var);
                return;
        }
    }
}
