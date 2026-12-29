package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class jv8 implements qg9 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public jv8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void f(int i, View view) {
        af9 af9Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                pv8 pv8Var = (pv8) obj;
                if (view instanceof ev8) {
                    ev8 ev8Var = (ev8) view;
                    PremiumPreviewFragment.D0(i2, ev8Var.f.a);
                    pv8Var.t(new dv8(eVar, (int) ev8Var.f.a, false));
                    return;
                }
                return;
            default:
                m6a m6aVar = (m6a) obj;
                ArrayList arrayList = m6aVar.r;
                le8 le8Var = m6aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!t9f.h(i2).p()) {
                        new dv8(eVar, 24, true).show();
                        return;
                    }
                    long j = ((j6a) arrayList.get(i)).a.h;
                    if (m6aVar.h == j) {
                        af9Var = null;
                    } else {
                        af9Var = ((j6a) arrayList.get(i)).a;
                    }
                    if (m6aVar.f(af9Var)) {
                        for (int i3 = 0; i3 < le8Var.getChildCount(); i3++) {
                            if (le8Var.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    le8Var.C0(-nm.M(f), 0, null);
                                } else if (i3 >= le8Var.getChildCount() - 2) {
                                    if (i3 == le8Var.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    le8Var.C0(nm.M(f), 0, null);
                                }
                            }
                        }
                        le8Var.P(new c62((byte) 3));
                        if (m6aVar.h == j) {
                            m6aVar.h = 0L;
                            return;
                        }
                        m6aVar.h = j;
                        ((l6a) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
