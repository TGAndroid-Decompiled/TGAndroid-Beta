package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
public final class k8d extends n8d {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final ya4 f = new ya4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, o8d o8dVar) {
        b8d i = i(view);
        if (i != null) {
            i.b(o8dVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), o8dVar);
            }
        }
    }

    public static void f(View view, o8d o8dVar, d9d d9dVar, boolean z) {
        b8d i = i(view);
        if (i != null) {
            i.a = d9dVar;
            if (!z) {
                i.c(o8dVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), o8dVar, d9dVar, z);
            }
        }
    }

    public static void g(View view, d9d d9dVar, List list) {
        b8d i = i(view);
        if (i != null) {
            i.d(d9dVar, list);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), d9dVar, list);
            }
        }
    }

    public static void h(View view, o8d o8dVar, jpb jpbVar) {
        b8d i = i(view);
        if (i != null) {
            i.e(o8dVar, jpbVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), o8dVar, jpbVar);
            }
        }
    }

    public static b8d i(View view) {
        Object tag = view.getTag(2131296700);
        if (tag instanceof j8d) {
            return ((j8d) tag).a;
        }
        return null;
    }
}
