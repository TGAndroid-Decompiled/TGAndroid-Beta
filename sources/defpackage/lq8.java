package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class lq8 implements ac9 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public lq8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void c(int i, View view) {
        fa9 fa9Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                qq8 qq8Var = (qq8) obj;
                if (view instanceof eq8) {
                    eq8 eq8Var = (eq8) view;
                    PremiumPreviewFragment.v0(i2, eq8Var.f.a);
                    qq8Var.t(new dq8(eVar, (int) eq8Var.f.a, false));
                    return;
                }
                return;
            default:
                a2a a2aVar = (a2a) obj;
                ArrayList arrayList = a2aVar.r;
                s1a s1aVar = a2aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!ygc.h(i2).p()) {
                        new dq8(eVar, 24, true).show();
                        return;
                    }
                    long j = ((x1a) arrayList.get(i)).a.h;
                    if (a2aVar.h == j) {
                        fa9Var = null;
                    } else {
                        fa9Var = ((x1a) arrayList.get(i)).a;
                    }
                    if (a2aVar.f(fa9Var)) {
                        for (int i3 = 0; i3 < s1aVar.getChildCount(); i3++) {
                            if (s1aVar.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    s1aVar.A0(-ol.M(f), 0, null);
                                } else if (i3 >= s1aVar.getChildCount() - 2) {
                                    if (i3 == s1aVar.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    s1aVar.A0(ol.M(f), 0, null);
                                }
                            }
                        }
                        s1aVar.N(new d62((byte) 3));
                        if (a2aVar.h == j) {
                            a2aVar.h = 0L;
                            return;
                        }
                        a2aVar.h = j;
                        ((z1a) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
