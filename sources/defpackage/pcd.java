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
public class pcd {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public rdd a;
    public final FrameLayout b;
    public int c;
    public final th9 d = new th9(0, false);

    public pcd(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = vrc.a;
        if (Build.VERSION.SDK_INT >= 30) {
            add.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = ycd.e;
        View.OnApplyWindowInsetsListener xcdVar = new xcd(frameLayout, this);
        frameLayout.setTag(2131296700, xcdVar);
        if (frameLayout.getTag(2131296688) == null && frameLayout.getTag(2131296689) == null) {
            frameLayout.setOnApplyWindowInsetsListener(xcdVar);
        }
    }

    public static rdd a(rdd rddVar, View view, View view2) {
        if (view != null && view2 != null && rddVar != null) {
            RectF rectF = e;
            if (ktc.c(view, view2, rectF)) {
                Rect rect = f;
                rectF.round(rect);
                int i = rect.left;
                int i2 = rect.top;
                int width = view2.getWidth() - rect.right;
                int height = view2.getHeight() - rect.bottom;
                if (i == 0 && i2 == 0 && width == 0 && height == 0) {
                    return rddVar;
                }
                return rddVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
            }
            return null;
        }
        return null;
    }

    public void b(cdd cddVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((ocd) it.next()).Q();
                }
            }
        }
    }

    public final void d(rdd rddVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((cdd) it.next()).a.c();
        }
        if (n4e.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                ocd ocdVar = (ocd) it2.next();
                rdd a = a(rddVar, ocdVar.S(), this.b);
                if (a != null) {
                    ocdVar.p(a);
                }
            }
        }
    }

    public hza e(cdd cddVar, hza hzaVar) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((ocd) it.next()).x();
            }
        }
        this.c++;
        return hzaVar;
    }

    public void c(cdd cddVar) {
    }
}
