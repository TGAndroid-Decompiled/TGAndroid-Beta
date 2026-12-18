package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class u09 implements pm9 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public u09(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void d(int i, View view) {
        vk9 vk9Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                z09 z09Var = (z09) obj;
                if (view instanceof n09) {
                    n09 n09Var = (n09) view;
                    PremiumPreviewFragment.D0(i2, n09Var.f.a);
                    z09Var.t(new m09(eVar, (int) n09Var.f.a, false));
                    return;
                }
                return;
            default:
                fda fdaVar = (fda) obj;
                ArrayList arrayList = fdaVar.r;
                mca mcaVar = fdaVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!ztc.h(i2).p()) {
                        new m09(eVar, 24, true).show();
                        return;
                    }
                    long j = ((cda) arrayList.get(i)).a.h;
                    if (fdaVar.h == j) {
                        vk9Var = null;
                    } else {
                        vk9Var = ((cda) arrayList.get(i)).a;
                    }
                    if (fdaVar.f(vk9Var)) {
                        for (int i3 = 0; i3 < mcaVar.getChildCount(); i3++) {
                            if (mcaVar.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    mcaVar.C0(-cm.M(f), 0, null);
                                } else if (i3 >= mcaVar.getChildCount() - 2) {
                                    if (i3 == mcaVar.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    mcaVar.C0(cm.M(f), 0, null);
                                }
                            }
                        }
                        mcaVar.P(new l72((byte) 3));
                        if (fdaVar.h == j) {
                            fdaVar.h = 0L;
                            return;
                        }
                        fdaVar.h = j;
                        ((eda) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
