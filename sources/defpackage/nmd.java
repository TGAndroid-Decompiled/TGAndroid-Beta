package defpackage;

import android.graphics.Rect;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class nmd extends oe4 {
    public final Rect o;
    public final pmd p;

    public nmd(pmd pmdVar, pmd pmdVar2) {
        super(pmdVar2);
        this.p = pmdVar;
        this.o = new Rect();
    }

    @Override
    public final int g(float f, float f2) {
        int i;
        pmd pmdVar = this.p;
        int childCount = pmdVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            imd e = pmdVar.e(i2);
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
        pmd pmdVar = this.p;
        int childCount = pmdVar.getChildCount();
        for (int i = 0; i < childCount; i++) {
            imd e = pmdVar.e(i);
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
            pmd pmdVar = this.p;
            if (i < pmdVar.getChildCount()) {
                imd e = pmdVar.e(i);
                int i2 = e.p;
                int i3 = e.q;
                rect.set(i2, i3, e.k + i2, e.l + i3);
                v4Var.h(rect);
                v4Var.i("android.widget.TextView");
                v4Var.a.setEnabled(true);
                hmd hmdVar = e.b;
                if (hmdVar != null) {
                    str = hmdVar.getText();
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
