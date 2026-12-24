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
public class ppd {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public rqd a;
    public final FrameLayout b;
    public int c;
    public final hq9 d = new hq9(0, false);

    public ppd(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = m4d.a;
        if (Build.VERSION.SDK_INT >= 30) {
            aqd.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = ypd.e;
        View.OnApplyWindowInsetsListener xpdVar = new xpd(frameLayout, this);
        frameLayout.setTag(2131296700, xpdVar);
        if (frameLayout.getTag(2131296688) == null && frameLayout.getTag(2131296689) == null) {
            frameLayout.setOnApplyWindowInsetsListener(xpdVar);
        }
    }

    public static rqd a(rqd rqdVar, View view, View view2) {
        if (view != null && view2 != null && rqdVar != null) {
            RectF rectF = e;
            if (c6d.c(view, view2, rectF)) {
                Rect rect = f;
                rectF.round(rect);
                int i = rect.left;
                int i2 = rect.top;
                int width = view2.getWidth() - rect.right;
                int height = view2.getHeight() - rect.bottom;
                if (i == 0 && i2 == 0 && width == 0 && height == 0) {
                    return rqdVar;
                }
                return rqdVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
            }
            return null;
        }
        return null;
    }

    public void b(cqd cqdVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((opd) it.next()).V();
                }
            }
        }
    }

    public final void d(rqd rqdVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((cqd) it.next()).a.c();
        }
        if (the.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                opd opdVar = (opd) it2.next();
                rqd a = a(rqdVar, opdVar.X(), this.b);
                if (a != null) {
                    opdVar.q(a);
                }
            }
        }
    }

    public e6b e(cqd cqdVar, e6b e6bVar) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((opd) it.next()).z();
            }
        }
        this.c++;
        return e6bVar;
    }

    public void c(cqd cqdVar) {
    }
}
