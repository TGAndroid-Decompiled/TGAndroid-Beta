package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
public final class lcd extends ocd {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final sb4 f = new sb4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, pcd pcdVar) {
        ccd i = i(view);
        if (i != null) {
            i.b(pcdVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), pcdVar);
            }
        }
    }

    public static void f(View view, pcd pcdVar, edd eddVar, boolean z) {
        ccd i = i(view);
        if (i != null) {
            i.a = eddVar;
            if (!z) {
                i.c(pcdVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), pcdVar, eddVar, z);
            }
        }
    }

    public static void g(View view, edd eddVar, List list) {
        ccd i = i(view);
        if (i != null) {
            i.d(eddVar, list);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), eddVar, list);
            }
        }
    }

    public static void h(View view, pcd pcdVar, jgc jgcVar) {
        ccd i = i(view);
        if (i != null) {
            i.e(pcdVar, jgcVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), pcdVar, jgcVar);
            }
        }
    }

    public static ccd i(View view) {
        Object tag = view.getTag(2131296700);
        if (tag instanceof kcd) {
            return ((kcd) tag).a;
        }
        return null;
    }
}
