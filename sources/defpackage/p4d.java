package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.Iterator;
import java.util.List;
public final class p4d extends s4d {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final g94 f = new g94(g94.c);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view) {
        g4d i = i(view);
        if (i != null) {
            i.b();
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2));
            }
        }
    }

    public static void f(View view, i5d i5dVar, boolean z) {
        g4d i = i(view);
        if (i != null) {
            i.a = i5dVar;
            if (!z) {
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), i5dVar, z);
            }
        }
    }

    public static void g(View view, i5d i5dVar, List list) {
        g4d i = i(view);
        if (i != null) {
            i.c(i5dVar, list);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), i5dVar, list);
            }
        }
    }

    public static void h(View view, z9b z9bVar) {
        g4d i = i(view);
        if (i != null) {
            if (i.c == 0) {
                Iterator it = i.d.iterator();
                while (it.hasNext()) {
                    ((f4d) it.next()).w();
                }
            }
            i.c++;
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), z9bVar);
            }
        }
    }

    public static g4d i(View view) {
        Object tag = view.getTag(2131296700);
        if (tag instanceof o4d) {
            return ((o4d) tag).a;
        }
        return null;
    }
}
