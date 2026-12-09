package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class gt8 implements ve9 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public gt8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void d(int i, View view) {
        bd9 bd9Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                lt8 lt8Var = (lt8) obj;
                if (view instanceof zs8) {
                    zs8 zs8Var = (zs8) view;
                    PremiumPreviewFragment.v0(i2, zs8Var.f.a);
                    lt8Var.u(new ys8(eVar, (int) zs8Var.f.a, false));
                    return;
                }
                return;
            default:
                m4a m4aVar = (m4a) obj;
                ArrayList arrayList = m4aVar.r;
                t3a t3aVar = m4aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!njc.h(i2).p()) {
                        new ys8(eVar, 24, true).show();
                        return;
                    }
                    long j = ((j4a) arrayList.get(i)).a.h;
                    if (m4aVar.h == j) {
                        bd9Var = null;
                    } else {
                        bd9Var = ((j4a) arrayList.get(i)).a;
                    }
                    if (m4aVar.f(bd9Var)) {
                        for (int i3 = 0; i3 < t3aVar.getChildCount(); i3++) {
                            if (t3aVar.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    t3aVar.A0(-bm.M(f), 0, null);
                                } else if (i3 >= t3aVar.getChildCount() - 2) {
                                    if (i3 == t3aVar.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    t3aVar.A0(bm.M(f), 0, null);
                                }
                            }
                        }
                        t3aVar.N(new m62((byte) 3));
                        if (m4aVar.h == j) {
                            m4aVar.h = 0L;
                            return;
                        }
                        m4aVar.h = j;
                        ((l4a) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
