package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ln3 implements in9 {
    public final byte a;
    public final eq3 b;

    public ln3(eq3 eq3Var, byte b) {
        this.a = b;
        this.b = eq3Var;
    }

    @Override
    public final void d(int i, View view) {
        lq4 lq4Var;
        byte b = this.a;
        eq3 eq3Var = this.b;
        switch (b) {
            case 0:
                Object obj = eq3Var.G0.B0.G(i).H;
                if (obj instanceof qh7) {
                    qh7 qh7Var = (qh7) obj;
                    Bundle bundle = new Bundle();
                    int i2 = (qh7.E0(qh7Var.k) > 0L ? 1 : (qh7.E0(qh7Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = qh7Var.k;
                    if (i2 >= 0) {
                        bundle.putLong("user_id", qh7.E0(message));
                    } else {
                        bundle.putLong("chat_id", -qh7.E0(message));
                    }
                    bundle.putInt("message_id", qh7Var.i1());
                    wx1 wx1Var = new wx1(bundle);
                    eq3.J3(wx1Var, qh7Var);
                    eq3Var.presentFragment(wx1Var);
                    return;
                } else if (obj instanceof iob) {
                    iob iobVar = (iob) obj;
                    Bundle i3 = hd9.i(3, "type");
                    i3.putString("hashtag", iobVar.C);
                    i3.putInt("storiesCount", iobVar.J);
                    eq3Var.presentFragment(new qz6(i3, null));
                    return;
                } else {
                    return;
                }
            default:
                eq3Var.f0.P0(true);
                ArrayList arrayList = eq3Var.f0.i3;
                if (arrayList.isEmpty()) {
                    lq4Var = nq4.n3[i];
                } else {
                    lq4Var = (lq4) arrayList.get(i);
                }
                eq3Var.I2(lq4Var);
                return;
        }
    }
}
