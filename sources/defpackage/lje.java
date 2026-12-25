package defpackage;

import android.view.View;
public abstract class lje {
    public static qh7 a(View view) {
        if (view instanceof dg2) {
            return ((dg2) view).getMessageObject();
        }
        if (view instanceof do1) {
            return ((do1) view).getMessageObject();
        }
        return null;
    }

    public static qh7 b(View view) {
        if (view instanceof dg2) {
            return ((dg2) view).getPrimaryMessageObject();
        }
        if (view instanceof do1) {
            return ((do1) view).getMessageObject();
        }
        return null;
    }

    public static boolean c(View view) {
        if (!(view instanceof dg2) && !(view instanceof do1)) {
            return false;
        }
        return true;
    }

    public static boolean d(View view) {
        if (view instanceof dg2) {
            if (((dg2) view).getCurrentMessagesGroup() == null) {
                return true;
            }
            return false;
        }
        return view instanceof do1;
    }

    public static void e(View view, boolean z) {
        if (view instanceof dg2) {
            ((dg2) view).setShowTopic(z);
        } else if (view instanceof do1) {
            ((do1) view).setShowTopic(z);
        }
    }
}
