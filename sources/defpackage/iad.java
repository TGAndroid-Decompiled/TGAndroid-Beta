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
public class iad {
    public static final RectF e = new RectF();
    public static final Rect f = new Rect();
    public kbd a;
    public final FrameLayout b;
    public int c;
    public final lg9 d = new lg9(0, false);

    public iad(FrameLayout frameLayout) {
        this.b = frameLayout;
        WeakHashMap weakHashMap = qpc.a;
        if (Build.VERSION.SDK_INT >= 30) {
            tad.g(frameLayout, this);
            return;
        }
        PathInterpolator pathInterpolator = rad.e;
        View.OnApplyWindowInsetsListener qadVar = new qad(frameLayout, this);
        frameLayout.setTag(2131296700, qadVar);
        if (frameLayout.getTag(2131296688) == null && frameLayout.getTag(2131296689) == null) {
            frameLayout.setOnApplyWindowInsetsListener(qadVar);
        }
    }

    public static kbd a(kbd kbdVar, View view, View view2) {
        if (view != null && view2 != null && kbdVar != null) {
            RectF rectF = e;
            if (frc.c(view, view2, rectF)) {
                Rect rect = f;
                rectF.round(rect);
                int i = rect.left;
                int i2 = rect.top;
                int width = view2.getWidth() - rect.right;
                int height = view2.getHeight() - rect.bottom;
                if (i == 0 && i2 == 0 && width == 0 && height == 0) {
                    return kbdVar;
                }
                return kbdVar.a.m(Math.max(0, i), Math.max(0, i2), Math.max(0, width), Math.max(0, height));
            }
            return null;
        }
        return null;
    }

    public void b(vad vadVar) {
        int i = this.c;
        if (i != 0) {
            int i2 = i - 1;
            this.c = i2;
            if (i2 == 0) {
                Iterator it = this.d.iterator();
                while (it.hasNext()) {
                    ((had) it.next()).Q();
                }
            }
        }
    }

    public final void d(kbd kbdVar, List list) {
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            i |= ((vad) it.next()).a.c();
        }
        if (h2e.a(i, 8)) {
            Iterator it2 = this.d.iterator();
            while (it2.hasNext()) {
                had hadVar = (had) it2.next();
                kbd a = a(kbdVar, hadVar.S(), this.b);
                if (a != null) {
                    hadVar.p(a);
                }
            }
        }
    }

    public sxa e(vad vadVar, sxa sxaVar) {
        if (this.c == 0) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                ((had) it.next()).x();
            }
        }
        this.c++;
        return sxaVar;
    }

    public void c(vad vadVar) {
    }
}
