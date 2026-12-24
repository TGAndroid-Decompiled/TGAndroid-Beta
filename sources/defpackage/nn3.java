package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class nn3 implements io9 {
    public final byte a;
    public final gq3 b;

    public nn3(gq3 gq3Var, byte b) {
        this.a = b;
        this.b = gq3Var;
    }

    @Override
    public final void d(int i, View view) {
        nq4 nq4Var;
        byte b = this.a;
        gq3 gq3Var = this.b;
        switch (b) {
            case 0:
                Object obj = gq3Var.G0.B0.G(i).H;
                if (obj instanceof fi7) {
                    fi7 fi7Var = (fi7) obj;
                    Bundle bundle = new Bundle();
                    int i2 = (fi7.E0(fi7Var.k) > 0L ? 1 : (fi7.E0(fi7Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = fi7Var.k;
                    if (i2 >= 0) {
                        bundle.putLong("user_id", fi7.E0(message));
                    } else {
                        bundle.putLong("chat_id", -fi7.E0(message));
                    }
                    bundle.putInt("message_id", fi7Var.i1());
                    yx1 yx1Var = new yx1(bundle);
                    gq3.J3(yx1Var, fi7Var);
                    gq3Var.presentFragment(yx1Var);
                    return;
                } else if (obj instanceof hpb) {
                    hpb hpbVar = (hpb) obj;
                    Bundle i3 = dg9.i(3, "type");
                    i3.putString("hashtag", hpbVar.C);
                    i3.putInt("storiesCount", hpbVar.J);
                    gq3Var.presentFragment(new f07(i3, null));
                    return;
                } else {
                    return;
                }
            default:
                gq3Var.f0.P0(true);
                ArrayList arrayList = gq3Var.f0.i3;
                if (arrayList.isEmpty()) {
                    nq4Var = pq4.n3[i];
                } else {
                    nq4Var = (nq4) arrayList.get(i);
                }
                gq3Var.I2(nq4Var);
                return;
        }
    }
}
