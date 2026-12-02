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
public class c8d {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public e9d a;
    public final FrameLayout b;
    public int c;
    public final be9 d = new be9(0, false);

    public c8d(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = knc.a;
        if (Build.VERSION.SDK_INT >= 30) {
            n8d.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = l8d.e;
        View.OnApplyWindowInsetsListener k8dVar = new k8d(frameLayout, this);
        frameLayout.setTag(2131296700, k8dVar);
        if (frameLayout.getTag(2131296688) == null && frameLayout.getTag(2131296689) == null) {
            frameLayout.setOnApplyWindowInsetsListener(k8dVar);
        }
    }

    public static e9d a(e9d e9dVar, View view, View view2) {
        if (view != null && view2 != null && e9dVar != null) {
            RectF rectF = e;
            if (zoc.c(view, view2, rectF)) {
                Rect rect = f;
                rectF.round(rect);
                int i = rect.left;
                int i2 = rect.top;
                int width = view2.getWidth() - rect.right;
                int height = view2.getHeight() - rect.bottom;
                if (i == 0 && i2 == 0 && width == 0 && height == 0) {
                    return e9dVar;
                }
                return e9dVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
            }
            return null;
        }
        return null;
    }

    public void b(p8d p8dVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((b8d) it.next()).Q();
                }
            }
        }
    }

    public final void d(e9d e9dVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((p8d) it.next()).a.c();
        }
        if (b0e.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                b8d b8dVar = (b8d) it2.next();
                e9d a = a(e9dVar, b8dVar.S(), this.b);
                if (a != null) {
                    b8dVar.p(a);
                }
            }
        }
    }

    public jpb e(p8d p8dVar, jpb jpbVar) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((b8d) it.next()).w();
            }
        }
        this.c++;
        return jpbVar;
    }

    public void c(p8d p8dVar) {
    }
}
