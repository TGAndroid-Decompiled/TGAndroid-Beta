package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ei3 implements hb9 {
    public final byte a;
    public final yk3 b;

    public ei3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override
    public final void c(int i, View view) {
        qj4 qj4Var;
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                Object obj = yk3Var.D0.y0.G(i).H;
                if (obj instanceof a87) {
                    a87 a87Var = (a87) obj;
                    Bundle bundle = new Bundle();
                    int i2 = (a87.B0(a87Var.k) > 0L ? 1 : (a87.B0(a87Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = a87Var.k;
                    if (i2 >= 0) {
                        bundle.putLong("user_id", a87.B0(message));
                    } else {
                        bundle.putLong("chat_id", -a87.B0(message));
                    }
                    bundle.putInt("message_id", a87Var.e1());
                    ov1 ov1Var = new ov1(bundle);
                    yk3.B3(ov1Var, a87Var);
                    yk3Var.presentFragment(ov1Var);
                    return;
                } else if (obj instanceof rab) {
                    rab rabVar = (rab) obj;
                    Bundle j = sw6.j(3, "type");
                    j.putString("hashtag", rabVar.C);
                    j.putInt("storiesCount", rabVar.J);
                    yk3Var.presentFragment(new kp6(j, null));
                    return;
                } else {
                    return;
                }
            default:
                yk3Var.c0.M0(true);
                ArrayList arrayList = yk3Var.c0.f3;
                if (arrayList.isEmpty()) {
                    qj4Var = sj4.k3[i];
                } else {
                    qj4Var = (qj4) arrayList.get(i);
                }
                yk3Var.A2(qj4Var);
                return;
        }
    }
}
