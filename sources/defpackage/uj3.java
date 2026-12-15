package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class uj3 implements sf9 {
    public final byte a;
    public final om3 b;

    public uj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override
    public final void c(int i, View view) {
        ql4 ql4Var;
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                Object obj = om3Var.D0.y0.G(i).H;
                if (obj instanceof bb7) {
                    bb7 bb7Var = (bb7) obj;
                    Bundle bundle = new Bundle();
                    int i2 = (bb7.B0(bb7Var.k) > 0L ? 1 : (bb7.B0(bb7Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = bb7Var.k;
                    if (i2 >= 0) {
                        bundle.putLong("user_id", bb7.B0(message));
                    } else {
                        bundle.putLong("chat_id", -bb7.B0(message));
                    }
                    bundle.putInt("message_id", bb7Var.f1());
                    gw1 gw1Var = new gw1(bundle);
                    om3.C3(gw1Var, bb7Var);
                    om3Var.presentFragment(gw1Var);
                    return;
                } else if (obj instanceof qfb) {
                    qfb qfbVar = (qfb) obj;
                    Bundle j = e37.j(3, "type");
                    j.putString("hashtag", qfbVar.C);
                    j.putInt("storiesCount", qfbVar.J);
                    om3Var.presentFragment(new xs6(j, null));
                    return;
                } else {
                    return;
                }
            default:
                om3Var.c0.O0(true);
                ArrayList arrayList = om3Var.c0.g3;
                if (arrayList.isEmpty()) {
                    ql4Var = sl4.l3[i];
                } else {
                    ql4Var = (ql4) arrayList.get(i);
                }
                om3Var.B2(ql4Var);
                return;
        }
    }
}
