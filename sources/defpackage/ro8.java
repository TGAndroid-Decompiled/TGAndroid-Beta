package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class ro8 implements fa9 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public ro8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void d(int i, View view) {
        k89 k89Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                wo8 wo8Var = (wo8) obj;
                if (view instanceof jo8) {
                    jo8 jo8Var = (jo8) view;
                    PremiumPreviewFragment.u0(i2, jo8Var.f.a);
                    wo8Var.t(new io8(eVar, (int) jo8Var.f.a, false));
                    return;
                }
                return;
            default:
                g0a g0aVar = (g0a) obj;
                ArrayList arrayList = g0aVar.r;
                yz9 yz9Var = g0aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!wec.h(i2).p()) {
                        new io8(eVar, 24, true).show();
                        return;
                    }
                    long j = ((d0a) arrayList.get(i)).a.h;
                    if (g0aVar.h == j) {
                        k89Var = null;
                    } else {
                        k89Var = ((d0a) arrayList.get(i)).a;
                    }
                    if (g0aVar.f(k89Var)) {
                        for (int i3 = 0; i3 < yz9Var.getChildCount(); i3++) {
                            if (yz9Var.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    yz9Var.z0(-hl.M(f), 0, null);
                                } else if (i3 >= yz9Var.getChildCount() - 2) {
                                    if (i3 == yz9Var.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    yz9Var.z0(hl.M(f), 0, null);
                                }
                            }
                        }
                        yz9Var.N(new y42((byte) 3));
                        if (g0aVar.h == j) {
                            g0aVar.h = 0L;
                            return;
                        }
                        g0aVar.h = j;
                        ((f0a) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
