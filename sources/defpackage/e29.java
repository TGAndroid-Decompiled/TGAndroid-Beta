package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class e29 implements co9 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public e29(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void e(int i, View view) {
        jm9 jm9Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                j29 j29Var = (j29) obj;
                if (view instanceof x19) {
                    x19 x19Var = (x19) view;
                    PremiumPreviewFragment.D0(i2, x19Var.f.a);
                    j29Var.t(new w19(eVar, (int) x19Var.f.a, false));
                    return;
                }
                return;
            default:
                mea meaVar = (mea) obj;
                ArrayList arrayList = meaVar.r;
                tda tdaVar = meaVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!mfe.h(i2).p()) {
                        new w19(eVar, 24, true).show();
                        return;
                    }
                    long j = ((jea) arrayList.get(i)).a.h;
                    if (meaVar.h == j) {
                        jm9Var = null;
                    } else {
                        jm9Var = ((jea) arrayList.get(i)).a;
                    }
                    if (meaVar.f(jm9Var)) {
                        for (int i3 = 0; i3 < tdaVar.getChildCount(); i3++) {
                            if (tdaVar.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    tdaVar.C0(-an.M(f), 0, null);
                                } else if (i3 >= tdaVar.getChildCount() - 2) {
                                    if (i3 == tdaVar.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    tdaVar.C0(an.M(f), 0, null);
                                }
                            }
                        }
                        tdaVar.P(new b82((byte) 3));
                        if (meaVar.h == j) {
                            meaVar.h = 0L;
                            return;
                        }
                        meaVar.h = j;
                        ((lea) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
