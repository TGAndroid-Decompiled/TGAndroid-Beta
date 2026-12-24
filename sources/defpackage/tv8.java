package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class tv8 implements ph9 {
    public final byte a;
    public final int b;
    public final e c;
    public final Object d;

    public tv8(Object obj, int i, e eVar, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = eVar;
    }

    @Override
    public final void e(int i, View view) {
        vf9 vf9Var;
        byte b = this.a;
        e eVar = this.c;
        int i2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                yv8 yv8Var = (yv8) obj;
                if (view instanceof mv8) {
                    mv8 mv8Var = (mv8) view;
                    PremiumPreviewFragment.w0(i2, mv8Var.f.a);
                    yv8Var.t(new lv8(eVar, (int) mv8Var.f.a, false));
                    return;
                }
                return;
            default:
                k7a k7aVar = (k7a) obj;
                ArrayList arrayList = k7aVar.r;
                r6a r6aVar = k7aVar.d;
                if (i >= 0 && i < arrayList.size()) {
                    if (!znc.h(i2).p()) {
                        new lv8(eVar, 24, true).show();
                        return;
                    }
                    long j = ((h7a) arrayList.get(i)).a.h;
                    if (k7aVar.h == j) {
                        vf9Var = null;
                    } else {
                        vf9Var = ((h7a) arrayList.get(i)).a;
                    }
                    if (k7aVar.f(vf9Var)) {
                        for (int i3 = 0; i3 < r6aVar.getChildCount(); i3++) {
                            if (r6aVar.getChildAt(i3) == view) {
                                float f = 50.0f;
                                if (i3 <= 1) {
                                    if (i3 == 0) {
                                        f = 90.0f;
                                    }
                                    r6aVar.C0(-bm.M(f), 0, null);
                                } else if (i3 >= r6aVar.getChildCount() - 2) {
                                    if (i3 == r6aVar.getChildCount() - 1) {
                                        f = 80.0f;
                                    }
                                    r6aVar.C0(bm.M(f), 0, null);
                                }
                            }
                        }
                        r6aVar.P(new d62((byte) 3));
                        if (k7aVar.h == j) {
                            k7aVar.h = 0L;
                            return;
                        }
                        k7aVar.h = j;
                        ((j7a) view).a(true, true);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
