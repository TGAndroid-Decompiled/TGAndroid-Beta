package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;
public final class rad extends uad {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);
    public static final eb4 f = new eb4((byte) 0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator(1.5f);
    public static final AccelerateInterpolator h = new AccelerateInterpolator(1.5f);

    public static void e(View view, vad vadVar) {
        iad i = i(view);
        if (i != null) {
            i.b(vadVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), vadVar);
            }
        }
    }

    public static void f(View view, vad vadVar, kbd kbdVar, boolean z) {
        iad i = i(view);
        if (i != null) {
            i.a = kbdVar;
            if (!z) {
                i.c(vadVar);
                z = true;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), vadVar, kbdVar, z);
            }
        }
    }

    public static void g(View view, kbd kbdVar, List list) {
        iad i = i(view);
        if (i != null) {
            i.d(kbdVar, list);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), kbdVar, list);
            }
        }
    }

    public static void h(View view, vad vadVar, sxa sxaVar) {
        iad i = i(view);
        if (i != null) {
            i.e(vadVar, sxaVar);
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), vadVar, sxaVar);
            }
        }
    }

    public static iad i(View view) {
        Object tag = view.getTag(2131296700);
        if (tag instanceof qad) {
            return ((qad) tag).a;
        }
        return null;
    }
}
