package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class ur8 implements hd9 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public ur8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void c(int i, View view) {
        nb9 nb9Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                zr8 zr8Var = (zr8) obj;
                if (view instanceof nr8) {
                    nr8 nr8Var = (nr8) view;
                    PremiumPreviewFragment.v0(i2, nr8Var.f.a);
                    zr8Var.t(new mr8(eVar, (int) nr8Var.f.a, false));
                    return;
                }
                return;
            default:
                g3a g3aVar = (g3a) obj;
                ArrayList arrayList = g3aVar.r;
                y2a y2aVar = g3aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!nic.h(i2).p()) {
                        new mr8(eVar, 24, true).show();
                        return;
                    }
                    long j = ((d3a) arrayList.get(i)).a.h;
                    if (g3aVar.h == j) {
                        nb9Var = null;
                    } else {
                        nb9Var = ((d3a) arrayList.get(i)).a;
                    }
                    if (g3aVar.f(nb9Var)) {
                        for (int i3 = 0; i3 < y2aVar.getChildCount(); i3++) {
                            if (y2aVar.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    y2aVar.A0(-pl.M(f), 0, null);
                                } else if (i3 >= y2aVar.getChildCount() - 2) {
                                    if (i3 == y2aVar.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    y2aVar.A0(pl.M(f), 0, null);
                                }
                            }
                        }
                        y2aVar.N(new d62((byte) 3));
                        if (g3aVar.h == j) {
                            g3aVar.h = 0L;
                            return;
                        }
                        g3aVar.h = j;
                        ((f3a) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
