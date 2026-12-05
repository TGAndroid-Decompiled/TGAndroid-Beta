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
public class r9d {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public tad a;
    public final FrameLayout b;
    public int c;
    public final gf9 d = new gf9(0, false);

    public r9d(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = zoc.a;
        if (Build.VERSION.SDK_INT >= 30) {
            cad.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = aad.e;
        View.OnApplyWindowInsetsListener z9dVar = new z9d(frameLayout, this);
        frameLayout.setTag(2131296700, z9dVar);
        if (frameLayout.getTag(2131296688) == null && frameLayout.getTag(2131296689) == null) {
            frameLayout.setOnApplyWindowInsetsListener(z9dVar);
        }
    }

    public static tad a(tad tadVar, View view, View view2) {
        if (view != null && view2 != null && tadVar != null) {
            RectF rectF = e;
            if (pqc.c(view, view2, rectF)) {
                Rect rect = f;
                rectF.round(rect);
                int i = rect.left;
                int i2 = rect.top;
                int width = view2.getWidth() - rect.right;
                int height = view2.getHeight() - rect.bottom;
                if (i == 0 && i2 == 0 && width == 0 && height == 0) {
                    return tadVar;
                }
                return tadVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
            }
            return null;
        }
        return null;
    }

    public void b(ead eadVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((q9d) it.next()).Q();
                }
            }
        }
    }

    public final void d(tad tadVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((ead) it.next()).a.c();
        }
        if (q1e.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                q9d q9dVar = (q9d) it2.next();
                tad a = a(tadVar, q9dVar.S(), this.b);
                if (a != null) {
                    q9dVar.p(a);
                }
            }
        }
    }

    public wqb e(ead eadVar, wqb wqbVar) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((q9d) it.next()).w();
            }
        }
        this.c++;
        return wqbVar;
    }

    public void c(ead eadVar) {
    }
}
