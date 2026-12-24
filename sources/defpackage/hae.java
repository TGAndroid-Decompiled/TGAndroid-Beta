package defpackage;

import android.view.View;
public abstract class hae {
    public static fc7 a(View view) {
        if (view instanceof yd2) {
            return ((yd2) view).getMessageObject();
        }
        if (view instanceof im1) {
            return ((im1) view).getMessageObject();
        }
        return null;
    }

    public static fc7 b(View view) {
        if (view instanceof yd2) {
            return ((yd2) view).getPrimaryMessageObject();
        }
        if (view instanceof im1) {
            return ((im1) view).getMessageObject();
        }
        return null;
    }

    public static boolean c(View view) {
        if (!(view instanceof yd2) && !(view instanceof im1)) {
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
        return view instanceof im1;
    }

    public static void e(View view, boolean z) {
        if (view instanceof yd2) {
            ((yd2) view).setShowTopic(z);
        } else if (view instanceof im1) {
            ((im1) view).setShowTopic(z);
        }
    }
}
