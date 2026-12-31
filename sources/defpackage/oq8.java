package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class oq8 implements fb9 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public oq8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void f(int i, View view) {
        p99 p99Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                sq8 sq8Var = (sq8) obj;
                if (view instanceof hq8) {
                    hq8 hq8Var = (hq8) view;
                    PremiumPreviewFragment.C0(i2, hq8Var.f.a);
                    sq8Var.t(new gq8(eVar, (int) hq8Var.f.a, false));
                    return;
                }
                return;
            default:
                n0a n0aVar = (n0a) obj;
                ArrayList arrayList = n0aVar.r;
                u98 u98Var = n0aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!zhf.h(i2).p()) {
                        new gq8(eVar, 24, true).show();
                        return;
                    }
                    long j = ((k0a) arrayList.get(i)).a.h;
                    if (n0aVar.h == j) {
                        p99Var = null;
                    } else {
                        p99Var = ((k0a) arrayList.get(i)).a;
                    }
                    if (n0aVar.f(p99Var)) {
                        for (int i3 = 0; i3 < u98Var.getChildCount(); i3++) {
                            if (u98Var.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    u98Var.C0(-pm.M(f), 0, null);
                                } else if (i3 >= u98Var.getChildCount() - 2) {
                                    if (i3 == u98Var.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    u98Var.C0(pm.M(f), 0, null);
                                }
                            }
                        }
                        u98Var.P(new y42((byte) 2));
                        if (n0aVar.h == j) {
                            n0aVar.h = 0L;
                            return;
                        }
                        n0aVar.h = j;
                        ((m0a) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
