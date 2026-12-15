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
public class ccd {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public edd a;
    public final FrameLayout b;
    public int c;
    public final nh9 d = new nh9(0, false);

    public ccd(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = jrc.a;
        if (Build.VERSION.SDK_INT >= 30) {
            ncd.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = lcd.e;
        View.OnApplyWindowInsetsListener kcdVar = new kcd(frameLayout, this);
        frameLayout.setTag(2131296700, kcdVar);
        if (frameLayout.getTag(2131296688) == null && frameLayout.getTag(2131296689) == null) {
            frameLayout.setOnApplyWindowInsetsListener(kcdVar);
        }
    }

    public static edd a(edd eddVar, View view, View view2) {
        if (view != null && view2 != null && eddVar != null) {
            RectF rectF = e;
            if (ysc.c(view, view2, rectF)) {
                Rect rect = f;
                rectF.round(rect);
                int i = rect.left;
                int i2 = rect.top;
                int width = view2.getWidth() - rect.right;
                int height = view2.getHeight() - rect.bottom;
                if (i == 0 && i2 == 0 && width == 0 && height == 0) {
                    return eddVar;
                }
                return eddVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
            }
            return null;
        }
        return null;
    }

    public void b(pcd pcdVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((bcd) it.next()).Q();
                }
            }
        }
    }

    public final void d(edd eddVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((pcd) it.next()).a.c();
        }
        if (z3e.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                bcd bcdVar = (bcd) it2.next();
                edd a = a(eddVar, bcdVar.S(), this.b);
                if (a != null) {
                    bcdVar.p(a);
                }
            }
        }
    }

    public jgc e(pcd pcdVar, jgc jgcVar) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((bcd) it.next()).x();
            }
        }
        this.c++;
        return jgcVar;
    }

    public void c(pcd pcdVar) {
    }
}
