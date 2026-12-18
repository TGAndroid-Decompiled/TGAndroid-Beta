package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
public final class jnd extends mnd {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final if4 f = new if4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, nnd nndVar) {
        and i = i(view);
        if (i != null) {
            i.b(nndVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), nndVar);
            }
        }
    }

    public static void f(View view, nnd nndVar, cod codVar, boolean z) {
        and i = i(view);
        if (i != null) {
            i.a = codVar;
            if (!z) {
                i.c(nndVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), nndVar, codVar, z);
            }
        }
    }

    public static void g(View view, cod codVar, List list) {
        and i = i(view);
        if (i != null) {
            i.d(codVar, list);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), codVar, list);
            }
        }
    }

    public static void h(View view, nnd nndVar, hsa hsaVar) {
        and i = i(view);
        if (i != null) {
            i.e(nndVar, hsaVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), nndVar, hsaVar);
            }
        }
    }

    public static and i(View view) {
        Object tag = view.getTag(2131296700);
        if (tag instanceof ind) {
            return ((ind) tag).a;
        }
        return null;
    }
}
