package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class dj3 implements qd9 {
    public final byte a;
    public final xl3 b;

    public dj3(xl3 xl3Var, byte b) {
        this.a = b;
        this.b = xl3Var;
    }

    @Override
    public final void d(int i, View view) {
        xk4 xk4Var;
        byte b = this.a;
        xl3 xl3Var = this.b;
        switch (b) {
            case 0:
                Object obj = xl3Var.D0.y0.G(i).H;
                if (obj instanceof k97) {
                    k97 k97Var = (k97) obj;
                    Bundle bundle = new Bundle();
                    int i2 = (k97.B0(k97Var.k) > 0L ? 1 : (k97.B0(k97Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = k97Var.k;
                    if (i2 >= 0) {
                        bundle.putLong("user_id", k97.B0(message));
                    } else {
                        bundle.putLong("chat_id", -k97.B0(message));
                    }
                    bundle.putInt("message_id", k97Var.f1());
                    gw1 gw1Var = new gw1(bundle);
                    xl3.B3(gw1Var, k97Var);
                    xl3Var.presentFragment(gw1Var);
                    return;
                } else if (obj instanceof jdb) {
                    jdb jdbVar = (jdb) obj;
                    Bundle j = ez6.j(3, "type");
                    j.putString("hashtag", jdbVar.C);
                    j.putInt("storiesCount", jdbVar.J);
                    xl3Var.presentFragment(new vq6(j, null));
                    return;
                } else {
                    return;
                }
            default:
                xl3Var.c0.N0(true);
                ArrayList arrayList = xl3Var.c0.g3;
                if (arrayList.isEmpty()) {
                    xk4Var = zk4.l3[i];
                } else {
                    xk4Var = (xk4) arrayList.get(i);
                }
                xl3Var.A2(xk4Var);
                return;
        }
    }
}
