package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class cu8 implements uf9 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public cu8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void c(int i, View view) {
        ae9 ae9Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                hu8 hu8Var = (hu8) obj;
                if (view instanceof vt8) {
                    vt8 vt8Var = (vt8) view;
                    PremiumPreviewFragment.w0(i2, vt8Var.f.a);
                    hu8Var.t(new ut8(eVar, (int) vt8Var.f.a, false));
                    return;
                }
                return;
            default:
                o5a o5aVar = (o5a) obj;
                ArrayList arrayList = o5aVar.r;
                zc9 zc9Var = o5aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!ilc.h(i2).p()) {
                        new ut8(eVar, 24, true).show();
                        return;
                    }
                    long j = ((l5a) arrayList.get(i)).a.h;
                    if (o5aVar.h == j) {
                        ae9Var = null;
                    } else {
                        ae9Var = ((l5a) arrayList.get(i)).a;
                    }
                    if (o5aVar.f(ae9Var)) {
                        for (int i3 = 0; i3 < zc9Var.getChildCount(); i3++) {
                            if (zc9Var.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    zc9Var.B0(-bm.M(f), 0, null);
                                } else if (i3 >= zc9Var.getChildCount() - 2) {
                                    if (i3 == zc9Var.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    zc9Var.B0(bm.M(f), 0, null);
                                }
                            }
                        }
                        zc9Var.O(new j62((byte) 3));
                        if (o5aVar.h == j) {
                            o5aVar.h = 0L;
                            return;
                        }
                        o5aVar.h = j;
                        ((n5a) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
