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
public class oag {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public qbg a;
    public final FrameLayout b;
    public int c;
    public final ed9 d = new ed9(0, false);

    public oag(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = fqf.a;
        if (Build.VERSION.SDK_INT >= 30) {
            zag.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = xag.e;
        View.OnApplyWindowInsetsListener wagVar = new wag(frameLayout, this);
        frameLayout.setTag(2131296700, wagVar);
        if (frameLayout.getTag(2131296688) == null && frameLayout.getTag(2131296689) == null) {
            frameLayout.setOnApplyWindowInsetsListener(wagVar);
        }
    }

    public static qbg a(qbg qbgVar, View view, View view2) {
        if (view != null && view2 != null && qbgVar != null) {
            RectF rectF = e;
            if (xrf.c(view, view2, rectF)) {
                Rect rect = f;
                rectF.round(rect);
                int i = rect.left;
                int i2 = rect.top;
                int width = view2.getWidth() - rect.right;
                int height = view2.getHeight() - rect.bottom;
                if (i == 0 && i2 == 0 && width == 0 && height == 0) {
                    return qbgVar;
                }
                return qbgVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
            }
            return null;
        }
        return null;
    }

    public void b(bbg bbgVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((nag) it.next()).W();
                }
            }
        }
    }

    public final void d(qbg qbgVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((bbg) it.next()).a.c();
        }
        if (o3h.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                nag nagVar = (nag) it2.next();
                qbg a = a(qbgVar, nagVar.Y(), this.b);
                if (a != null) {
                    nagVar.q(a);
                }
            }
        }
    }

    public xc9 e(bbg bbgVar, xc9 xc9Var) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((nag) it.next()).y();
            }
        }
        this.c++;
        return xc9Var;
    }

    public void c(bbg bbgVar) {
    }
}
