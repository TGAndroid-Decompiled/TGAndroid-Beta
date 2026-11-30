package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class kh3 implements fa9 {
    public final byte a;
    public final gk3 b;

    public kh3(gk3 gk3Var, byte b) {
        this.a = b;
        this.b = gk3Var;
    }

    @Override
    public final void d(int i, View view) {
        ti4 ti4Var;
        byte b = this.a;
        gk3 gk3Var = this.b;
        switch (b) {
            case 0:
                Object obj = gk3Var.D0.y0.G(i).H;
                if (obj instanceof a77) {
                    a77 a77Var = (a77) obj;
                    Bundle bundle = new Bundle();
                    int i2 = (a77.B0(a77Var.k) > 0L ? 1 : (a77.B0(a77Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = a77Var.k;
                    if (i2 >= 0) {
                        bundle.putLong("user_id", a77.B0(message));
                    } else {
                        bundle.putLong("chat_id", -a77.B0(message));
                    }
                    bundle.putInt("message_id", a77Var.e1());
                    cv1 cv1Var = new cv1(bundle);
                    gk3.B3(cv1Var, a77Var);
                    gk3Var.presentFragment(cv1Var);
                    return;
                } else if (obj instanceof n9b) {
                    n9b n9bVar = (n9b) obj;
                    Bundle j = uv6.j(3, "type");
                    j.putString("hashtag", n9bVar.C);
                    j.putInt("storiesCount", n9bVar.J);
                    gk3Var.presentFragment(new lo6(j, null));
                    return;
                } else {
                    return;
                }
            default:
                gk3Var.c0.L0(true);
                ArrayList arrayList = gk3Var.c0.f3;
                if (arrayList.isEmpty()) {
                    ti4Var = vi4.k3[i];
                } else {
                    ti4Var = (ti4) arrayList.get(i);
                }
                gk3Var.A2(ti4Var);
                return;
        }
    }
}
