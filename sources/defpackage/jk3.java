package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class jk3 implements qg9 {
    public final byte a;
    public final an3 b;

    public jk3(an3 an3Var, byte b) {
        this.a = b;
        this.b = an3Var;
    }

    @Override
    public final void f(int i, View view) {
        lm4 lm4Var;
        byte b = this.a;
        an3 an3Var = this.b;
        switch (b) {
            case 0:
                Object obj = an3Var.G0.B0.G(i).H;
                if (obj instanceof dc7) {
                    dc7 dc7Var = (dc7) obj;
                    Bundle bundle = new Bundle();
                    int i2 = (dc7.E0(dc7Var.k) > 0L ? 1 : (dc7.E0(dc7Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = dc7Var.k;
                    if (i2 >= 0) {
                        bundle.putLong("user_id", dc7.E0(message));
                    } else {
                        bundle.putLong("chat_id", -dc7.E0(message));
                    }
                    bundle.putInt("message_id", dc7Var.j1());
                    yv1 yv1Var = new yv1(bundle);
                    an3.J3(yv1Var, dc7Var);
                    an3Var.presentFragment(yv1Var);
                    return;
                } else if (obj instanceof kfb) {
                    kfb kfbVar = (kfb) obj;
                    Bundle i3 = y69.i(3, "type");
                    i3.putString("hashtag", kfbVar.C);
                    i3.putInt("storiesCount", kfbVar.J);
                    an3Var.presentFragment(new gu6(i3, null));
                    return;
                } else {
                    return;
                }
            default:
                an3Var.f0.P0(true);
                ArrayList arrayList = an3Var.f0.i3;
                if (arrayList.isEmpty()) {
                    lm4Var = nm4.n3[i];
                } else {
                    lm4Var = (lm4) arrayList.get(i);
                }
                an3Var.I2(lm4Var);
                return;
        }
    }
}
