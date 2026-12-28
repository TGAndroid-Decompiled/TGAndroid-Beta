package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class rt8 implements ye9 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public rt8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void f(int i, View view) {
        id9 id9Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                xt8 xt8Var = (xt8) obj;
                if (view instanceof mt8) {
                    mt8 mt8Var = (mt8) view;
                    PremiumPreviewFragment.D0(i2, mt8Var.f.a);
                    xt8Var.t(new lt8(eVar, (int) mt8Var.f.a, false));
                    return;
                }
                return;
            default:
                r4a r4aVar = (r4a) obj;
                ArrayList arrayList = r4aVar.r;
                sc8 sc8Var = r4aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!b6f.h(i2).p()) {
                        new lt8(eVar, 24, true).show();
                        return;
                    }
                    long j = ((o4a) arrayList.get(i)).a.h;
                    if (r4aVar.h == j) {
                        id9Var = null;
                    } else {
                        id9Var = ((o4a) arrayList.get(i)).a;
                    }
                    if (r4aVar.f(id9Var)) {
                        for (int i3 = 0; i3 < sc8Var.getChildCount(); i3++) {
                            if (sc8Var.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    sc8Var.C0(-nm.M(f), 0, null);
                                } else if (i3 >= sc8Var.getChildCount() - 2) {
                                    if (i3 == sc8Var.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    sc8Var.C0(nm.M(f), 0, null);
                                }
                            }
                        }
                        sc8Var.P(new b62((byte) 3));
                        if (r4aVar.h == j) {
                            r4aVar.h = 0L;
                            return;
                        }
                        r4aVar.h = j;
                        ((q4a) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
