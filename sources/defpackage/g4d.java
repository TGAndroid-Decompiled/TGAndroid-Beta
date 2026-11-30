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
public final class g4d {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public i5d a;
    public final FrameLayout b;
    public int c;
    public final za9 d = new za9(0, false);

    public g4d(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = zjc.a;
        if (Build.VERSION.SDK_INT >= 30) {
            r4d.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = p4d.e;
        View.OnApplyWindowInsetsListener o4dVar = new o4d(frameLayout, this);
        frameLayout.setTag(2131296700, o4dVar);
        if (frameLayout.getTag(2131296688) == null && frameLayout.getTag(2131296689) == null) {
            frameLayout.setOnApplyWindowInsetsListener(o4dVar);
        }
    }

    public static i5d a(i5d i5dVar, View view, View view2) {
        if (view != null && view2 != null && i5dVar != null) {
            RectF rectF = e;
            if (plc.c(view, view2, rectF)) {
                Rect rect = f;
                rectF.round(rect);
                int i = rect.left;
                int i2 = rect.top;
                int width = view2.getWidth() - rect.right;
                int height = view2.getHeight() - rect.bottom;
                if (i == 0 && i2 == 0 && width == 0 && height == 0) {
                    return i5dVar;
                }
                return i5dVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
            }
            return null;
        }
        return null;
    }

    public final void b() {
        int i = this.c - 1;
        this.c = i;
        if (i == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((f4d) it.next()).O();
            }
        }
    }

    public final void c(i5d i5dVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((t4d) it.next()).a.c();
        }
        if (svd.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                f4d f4dVar = (f4d) it2.next();
                i5d a = a(i5dVar, f4dVar.Q(), this.b);
                if (a != null) {
                    f4dVar.o(a);
                }
            }
        }
    }
}
