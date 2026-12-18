package defpackage;

import android.view.View;
public abstract class bie {
    public static ug7 a(View view) {
        if (view instanceof bf2) {
            return ((bf2) view).getMessageObject();
        }
        if (view instanceof hn1) {
            return ((hn1) view).getMessageObject();
        }
        return null;
    }

    public static ug7 b(View view) {
        if (view instanceof bf2) {
            return ((bf2) view).getPrimaryMessageObject();
        }
        if (view instanceof hn1) {
            return ((hn1) view).getMessageObject();
        }
        return null;
    }

    public static boolean c(View view) {
        if (!(view instanceof bf2) && !(view instanceof hn1)) {
            return false;
        }
        return true;
    }

    public static boolean d(View view) {
        if (view instanceof bf2) {
            if (((bf2) view).getCurrentMessagesGroup() == null) {
                return true;
            }
            return false;
        }
        return view instanceof hn1;
    }

    public static void e(View view, boolean z) {
        if (view instanceof bf2) {
            ((bf2) view).setShowTopic(z);
        } else if (view instanceof hn1) {
            ((hn1) view).setShowTopic(z);
        }
    }
}
