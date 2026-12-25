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
public class fod {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public ipd a;
    public final FrameLayout b;
    public int c;
    public final hp9 d = new hp9(0, false);

    public fod(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = b3d.a;
        if (Build.VERSION.SDK_INT >= 30) {
            rod.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = ood.e;
        View.OnApplyWindowInsetsListener nodVar = new nod(frameLayout, this);
        frameLayout.setTag(2131296700, nodVar);
        if (frameLayout.getTag(2131296688) == null && frameLayout.getTag(2131296689) == null) {
            frameLayout.setOnApplyWindowInsetsListener(nodVar);
        }
    }

    public static ipd a(ipd ipdVar, View view, View view2) {
        if (view != null && view2 != null && ipdVar != null) {
            RectF rectF = e;
            if (r4d.c(view, view2, rectF)) {
                Rect rect = f;
                rectF.round(rect);
                int i = rect.left;
                int i2 = rect.top;
                int width = view2.getWidth() - rect.right;
                int height = view2.getHeight() - rect.bottom;
                if (i == 0 && i2 == 0 && width == 0 && height == 0) {
                    return ipdVar;
                }
                return ipdVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
            }
            return null;
        }
        return null;
    }

    public void b(tod todVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((eod) it.next()).V();
                }
            }
        }
    }

    public final void d(ipd ipdVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((tod) it.next()).a.c();
        }
        if (pge.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                eod eodVar = (eod) it2.next();
                ipd a = a(ipdVar, eodVar.X(), this.b);
                if (a != null) {
                    eodVar.q(a);
                }
            }
        }
    }

    public f5b e(tod todVar, f5b f5bVar) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((eod) it.next()).z();
            }
        }
        this.c++;
        return f5bVar;
    }

    public void c(tod todVar) {
    }
}
