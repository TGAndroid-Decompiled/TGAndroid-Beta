package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class au8 implements sf9 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public au8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void c(int i, View view) {
        yd9 yd9Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                fu8 fu8Var = (fu8) obj;
                if (view instanceof tt8) {
                    tt8 tt8Var = (tt8) view;
                    PremiumPreviewFragment.w0(i2, tt8Var.f.a);
                    fu8Var.t(new st8(eVar, (int) tt8Var.f.a, false));
                    return;
                }
                return;
            default:
                m5a m5aVar = (m5a) obj;
                ArrayList arrayList = m5aVar.r;
                xc9 xc9Var = m5aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!glc.h(i2).p()) {
                        new st8(eVar, 24, true).show();
                        return;
                    }
                    long j = ((j5a) arrayList.get(i)).a.h;
                    if (m5aVar.h == j) {
                        yd9Var = null;
                    } else {
                        yd9Var = ((j5a) arrayList.get(i)).a;
                    }
                    if (m5aVar.f(yd9Var)) {
                        for (int i3 = 0; i3 < xc9Var.getChildCount(); i3++) {
                            if (xc9Var.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    xc9Var.B0(-bm.M(f), 0, null);
                                } else if (i3 >= xc9Var.getChildCount() - 2) {
                                    if (i3 == xc9Var.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    xc9Var.B0(bm.M(f), 0, null);
                                }
                            }
                        }
                        xc9Var.O(new j62((byte) 3));
                        if (m5aVar.h == j) {
                            m5aVar.h = 0L;
                            return;
                        }
                        m5aVar.h = j;
                        ((l5a) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
