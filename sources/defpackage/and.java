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
public class and {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public cod a;
    public final FrameLayout b;
    public int c;
    public final oo9 d = new oo9(0, false);

    public and(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = c2d.a;
        if (Build.VERSION.SDK_INT >= 30) {
            lnd.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = jnd.e;
        View.OnApplyWindowInsetsListener indVar = new ind(frameLayout, this);
        frameLayout.setTag(2131296700, indVar);
        if (frameLayout.getTag(2131296688) == null && frameLayout.getTag(2131296689) == null) {
            frameLayout.setOnApplyWindowInsetsListener(indVar);
        }
    }

    public static cod a(cod codVar, View view, View view2) {
        if (view != null && view2 != null && codVar != null) {
            RectF rectF = e;
            if (s3d.c(view, view2, rectF)) {
                Rect rect = f;
                rectF.round(rect);
                int i = rect.left;
                int i2 = rect.top;
                int width = view2.getWidth() - rect.right;
                int height = view2.getHeight() - rect.bottom;
                if (i == 0 && i2 == 0 && width == 0 && height == 0) {
                    return codVar;
                }
                return codVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
            }
            return null;
        }
        return null;
    }

    public void b(nnd nndVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((zmd) it.next()).V();
                }
            }
        }
    }

    public final void d(cod codVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((nnd) it.next()).a.c();
        }
        if (dfe.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                zmd zmdVar = (zmd) it2.next();
                cod a = a(codVar, zmdVar.X(), this.b);
                if (a != null) {
                    zmdVar.q(a);
                }
            }
        }
    }

    public hsa e(nnd nndVar, hsa hsaVar) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((zmd) it.next()).y();
            }
        }
        this.c++;
        return hsaVar;
    }

    public void c(nnd nndVar) {
    }
}
