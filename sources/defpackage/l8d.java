package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
public final class l8d extends o8d {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final ya4 f = new ya4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, p8d p8dVar) {
        c8d i = i(view);
        if (i != null) {
            i.b(p8dVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), p8dVar);
            }
        }
    }

    public static void f(View view, p8d p8dVar, e9d e9dVar, boolean z) {
        c8d i = i(view);
        if (i != null) {
            i.a = e9dVar;
            if (!z) {
                i.c(p8dVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), p8dVar, e9dVar, z);
            }
        }
    }

    public static void g(View view, e9d e9dVar, List list) {
        c8d i = i(view);
        if (i != null) {
            i.d(e9dVar, list);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), e9dVar, list);
            }
        }
    }

    public static void h(View view, p8d p8dVar, jpb jpbVar) {
        c8d i = i(view);
        if (i != null) {
            i.e(p8dVar, jpbVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), p8dVar, jpbVar);
            }
        }
    }

    public static c8d i(View view) {
        Object tag = view.getTag(2131296700);
        if (tag instanceof k8d) {
            return ((k8d) tag).a;
        }
        return null;
    }
}
