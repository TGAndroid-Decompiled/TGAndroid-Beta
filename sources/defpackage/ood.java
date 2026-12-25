package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
public final class ood extends sod {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final kg4 f = new kg4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, tod todVar) {
        fod i = i(view);
        if (i != null) {
            i.b(todVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), todVar);
            }
        }
    }

    public static void f(View view, tod todVar, ipd ipdVar, boolean z) {
        fod i = i(view);
        if (i != null) {
            i.a = ipdVar;
            if (!z) {
                i.c(todVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), todVar, ipdVar, z);
            }
        }
    }

    public static void g(View view, ipd ipdVar, List list) {
        fod i = i(view);
        if (i != null) {
            i.d(ipdVar, list);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), ipdVar, list);
            }
        }
    }

    public static void h(View view, tod todVar, f5b f5bVar) {
        fod i = i(view);
        if (i != null) {
            i.e(todVar, f5bVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), todVar, f5bVar);
            }
        }
    }

    public static fod i(View view) {
        Object tag = view.getTag(2131296700);
        if (tag instanceof nod) {
            return ((nod) tag).a;
        }
        return null;
    }
}
