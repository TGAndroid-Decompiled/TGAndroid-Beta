package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class bs8 implements qd9 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public bs8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void d(int i, View view) {
        wb9 wb9Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                gs8 gs8Var = (gs8) obj;
                if (view instanceof ur8) {
                    ur8 ur8Var = (ur8) view;
                    PremiumPreviewFragment.v0(i2, ur8Var.f.a);
                    gs8Var.u(new tr8(eVar, (int) ur8Var.f.a, false));
                    return;
                }
                return;
            default:
                r3a r3aVar = (r3a) obj;
                ArrayList arrayList = r3aVar.r;
                j3a j3aVar = r3aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!uic.h(i2).p()) {
                        new tr8(eVar, 24, true).show();
                        return;
                    }
                    long j = ((o3a) arrayList.get(i)).a.h;
                    if (r3aVar.h == j) {
                        wb9Var = null;
                    } else {
                        wb9Var = ((o3a) arrayList.get(i)).a;
                    }
                    if (r3aVar.f(wb9Var)) {
                        for (int i3 = 0; i3 < j3aVar.getChildCount(); i3++) {
                            if (j3aVar.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    j3aVar.A0(-ul.M(f), 0, null);
                                } else if (i3 >= j3aVar.getChildCount() - 2) {
                                    if (i3 == j3aVar.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    j3aVar.A0(ul.M(f), 0, null);
                                }
                            }
                        }
                        j3aVar.N(new i62((byte) 3));
                        if (r3aVar.h == j) {
                            r3aVar.h = 0L;
                            return;
                        }
                        r3aVar.h = j;
                        ((q3a) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
