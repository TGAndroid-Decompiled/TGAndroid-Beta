package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class i19 implements in9 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public i19(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void d(int i, View view) {
        pl9 pl9Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                n19 n19Var = (n19) obj;
                if (view instanceof b19) {
                    b19 b19Var = (b19) view;
                    PremiumPreviewFragment.D0(i2, b19Var.f.a);
                    n19Var.t(new a19(eVar, (int) b19Var.f.a, false));
                    return;
                }
                return;
            default:
                uda udaVar = (uda) obj;
                ArrayList arrayList = udaVar.r;
                bda bdaVar = udaVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!yuc.h(i2).p()) {
                        new a19(eVar, 24, true).show();
                        return;
                    }
                    long j = ((rda) arrayList.get(i)).a.h;
                    if (udaVar.h == j) {
                        pl9Var = null;
                    } else {
                        pl9Var = ((rda) arrayList.get(i)).a;
                    }
                    if (udaVar.f(pl9Var)) {
                        for (int i3 = 0; i3 < bdaVar.getChildCount(); i3++) {
                            if (bdaVar.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    bdaVar.C0(-cn.M(f), 0, null);
                                } else if (i3 >= bdaVar.getChildCount() - 2) {
                                    if (i3 == bdaVar.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    bdaVar.C0(cn.M(f), 0, null);
                                }
                            }
                        }
                        bdaVar.P(new g82((byte) 3));
                        if (udaVar.h == j) {
                            udaVar.h = 0L;
                            return;
                        }
                        udaVar.h = j;
                        ((tda) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
