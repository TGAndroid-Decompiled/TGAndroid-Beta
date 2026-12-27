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
public class u8f {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public w9f a;
    public final FrameLayout b;
    public int c;
    public final bq9 d = new bq9(0, false);

    public u8f(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = sne.a;
        if (Build.VERSION.SDK_INT >= 30) {
            f9f.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = d9f.e;
        View.OnApplyWindowInsetsListener c9fVar = new c9f(frameLayout, this);
        frameLayout.setTag(2131296700, c9fVar);
        if (frameLayout.getTag(2131296688) == null && frameLayout.getTag(2131296689) == null) {
            frameLayout.setOnApplyWindowInsetsListener(c9fVar);
        }
    }

    public static w9f a(w9f w9fVar, View view, View view2) {
        if (view != null && view2 != null && w9fVar != null) {
            RectF rectF = e;
            if (ipe.c(view, view2, rectF)) {
                Rect rect = f;
                rectF.round(rect);
                int i = rect.left;
                int i2 = rect.top;
                int width = view2.getWidth() - rect.right;
                int height = view2.getHeight() - rect.bottom;
                if (i == 0 && i2 == 0 && width == 0 && height == 0) {
                    return w9fVar;
                }
                return w9fVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
            }
            return null;
        }
        return null;
    }

    public void b(h9f h9fVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((t8f) it.next()).V();
                }
            }
        }
    }

    public final void d(w9f w9fVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((h9f) it.next()).a.c();
        }
        if (e1g.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                t8f t8fVar = (t8f) it2.next();
                w9f a = a(w9fVar, t8fVar.X(), this.b);
                if (a != null) {
                    t8fVar.q(a);
                }
            }
        }
    }

    public x5b e(h9f h9fVar, x5b x5bVar) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((t8f) it.next()).y();
            }
        }
        this.c++;
        return x5bVar;
    }

    public void c(h9f h9fVar) {
    }
}
