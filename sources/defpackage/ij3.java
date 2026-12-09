package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class ij3 implements ve9 {
    public final byte a;
    public final bm3 b;

    public ij3(bm3 bm3Var, byte b) {
        this.a = b;
        this.b = bm3Var;
    }

    @Override
    public final void d(int i, View view) {
        bl4 bl4Var;
        byte b = this.a;
        bm3 bm3Var = this.b;
        switch (b) {
            case 0:
                Object obj = bm3Var.D0.y0.G(i).H;
                if (obj instanceof pa7) {
                    pa7 pa7Var = (pa7) obj;
                    Bundle bundle = new Bundle();
                    int i2 = (pa7.B0(pa7Var.k) > 0L ? 1 : (pa7.B0(pa7Var.k) == 0L ? 0 : -1));
                    TLRPC.Message message = pa7Var.k;
                    if (i2 >= 0) {
                        bundle.putLong("user_id", pa7.B0(message));
                    } else {
                        bundle.putLong("chat_id", -pa7.B0(message));
                    }
                    bundle.putInt("message_id", pa7Var.f1());
                    kw1 kw1Var = new kw1(bundle);
                    bm3.B3(kw1Var, pa7Var);
                    bm3Var.presentFragment(kw1Var);
                    return;
                } else if (obj instanceof feb) {
                    feb febVar = (feb) obj;
                    Bundle j = j07.j(3, "type");
                    j.putString("hashtag", febVar.C);
                    j.putInt("storiesCount", febVar.J);
                    bm3Var.presentFragment(new as6(j, null));
                    return;
                } else {
                    return;
                }
            default:
                bm3Var.c0.N0(true);
                ArrayList arrayList = bm3Var.c0.g3;
                if (arrayList.isEmpty()) {
                    bl4Var = dl4.l3[i];
                } else {
                    bl4Var = (bl4) arrayList.get(i);
                }
                bm3Var.A2(bl4Var);
                return;
        }
    }
}
