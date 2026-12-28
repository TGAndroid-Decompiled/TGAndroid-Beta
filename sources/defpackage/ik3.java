package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ik3 implements ye9 {
    public final byte a;
    public final zm3 b;

    public ik3(zm3 zm3Var, byte b) {
        this.a = b;
        this.b = zm3Var;
    }

    @Override
    public final void f(int i, View view) {
        km4 km4Var;
        byte b = this.a;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                Object obj = zm3Var.G0.B0.G(i).H;
                if (obj instanceof xa7) {
                    xa7 xa7Var = (xa7) obj;
                    Bundle bundle = new Bundle();
                    int i2 = (xa7.E0(xa7Var.k) > 0L ? 1 : (xa7.E0(xa7Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = xa7Var.k;
                    if (i2 >= 0) {
                        bundle.putLong("user_id", xa7.E0(message));
                    } else {
                        bundle.putLong("chat_id", -xa7.E0(message));
                    }
                    bundle.putInt("message_id", xa7Var.j1());
                    yv1 yv1Var = new yv1(bundle);
                    zm3.J3(yv1Var, xa7Var);
                    zm3Var.presentFragment(yv1Var);
                    return;
                } else if (obj instanceof rdb) {
                    rdb rdbVar = (rdb) obj;
                    Bundle i3 = g59.i(3, "type");
                    i3.putString("hashtag", rdbVar.C);
                    i3.putInt("storiesCount", rdbVar.J);
                    zm3Var.presentFragment(new zs6(i3, null));
                    return;
                } else {
                    return;
                }
            default:
                zm3Var.f0.P0(true);
                ArrayList arrayList = zm3Var.f0.i3;
                if (arrayList.isEmpty()) {
                    km4Var = mm4.n3[i];
                } else {
                    km4Var = (km4) arrayList.get(i);
                }
                zm3Var.I2(km4Var);
                return;
        }
    }
}
