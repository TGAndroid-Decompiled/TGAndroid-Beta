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
public class ezf {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public g0g a;
    public final FrameLayout b;
    public int c;
    public final wg9 d = new wg9(0, false);

    public ezf(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = fef.a;
        if (Build.VERSION.SDK_INT >= 30) {
            pzf.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = nzf.e;
        View.OnApplyWindowInsetsListener mzfVar = new mzf(frameLayout, this);
        frameLayout.setTag(2131296700, mzfVar);
        if (frameLayout.getTag(2131296688) == null && frameLayout.getTag(2131296689) == null) {
            frameLayout.setOnApplyWindowInsetsListener(mzfVar);
        }
    }

    public static g0g a(g0g g0gVar, View view, View view2) {
        if (view != null && view2 != null && g0gVar != null) {
            RectF rectF = e;
            if (wff.c(view, view2, rectF)) {
                Rect rect = f;
                rectF.round(rect);
                int i = rect.left;
                int i2 = rect.top;
                int width = view2.getWidth() - rect.right;
                int height = view2.getHeight() - rect.bottom;
                if (i == 0 && i2 == 0 && width == 0 && height == 0) {
                    return g0gVar;
                }
                return g0gVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
            }
            return null;
        }
        return null;
    }

    public void b(rzf rzfVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((dzf) it.next()).W();
                }
            }
        }
    }

    public final void d(g0g g0gVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((rzf) it.next()).a.c();
        }
        if (esg.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                dzf dzfVar = (dzf) it2.next();
                g0g a = a(g0gVar, dzfVar.Y(), this.b);
                if (a != null) {
                    dzfVar.r(a);
                }
            }
        }
    }

    public ck9 e(rzf rzfVar, ck9 ck9Var) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((dzf) it.next()).z();
            }
        }
        this.c++;
        return ck9Var;
    }

    public void c(rzf rzfVar) {
    }
}
