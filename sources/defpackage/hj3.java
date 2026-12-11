package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class hj3 implements me9 {
    public final byte a;
    public final am3 b;

    public hj3(am3 am3Var, byte b) {
        this.a = b;
        this.b = am3Var;
    }

    @Override
    public final void d(int i, View view) {
        bl4 bl4Var;
        byte b = this.a;
        am3 am3Var = this.b;
        switch (b) {
            case 0:
                Object obj = am3Var.D0.y0.G(i).H;
                if (obj instanceof ca7) {
                    ca7 ca7Var = (ca7) obj;
                    Bundle bundle = new Bundle();
                    int i2 = (ca7.B0(ca7Var.k) > 0L ? 1 : (ca7.B0(ca7Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = ca7Var.k;
                    if (i2 >= 0) {
                        bundle.putLong("user_id", ca7.B0(message));
                    } else {
                        bundle.putLong("chat_id", -ca7.B0(message));
                    }
                    bundle.putInt("message_id", ca7Var.f1());
                    hw1 hw1Var = new hw1(bundle);
                    am3.C3(hw1Var, ca7Var);
                    am3Var.presentFragment(hw1Var);
                    return;
                } else if (obj instanceof aeb) {
                    aeb aebVar = (aeb) obj;
                    Bundle j = xz6.j(3, "type");
                    j.putString("hashtag", aebVar.C);
                    j.putInt("storiesCount", aebVar.J);
                    am3Var.presentFragment(new zr6(j, null));
                    return;
                } else {
                    return;
                }
            default:
                am3Var.c0.N0(true);
                ArrayList arrayList = am3Var.c0.g3;
                if (arrayList.isEmpty()) {
                    bl4Var = dl4.l3[i];
                } else {
                    bl4Var = (bl4) arrayList.get(i);
                }
                am3Var.B2(bl4Var);
                return;
        }
    }
}
