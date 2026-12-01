package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class sp8 implements eb9 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public sp8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void c(int i, View view) {
        k99 k99Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                xp8 xp8Var = (xp8) obj;
                if (view instanceof lp8) {
                    lp8 lp8Var = (lp8) view;
                    PremiumPreviewFragment.u0(i2, lp8Var.f.a);
                    xp8Var.t(new kp8(eVar, (int) lp8Var.f.a, false));
                    return;
                }
                return;
            default:
                g1a g1aVar = (g1a) obj;
                ArrayList arrayList = g1aVar.r;
                y0a y0aVar = g1aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!yfc.h(i2).p()) {
                        new kp8(eVar, 24, true).show();
                        return;
                    }
                    long j = ((d1a) arrayList.get(i)).a.h;
                    if (g1aVar.h == j) {
                        k99Var = null;
                    } else {
                        k99Var = ((d1a) arrayList.get(i)).a;
                    }
                    if (g1aVar.f(k99Var)) {
                        for (int i3 = 0; i3 < y0aVar.getChildCount(); i3++) {
                            if (y0aVar.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    y0aVar.A0(-gl.M(f), 0, null);
                                } else if (i3 >= y0aVar.getChildCount() - 2) {
                                    if (i3 == y0aVar.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    y0aVar.A0(gl.M(f), 0, null);
                                }
                            }
                        }
                        y0aVar.N(new q52((byte) 3));
                        if (g1aVar.h == j) {
                            g1aVar.h = 0L;
                            return;
                        }
                        g1aVar.h = j;
                        ((f1a) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
