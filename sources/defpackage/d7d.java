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
public class d7d {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public f8d a;
    public final FrameLayout b;
    public int c;
    public final ld9 d = new ld9(0, false);

    public d7d(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = pmc.a;
        if (Build.VERSION.SDK_INT >= 30) {
            o7d.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = m7d.e;
        View.OnApplyWindowInsetsListener l7dVar = new l7d(frameLayout, this);
        frameLayout.setTag(2131296700, l7dVar);
        if (frameLayout.getTag(2131296688) == null && frameLayout.getTag(2131296689) == null) {
            frameLayout.setOnApplyWindowInsetsListener(l7dVar);
        }
    }

    public static f8d a(f8d f8dVar, View view, View view2) {
        if (view != null && view2 != null && f8dVar != null) {
            RectF rectF = e;
            if (eoc.c(view, view2, rectF)) {
                Rect rect = f;
                rectF.round(rect);
                int i = rect.left;
                int i2 = rect.top;
                int width = view2.getWidth() - rect.right;
                int height = view2.getHeight() - rect.bottom;
                if (i == 0 && i2 == 0 && width == 0 && height == 0) {
                    return f8dVar;
                }
                return f8dVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
            }
            return null;
        }
        return null;
    }

    public void b(q7d q7dVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((c7d) it.next()).Q();
                }
            }
        }
    }

    public final void d(f8d f8dVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((q7d) it.next()).a.c();
        }
        if (bzd.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                c7d c7dVar = (c7d) it2.next();
                f8d a = a(f8dVar, c7dVar.S(), this.b);
                if (a != null) {
                    c7dVar.o(a);
                }
            }
        }
    }

    public xhb e(q7d q7dVar, xhb xhbVar) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((c7d) it.next()).w();
            }
        }
        this.c++;
        return xhbVar;
    }

    public void c(q7d q7dVar) {
    }
}
