package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class rn8 implements i99 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public rn8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void d(int i, View view) {
        l79 l79Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                wn8 wn8Var = (wn8) obj;
                if (view instanceof kn8) {
                    kn8 kn8Var = (kn8) view;
                    PremiumPreviewFragment.v0(i2, kn8Var.f.a);
                    wn8Var.t(new jn8(eVar, (int) kn8Var.f.a, false));
                    return;
                }
                return;
            default:
                iz9 iz9Var = (iz9) obj;
                ArrayList arrayList = iz9Var.r;
                az9 az9Var = iz9Var.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!aec.h(i2).p()) {
                        new jn8(eVar, 24, true).show();
                        return;
                    }
                    long j = ((fz9) arrayList.get(i)).a.h;
                    if (iz9Var.h == j) {
                        l79Var = null;
                    } else {
                        l79Var = ((fz9) arrayList.get(i)).a;
                    }
                    if (iz9Var.f(l79Var)) {
                        for (int i3 = 0; i3 < az9Var.getChildCount(); i3++) {
                            if (az9Var.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    az9Var.y0(-hm.L(f), 0, null);
                                } else if (i3 >= az9Var.getChildCount() - 2) {
                                    if (i3 == az9Var.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    az9Var.y0(hm.L(f), 0, null);
                                }
                            }
                        }
                        az9Var.N(new u52((byte) 3));
                        if (iz9Var.h == j) {
                            iz9Var.h = 0L;
                            return;
                        }
                        iz9Var.h = j;
                        ((hz9) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
