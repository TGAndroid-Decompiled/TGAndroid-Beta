package defpackage;

import android.view.View;
public abstract class mmh {
    public static z77 a(View view) {
        if (view instanceof hc2) {
            return ((hc2) view).getMessageObject();
        }
        if (view instanceof wl1) {
            return ((wl1) view).getMessageObject();
        }
        return null;
    }

    public static z77 b(View view) {
        if (view instanceof hc2) {
            return ((hc2) view).getPrimaryMessageObject();
        }
        if (view instanceof wl1) {
            return ((wl1) view).getMessageObject();
        }
        return null;
    }

    public static boolean c(View view) {
        if (!(view instanceof hc2) && !(view instanceof wl1)) {
            return false;
        }
        return true;
    }

    public static boolean d(View view) {
        if (view instanceof hc2) {
            if (((hc2) view).getCurrentMessagesGroup() == null) {
                return true;
            }
            return false;
        }
        return view instanceof wl1;
    }

    public static void e(View view, boolean z) {
        if (view instanceof hc2) {
            ((hc2) view).setShowTopic(z);
        } else if (view instanceof wl1) {
            ((wl1) view).setShowTopic(z);
        }
    }
}
