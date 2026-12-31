package defpackage;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
public final class si3 implements fb9 {
    public final byte a;
    public final jl3 b;

    public si3(jl3 jl3Var, byte b) {
        this.a = b;
        this.b = jl3Var;
    }

    @Override
    public final void f(int i, View view) {
        yj4 yj4Var;
        byte b = this.a;
        jl3 jl3Var = this.b;
        switch (b) {
            case 0:
                Object obj = jl3Var.G0.B0.G(i).H;
                if (obj instanceof z77) {
                    z77 z77Var = (z77) obj;
                    Bundle bundle = new Bundle();
                    int i2 = (z77.E0(z77Var.k) > 0L ? 1 : (z77.E0(z77Var.k) == 0L ? 0 : -1));
                    fac facVar = z77Var.k;
                    if (i2 >= 0) {
                        bundle.putLong("user_id", z77.E0(facVar));
                    } else {
                        bundle.putLong("chat_id", -z77.E0(facVar));
                    }
                    bundle.putInt("message_id", z77Var.j1());
                    wu1 wu1Var = new wu1(bundle);
                    jl3.J3(wu1Var, z77Var);
                    jl3Var.presentFragment(wu1Var);
                    return;
                } else if (obj instanceof g8b) {
                    g8b g8bVar = (g8b) obj;
                    Bundle h = dd8.h(3, "type");
                    h.putString("hashtag", g8bVar.C);
                    h.putInt("storiesCount", g8bVar.J);
                    jl3Var.presentFragment(new jq6(h, null));
                    return;
                } else {
                    return;
                }
            default:
                jl3Var.f0.P0(true);
                ArrayList arrayList = jl3Var.f0.i3;
                if (arrayList.isEmpty()) {
                    yj4Var = ak4.n3[i];
                } else {
                    yj4Var = (yj4) arrayList.get(i);
                }
                jl3Var.I2(yj4Var);
                return;
        }
    }
}
