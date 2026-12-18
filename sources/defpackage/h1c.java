package defpackage;

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class h1c extends rd4 {
    public final Rect o;
    public final j1c p;

    public h1c(j1c j1cVar, j1c j1cVar2) {
        super(j1cVar2);
        this.p = j1cVar;
        this.o = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        int i;
        j1c j1cVar = this.p;
        int childCount = j1cVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            c1c e = j1cVar.e(i2);
            int i3 = e.k;
            if (i3 > 0 && (i = e.l) > 0) {
                int i4 = e.p;
                if (f >= i4 && f < i4 + i3) {
                    int i5 = e.q;
                    if (f2 >= i5 && f2 < i5 + i) {
                        return i2;
                    }
                }
            }
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final void h(ArrayList arrayList) {
        j1c j1cVar = this.p;
        int childCount = j1cVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            c1c e = j1cVar.e(i);
            if (e.k > 0 && e.l > 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
    }

    @Override
    public final void l(int i, v4 v4Var) {
        String str;
        Rect rect = this.o;
        if (i >= 0) {
            j1c j1cVar = this.p;
            if (i < j1cVar.getChildCount()) {
                c1c e = j1cVar.e(i);
                int i2 = e.p;
                int i3 = e.q;
                rect.set(i2, i3, e.k + i2, e.l + i3);
                v4Var.h(rect);
                v4Var.i("android.widget.TextView");
                v4Var.a.setEnabled(true);
                b1c b1cVar = e.b;
                if (b1cVar != null) {
                    str = b1cVar.getText();
                } else {
                    str = null;
                }
                v4Var.o((str == null || str.length() == 0) ? " " : " ");
                TL_iv.pageTableCell pagetablecell = e.c;
                if (pagetablecell != null && pagetablecell.header) {
                    v4Var.k(true);
                    return;
                }
                return;
            }
        }
        rect.set(0, 0, 1, 1);
        v4Var.h(rect);
        v4Var.p(false);
        v4Var.j("");
    }
}
