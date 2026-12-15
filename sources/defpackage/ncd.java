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
public class ncd {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public pdd a;
    public final FrameLayout b;
    public int c;
    public final rh9 d = new rh9(0, false);

    public ncd(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = trc.a;
        if (Build.VERSION.SDK_INT >= 30) {
            ycd.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = wcd.e;
        View.OnApplyWindowInsetsListener vcdVar = new vcd(frameLayout, this);
        frameLayout.setTag(2131296700, vcdVar);
        if (frameLayout.getTag(2131296688) == null && frameLayout.getTag(2131296689) == null) {
            frameLayout.setOnApplyWindowInsetsListener(vcdVar);
        }
    }

    public static pdd a(pdd pddVar, View view, View view2) {
        if (view != null && view2 != null && pddVar != null) {
            RectF rectF = e;
            if (itc.c(view, view2, rectF)) {
                Rect rect = f;
                rectF.round(rect);
                int i = rect.left;
                int i2 = rect.top;
                int width = view2.getWidth() - rect.right;
                int height = view2.getHeight() - rect.bottom;
                if (i == 0 && i2 == 0 && width == 0 && height == 0) {
                    return pddVar;
                }
                return pddVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
            }
            return null;
        }
        return null;
    }

    public void b(add addVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((mcd) it.next()).Q();
                }
            }
        }
    }

    public final void d(pdd pddVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((add) it.next()).a.c();
        }
        if (l4e.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                mcd mcdVar = (mcd) it2.next();
                pdd a = a(pddVar, mcdVar.S(), this.b);
                if (a != null) {
                    mcdVar.p(a);
                }
            }
        }
    }

    public fza e(add addVar, fza fzaVar) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((mcd) it.next()).x();
            }
        }
        this.c++;
        return fzaVar;
    }

    public void c(add addVar) {
    }
}
