package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
public final class igd extends lgd {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final sb4 f = new sb4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, mgd mgdVar) {
        yfd i = i(view);
        if (i != null) {
            i.b(mgdVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), mgdVar);
            }
        }
    }

    public static void f(View view, mgd mgdVar, bhd bhdVar, boolean z) {
        yfd i = i(view);
        if (i != null) {
            i.a = bhdVar;
            if (!z) {
                i.c(mgdVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), mgdVar, bhdVar, z);
            }
        }
    }

    public static void g(View view, bhd bhdVar, List list) {
        yfd i = i(view);
        if (i != null) {
            i.d(bhdVar, list);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), bhdVar, list);
            }
        }
    }

    public static void h(View view, mgd mgdVar, awb awbVar) {
        yfd i = i(view);
        if (i != null) {
            i.e(mgdVar, awbVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), mgdVar, awbVar);
            }
        }
    }

    public static yfd i(View view) {
        Object tag = view.getTag(2131296700);
        if (tag instanceof hgd) {
            return ((hgd) tag).a;
        }
        return null;
    }
}
