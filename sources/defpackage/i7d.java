package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
public final class i7d extends l7d {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final da4 f = new da4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, m7d m7dVar) {
        z6d i = i(view);
        if (i != null) {
            i.b(m7dVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), m7dVar);
            }
        }
    }

    public static void f(View view, m7d m7dVar, b8d b8dVar, boolean z) {
        z6d i = i(view);
        if (i != null) {
            i.a = b8dVar;
            if (!z) {
                i.c(m7dVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), m7dVar, b8dVar, z);
            }
        }
    }

    public static void g(View view, b8d b8dVar, List list) {
        z6d i = i(view);
        if (i != null) {
            i.d(b8dVar, list);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), b8dVar, list);
            }
        }
    }

    public static void h(View view, m7d m7dVar, thb thbVar) {
        z6d i = i(view);
        if (i != null) {
            i.e(m7dVar, thbVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), m7dVar, thbVar);
            }
        }
    }

    public static z6d i(View view) {
        Object tag = view.getTag(2131296700);
        if (tag instanceof h7d) {
            return ((h7d) tag).a;
        }
        return null;
    }
}
