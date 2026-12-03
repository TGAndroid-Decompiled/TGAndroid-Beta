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
public class b8d {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public d9d a;
    public final FrameLayout b;
    public int c;
    public final ae9 d = new ae9(0, false);

    public b8d(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = jnc.a;
        if (Build.VERSION.SDK_INT >= 30) {
            m8d.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = k8d.e;
        View.OnApplyWindowInsetsListener j8dVar = new j8d(frameLayout, this);
        frameLayout.setTag(2131296700, j8dVar);
        if (frameLayout.getTag(2131296688) == null && frameLayout.getTag(2131296689) == null) {
            frameLayout.setOnApplyWindowInsetsListener(j8dVar);
        }
    }

    public static d9d a(d9d d9dVar, View view, View view2) {
        if (view != null && view2 != null && d9dVar != null) {
            RectF rectF = e;
            if (yoc.c(view, view2, rectF)) {
                Rect rect = f;
                rectF.round(rect);
                int i = rect.left;
                int i2 = rect.top;
                int width = view2.getWidth() - rect.right;
                int height = view2.getHeight() - rect.bottom;
                if (i == 0 && i2 == 0 && width == 0 && height == 0) {
                    return d9dVar;
                }
                return d9dVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
            }
            return null;
        }
        return null;
    }

    public void b(o8d o8dVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((a8d) it.next()).Q();
                }
            }
        }
    }

    public final void d(d9d d9dVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((o8d) it.next()).a.c();
        }
        if (a0e.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                a8d a8dVar = (a8d) it2.next();
                d9d a = a(d9dVar, a8dVar.S(), this.b);
                if (a != null) {
                    a8dVar.p(a);
                }
            }
        }
    }

    public ipb e(o8d o8dVar, ipb ipbVar) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((a8d) it.next()).w();
            }
        }
        this.c++;
        return ipbVar;
    }

    public void c(o8d o8dVar) {
    }
}
