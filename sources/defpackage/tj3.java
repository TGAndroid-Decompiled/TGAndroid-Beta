package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class tj3 implements of9 {
    public final byte a;
    public final nm3 b;

    public tj3(nm3 nm3Var, byte b) {
        this.a = b;
        this.b = nm3Var;
    }

    @Override
    public final void c(int i, View view) {
        nl4 nl4Var;
        byte b = this.a;
        nm3 nm3Var = this.b;
        switch (b) {
            case 0:
                Object obj = nm3Var.D0.y0.G(i).H;
                if (obj instanceof xa7) {
                    xa7 xa7Var = (xa7) obj;
                    Bundle bundle = new Bundle();
                    int i2 = (xa7.B0(xa7Var.k) > 0L ? 1 : (xa7.B0(xa7Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = xa7Var.k;
                    if (i2 >= 0) {
                        bundle.putLong("user_id", xa7.B0(message));
                    } else {
                        bundle.putLong("chat_id", -xa7.B0(message));
                    }
                    bundle.putInt("message_id", xa7Var.f1());
                    gw1 gw1Var = new gw1(bundle);
                    nm3.C3(gw1Var, xa7Var);
                    nm3Var.presentFragment(gw1Var);
                    return;
                } else if (obj instanceof mfb) {
                    mfb mfbVar = (mfb) obj;
                    Bundle j = a37.j(3, "type");
                    j.putString("hashtag", mfbVar.C);
                    j.putInt("storiesCount", mfbVar.J);
                    nm3Var.presentFragment(new us6(j, null));
                    return;
                } else {
                    return;
                }
            default:
                nm3Var.c0.O0(true);
                ArrayList arrayList = nm3Var.c0.g3;
                if (arrayList.isEmpty()) {
                    nl4Var = pl4.l3[i];
                } else {
                    nl4Var = (nl4) arrayList.get(i);
                }
                nm3Var.B2(nl4Var);
                return;
        }
    }
}
