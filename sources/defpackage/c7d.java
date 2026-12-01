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
public class c7d {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public e8d a;
    public final FrameLayout b;
    public int c;
    public final kd9 d = new kd9(0, false);

    public c7d(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = lmc.a;
        if (Build.VERSION.SDK_INT >= 30) {
            n7d.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = l7d.e;
        View.OnApplyWindowInsetsListener k7dVar = new k7d(frameLayout, this);
        frameLayout.setTag(2131296700, k7dVar);
        if (frameLayout.getTag(2131296688) == null && frameLayout.getTag(2131296689) == null) {
            frameLayout.setOnApplyWindowInsetsListener(k7dVar);
        }
    }

    public static e8d a(e8d e8dVar, View view, View view2) {
        if (view != null && view2 != null && e8dVar != null) {
            RectF rectF = e;
            if (aoc.c(view, view2, rectF)) {
                Rect rect = f;
                rectF.round(rect);
                int i = rect.left;
                int i2 = rect.top;
                int width = view2.getWidth() - rect.right;
                int height = view2.getHeight() - rect.bottom;
                if (i == 0 && i2 == 0 && width == 0 && height == 0) {
                    return e8dVar;
                }
                return e8dVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
            }
            return null;
        }
        return null;
    }

    public void b(p7d p7dVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((b7d) it.next()).P();
                }
            }
        }
    }

    public final void d(e8d e8dVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((p7d) it.next()).a.c();
        }
        if (azd.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                b7d b7dVar = (b7d) it2.next();
                e8d a = a(e8dVar, b7dVar.R(), this.b);
                if (a != null) {
                    b7dVar.o(a);
                }
            }
        }
    }

    public whb e(p7d p7dVar, whb whbVar) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((b7d) it.next()).w();
            }
        }
        this.c++;
        return whbVar;
    }

    public void c(p7d p7dVar) {
    }
}
