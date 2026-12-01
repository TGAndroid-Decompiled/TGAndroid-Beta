package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class vp8 implements hb9 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public vp8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void c(int i, View view) {
        m99 m99Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                aq8 aq8Var = (aq8) obj;
                if (view instanceof op8) {
                    op8 op8Var = (op8) view;
                    PremiumPreviewFragment.u0(i2, op8Var.f.a);
                    aq8Var.t(new np8(eVar, (int) op8Var.f.a, false));
                    return;
                }
                return;
            default:
                j1a j1aVar = (j1a) obj;
                ArrayList arrayList = j1aVar.r;
                b1a b1aVar = j1aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!bgc.h(i2).p()) {
                        new np8(eVar, 24, true).show();
                        return;
                    }
                    long j = ((g1a) arrayList.get(i)).a.h;
                    if (j1aVar.h == j) {
                        m99Var = null;
                    } else {
                        m99Var = ((g1a) arrayList.get(i)).a;
                    }
                    if (j1aVar.f(m99Var)) {
                        for (int i3 = 0; i3 < b1aVar.getChildCount(); i3++) {
                            if (b1aVar.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    b1aVar.A0(-gl.M(f), 0, null);
                                } else if (i3 >= b1aVar.getChildCount() - 2) {
                                    if (i3 == b1aVar.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    b1aVar.A0(gl.M(f), 0, null);
                                }
                            }
                        }
                        b1aVar.N(new q52((byte) 3));
                        if (j1aVar.h == j) {
                            j1aVar.h = 0L;
                            return;
                        }
                        j1aVar.h = j;
                        ((i1a) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
