package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hh3 implements z89 {
    public final byte a;
    public final dk3 b;

    public hh3(dk3 dk3Var, byte b) {
        this.a = b;
        this.b = dk3Var;
    }

    @Override
    public final void e(int i, View view) {
        mi4 mi4Var;
        byte b = this.a;
        dk3 dk3Var = this.b;
        switch (b) {
            case 0:
                Object obj = dk3Var.D0.y0.G(i).H;
                if (obj instanceof y57) {
                    y57 y57Var = (y57) obj;
                    Bundle bundle = new Bundle();
                    int i2 = (y57.B0(y57Var.k) > 0L ? 1 : (y57.B0(y57Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = y57Var.k;
                    if (i2 >= 0) {
                        bundle.putLong("user_id", y57.B0(message));
                    } else {
                        bundle.putLong("chat_id", -y57.B0(message));
                    }
                    bundle.putInt("message_id", y57Var.e1());
                    cv1 cv1Var = new cv1(bundle);
                    dk3.B3(cv1Var, y57Var);
                    dk3Var.presentFragment(cv1Var);
                    return;
                } else if (obj instanceof g8b) {
                    g8b g8bVar = (g8b) obj;
                    Bundle j = uv6.j(3, "type");
                    j.putString("hashtag", g8bVar.C);
                    j.putInt("storiesCount", g8bVar.J);
                    dk3Var.presentFragment(new jn6(j, null));
                    return;
                } else {
                    return;
                }
            default:
                dk3Var.c0.L0(true);
                ArrayList arrayList = dk3Var.c0.f3;
                if (arrayList.isEmpty()) {
                    mi4Var = oi4.k3[i];
                } else {
                    mi4Var = (mi4) arrayList.get(i);
                }
                dk3Var.A2(mi4Var);
                return;
        }
    }
}
