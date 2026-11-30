package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class jn8 implements z89 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public jn8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void e(int i, View view) {
        e79 e79Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                on8 on8Var = (on8) obj;
                if (view instanceof bn8) {
                    bn8 bn8Var = (bn8) view;
                    PremiumPreviewFragment.t0(i2, bn8Var.f.a);
                    on8Var.u(new an8(eVar, (int) bn8Var.f.a, false));
                    return;
                }
                return;
            default:
                zy9 zy9Var = (zy9) obj;
                ArrayList arrayList = zy9Var.r;
                ry9 ry9Var = zy9Var.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!pdc.h(i2).p()) {
                        new an8(eVar, 24, true).show();
                        return;
                    }
                    long j = ((wy9) arrayList.get(i)).a.h;
                    if (zy9Var.h == j) {
                        e79Var = null;
                    } else {
                        e79Var = ((wy9) arrayList.get(i)).a;
                    }
                    if (zy9Var.f(e79Var)) {
                        for (int i3 = 0; i3 < ry9Var.getChildCount(); i3++) {
                            if (ry9Var.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    ry9Var.z0(-gl.M(f), 0, null);
                                } else if (i3 >= ry9Var.getChildCount() - 2) {
                                    if (i3 == ry9Var.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    ry9Var.z0(gl.M(f), 0, null);
                                }
                            }
                        }
                        ry9Var.N(new y42((byte) 3));
                        if (zy9Var.h == j) {
                            zy9Var.h = 0L;
                            return;
                        }
                        zy9Var.h = j;
                        ((yy9) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
