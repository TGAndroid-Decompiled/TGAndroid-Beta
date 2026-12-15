package defpackage;

import android.view.View;
public abstract class r6e {
    public static xa7 a(View view) {
        if (view instanceof yd2) {
            return ((yd2) view).getMessageObject();
        }
        if (view instanceof lm1) {
            return ((lm1) view).getMessageObject();
        }
        return null;
    }

    public static xa7 b(View view) {
        if (view instanceof yd2) {
            return ((yd2) view).getPrimaryMessageObject();
        }
        if (view instanceof lm1) {
            return ((lm1) view).getMessageObject();
        }
        return null;
    }

    public static boolean c(View view) {
        if (!(view instanceof yd2) && !(view instanceof lm1)) {
            return false;
        }
        return true;
    }

    public static boolean d(View view) {
        if (view instanceof yd2) {
            if (((yd2) view).getCurrentMessagesGroup() == null) {
                return true;
            }
            return false;
        }
        return view instanceof lm1;
    }

    public static void e(View view, boolean z) {
        if (view instanceof yd2) {
            ((yd2) view).setShowTopic(z);
        } else if (view instanceof lm1) {
            ((lm1) view).setShowTopic(z);
        }
    }
}
