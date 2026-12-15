package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class uj3 implements rf9 {
    public final byte a;
    public final om3 b;

    public uj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override
    public final void c(int i, View view) {
        pl4 pl4Var;
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                Object obj = om3Var.D0.y0.G(i).H;
                if (obj instanceof ab7) {
                    ab7 ab7Var = (ab7) obj;
                    Bundle bundle = new Bundle();
                    int i2 = (ab7.B0(ab7Var.k) > 0L ? 1 : (ab7.B0(ab7Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = ab7Var.k;
                    if (i2 >= 0) {
                        bundle.putLong("user_id", ab7.B0(message));
                    } else {
                        bundle.putLong("chat_id", -ab7.B0(message));
                    }
                    bundle.putInt("message_id", ab7Var.f1());
                    gw1 gw1Var = new gw1(bundle);
                    om3.C3(gw1Var, ab7Var);
                    om3Var.presentFragment(gw1Var);
                    return;
                } else if (obj instanceof pfb) {
                    pfb pfbVar = (pfb) obj;
                    Bundle j = d37.j(3, "type");
                    j.putString("hashtag", pfbVar.C);
                    j.putInt("storiesCount", pfbVar.J);
                    om3Var.presentFragment(new ws6(j, null));
                    return;
                } else {
                    return;
                }
            default:
                om3Var.c0.O0(true);
                ArrayList arrayList = om3Var.c0.g3;
                if (arrayList.isEmpty()) {
                    pl4Var = rl4.l3[i];
                } else {
                    pl4Var = (pl4) arrayList.get(i);
                }
                om3Var.B2(pl4Var);
                return;
        }
    }
}
