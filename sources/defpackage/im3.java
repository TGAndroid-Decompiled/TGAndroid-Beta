package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class im3 implements pm9 {
    public final byte a;
    public final bp3 b;

    public im3(bp3 bp3Var, byte b) {
        this.a = b;
        this.b = bp3Var;
    }

    @Override
    public final void d(int i, View view) {
        hp4 hp4Var;
        byte b = this.a;
        bp3 bp3Var = this.b;
        switch (b) {
            case 0:
                Object obj = bp3Var.G0.B0.G(i).H;
                if (obj instanceof ug7) {
                    ug7 ug7Var = (ug7) obj;
                    Bundle bundle = new Bundle();
                    int i2 = (ug7.B0(ug7Var.k) > 0L ? 1 : (ug7.B0(ug7Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = ug7Var.k;
                    if (i2 >= 0) {
                        bundle.putLong("user_id", ug7.B0(message));
                    } else {
                        bundle.putLong("chat_id", -ug7.B0(message));
                    }
                    bundle.putInt("message_id", ug7Var.f1());
                    zw1 zw1Var = new zw1(bundle);
                    bp3.J3(zw1Var, ug7Var);
                    bp3Var.presentFragment(zw1Var);
                    return;
                } else if (obj instanceof jnb) {
                    jnb jnbVar = (jnb) obj;
                    Bundle j = le9.j(3, "type");
                    j.putString("hashtag", jnbVar.C);
                    j.putInt("storiesCount", jnbVar.J);
                    bp3Var.presentFragment(new uy6(j, null));
                    return;
                } else {
                    return;
                }
            default:
                bp3Var.f0.O0(true);
                ArrayList arrayList = bp3Var.f0.j3;
                if (arrayList.isEmpty()) {
                    hp4Var = jp4.o3[i];
                } else {
                    hp4Var = (hp4) arrayList.get(i);
                }
                bp3Var.I2(hp4Var);
                return;
        }
    }
}
