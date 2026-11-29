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
public final class r4d {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public t5d a;
    public final FrameLayout b;
    public int c;
    public final jb9 d = new jb9(0, false);

    public r4d(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = lkc.a;
        if (Build.VERSION.SDK_INT >= 30) {
            c5d.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = a5d.e;
        View.OnApplyWindowInsetsListener z4dVar = new z4d(frameLayout, this);
        frameLayout.setTag(2131296700, z4dVar);
        if (frameLayout.getTag(2131296688) == null && frameLayout.getTag(2131296689) == null) {
            frameLayout.setOnApplyWindowInsetsListener(z4dVar);
        }
    }

    public static t5d a(t5d t5dVar, View view, View view2) {
        if (view != null && view2 != null && t5dVar != null) {
            RectF rectF = e;
            if (amc.c(view, view2, rectF)) {
                Rect rect = f;
                rectF.round(rect);
                int i = rect.left;
                int i2 = rect.top;
                int width = view2.getWidth() - rect.right;
                int height = view2.getHeight() - rect.bottom;
                if (i == 0 && i2 == 0 && width == 0 && height == 0) {
                    return t5dVar;
                }
                return t5dVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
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
                ((q4d) it.next()).P();
            }
        }
    }

    public final void c(t5d t5dVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((e5d) it.next()).a.c();
        }
        if (nwd.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                q4d q4dVar = (q4d) it2.next();
                t5d a = a(t5dVar, q4dVar.R(), this.b);
                if (a != null) {
                    q4dVar.o(a);
                }
            }
        }
    }
}
