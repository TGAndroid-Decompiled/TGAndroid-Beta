package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
public class qad {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public sbd a;
    public final FrameLayout b;
    public int c;
    public final ug9 d = new ug9(0, false);

    public qad(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = aqc.a;
        if (Build.VERSION.SDK_INT >= 30) {
            bbd.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = zad.e;
        View.OnApplyWindowInsetsListener yadVar = new yad(frameLayout, this);
        frameLayout.setTag(2131296700, yadVar);
        if (frameLayout.getTag(2131296688) == null && frameLayout.getTag(2131296689) == null) {
            frameLayout.setOnApplyWindowInsetsListener(yadVar);
        }
    }

    public static sbd a(sbd sbdVar, View view, View view2) {
        if (view != null && view2 != null && sbdVar != null) {
            RectF rectF = e;
            if (prc.c(view, view2, rectF)) {
                Rect rect = f;
                rectF.round(rect);
                int i = rect.left;
                int i2 = rect.top;
                int width = view2.getWidth() - rect.right;
                int height = view2.getHeight() - rect.bottom;
                if (i == 0 && i2 == 0 && width == 0 && height == 0) {
                    return sbdVar;
                }
                return sbdVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
            }
            return null;
        }
        return null;
    }

    public void b(dbd dbdVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((pad) it.next()).Q();
                }
            }
        }
    }

    public final void d(sbd sbdVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((dbd) it.next()).a.c();
        }
        if (o2e.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                pad padVar = (pad) it2.next();
                sbd a = a(sbdVar, padVar.S(), this.b);
                if (a != null) {
                    padVar.p(a);
                }
            }
        }
    }

    public yxa e(dbd dbdVar, yxa yxaVar) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((pad) it.next()).x();
            }
        }
        this.c++;
        return yxaVar;
    }

    public void c(dbd dbdVar) {
    }
}
