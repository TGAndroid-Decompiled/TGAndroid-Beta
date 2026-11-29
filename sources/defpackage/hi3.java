package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hi3 implements i99 {
    public final byte a;
    public final bl3 b;

    public hi3(bl3 bl3Var, byte b) {
        this.a = b;
        this.b = bl3Var;
    }

    @Override
    public final void d(int i, View view) {
        vi4 vi4Var;
        byte b = this.a;
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                Object obj = bl3Var.D0.y0.G(i).H;
                if (obj instanceof s67) {
                    s67 s67Var = (s67) obj;
                    Bundle bundle = new Bundle();
                    int i2 = (s67.B0(s67Var.k) > 0L ? 1 : (s67.B0(s67Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = s67Var.k;
                    if (i2 >= 0) {
                        bundle.putLong("user_id", s67.B0(message));
                    } else {
                        bundle.putLong("chat_id", -s67.B0(message));
                    }
                    bundle.putInt("message_id", s67Var.e1());
                    zv1 zv1Var = new zv1(bundle);
                    bl3.C3(zv1Var, s67Var);
                    bl3Var.presentFragment(zv1Var);
                    return;
                } else if (obj instanceof n8b) {
                    n8b n8bVar = (n8b) obj;
                    Bundle j = ow6.j(3, "type");
                    j.putString("hashtag", n8bVar.C);
                    j.putInt("storiesCount", n8bVar.J);
                    bl3Var.presentFragment(new co6(j, null));
                    return;
                } else {
                    return;
                }
            default:
                bl3Var.c0.K0(true);
                ArrayList arrayList = bl3Var.c0.f3;
                if (arrayList.isEmpty()) {
                    vi4Var = xi4.k3[i];
                } else {
                    vi4Var = (vi4) arrayList.get(i);
                }
                bl3Var.B2(vi4Var);
                return;
        }
    }
}
