package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class i29 implements io9 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public i29(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void d(int i, View view) {
        pm9 pm9Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                n29 n29Var = (n29) obj;
                if (view instanceof a29) {
                    a29 a29Var = (a29) view;
                    PremiumPreviewFragment.D0(i2, a29Var.f.a);
                    n29Var.t(new z19(eVar, (int) a29Var.f.a, false));
                    return;
                }
                return;
            default:
                uea ueaVar = (uea) obj;
                ArrayList arrayList = ueaVar.r;
                bea beaVar = ueaVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!hwc.h(i2).p()) {
                        new z19(eVar, 24, true).show();
                        return;
                    }
                    long j = ((rea) arrayList.get(i)).a.h;
                    if (ueaVar.h == j) {
                        pm9Var = null;
                    } else {
                        pm9Var = ((rea) arrayList.get(i)).a;
                    }
                    if (ueaVar.f(pm9Var)) {
                        for (int i3 = 0; i3 < beaVar.getChildCount(); i3++) {
                            if (beaVar.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    beaVar.C0(-cn.M(f), 0, null);
                                } else if (i3 >= beaVar.getChildCount() - 2) {
                                    if (i3 == beaVar.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    beaVar.C0(cn.M(f), 0, null);
                                }
                            }
                        }
                        beaVar.P(new i82((byte) 3));
                        if (ueaVar.h == j) {
                            ueaVar.h = 0L;
                            return;
                        }
                        ueaVar.h = j;
                        ((tea) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
