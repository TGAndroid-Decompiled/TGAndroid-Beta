package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class kq8 implements zb9 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public kq8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void c(int i, View view) {
        ea9 ea9Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                pq8 pq8Var = (pq8) obj;
                if (view instanceof dq8) {
                    dq8 dq8Var = (dq8) view;
                    PremiumPreviewFragment.v0(i2, dq8Var.f.a);
                    pq8Var.t(new cq8(eVar, (int) dq8Var.f.a, false));
                    return;
                }
                return;
            default:
                z1a z1aVar = (z1a) obj;
                ArrayList arrayList = z1aVar.r;
                r1a r1aVar = z1aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!xgc.h(i2).p()) {
                        new cq8(eVar, 24, true).show();
                        return;
                    }
                    long j = ((w1a) arrayList.get(i)).a.h;
                    if (z1aVar.h == j) {
                        ea9Var = null;
                    } else {
                        ea9Var = ((w1a) arrayList.get(i)).a;
                    }
                    if (z1aVar.f(ea9Var)) {
                        for (int i3 = 0; i3 < r1aVar.getChildCount(); i3++) {
                            if (r1aVar.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    r1aVar.A0(-ol.M(f), 0, null);
                                } else if (i3 >= r1aVar.getChildCount() - 2) {
                                    if (i3 == r1aVar.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    r1aVar.A0(ol.M(f), 0, null);
                                }
                            }
                        }
                        r1aVar.N(new d62((byte) 3));
                        if (z1aVar.h == j) {
                            z1aVar.h = 0L;
                            return;
                        }
                        z1aVar.h = j;
                        ((y1a) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
