package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class tj3 implements ph9 {
    public final byte a;
    public final om3 b;

    public tj3(om3 om3Var, byte b) {
        this.a = b;
        this.b = om3Var;
    }

    @Override
    public final void e(int i, View view) {
        ml4 ml4Var;
        byte b = this.a;
        om3 om3Var = this.b;
        switch (b) {
            case 0:
                Object obj = om3Var.D0.y0.G(i).H;
                if (obj instanceof fc7) {
                    fc7 fc7Var = (fc7) obj;
                    Bundle bundle = new Bundle();
                    int i2 = (fc7.E0(fc7Var.k) > 0L ? 1 : (fc7.E0(fc7Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = fc7Var.k;
                    if (i2 >= 0) {
                        bundle.putLong("user_id", fc7.E0(message));
                    } else {
                        bundle.putLong("chat_id", -fc7.E0(message));
                    }
                    bundle.putInt("message_id", fc7Var.i1());
                    zv1 zv1Var = new zv1(bundle);
                    om3.C3(zv1Var, fc7Var);
                    om3Var.presentFragment(zv1Var);
                    return;
                } else if (obj instanceof mhb) {
                    mhb mhbVar = (mhb) obj;
                    Bundle j = j47.j(3, "type");
                    j.putString("hashtag", mhbVar.C);
                    j.putInt("storiesCount", mhbVar.J);
                    om3Var.presentFragment(new bu6(j, null));
                    return;
                } else {
                    return;
                }
            default:
                om3Var.c0.P0(true);
                ArrayList arrayList = om3Var.c0.f3;
                if (arrayList.isEmpty()) {
                    ml4Var = ol4.k3[i];
                } else {
                    ml4Var = (ml4) arrayList.get(i);
                }
                om3Var.B2(ml4Var);
                return;
        }
    }
}
