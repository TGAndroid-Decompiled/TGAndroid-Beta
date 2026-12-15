package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
public final class ucd extends xcd {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final ub4 f = new ub4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, ycd ycdVar) {
        lcd i = i(view);
        if (i != null) {
            i.b(ycdVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), ycdVar);
            }
        }
    }

    public static void f(View view, ycd ycdVar, ndd nddVar, boolean z) {
        lcd i = i(view);
        if (i != null) {
            i.a = nddVar;
            if (!z) {
                i.c(ycdVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), ycdVar, nddVar, z);
            }
        }
    }

    public static void g(View view, ndd nddVar, List list) {
        lcd i = i(view);
        if (i != null) {
            i.d(nddVar, list);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), nddVar, list);
            }
        }
    }

    public static void h(View view, ycd ycdVar, eza ezaVar) {
        lcd i = i(view);
        if (i != null) {
            i.e(ycdVar, ezaVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), ycdVar, ezaVar);
            }
        }
    }

    public static lcd i(View view) {
        Object tag = view.getTag(2131296700);
        if (tag instanceof tcd) {
            return ((tcd) tag).a;
        }
        return null;
    }
}
