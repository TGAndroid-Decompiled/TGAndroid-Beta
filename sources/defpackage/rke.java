package defpackage;

import android.view.View;
public abstract class rke {
    public static fi7 a(View view) {
        if (view instanceof eg2) {
            return ((eg2) view).getMessageObject();
        }
        if (view instanceof fo1) {
            return ((fo1) view).getMessageObject();
        }
        return null;
    }

    public static fi7 b(View view) {
        if (view instanceof eg2) {
            return ((eg2) view).getPrimaryMessageObject();
        }
        if (view instanceof fo1) {
            return ((fo1) view).getMessageObject();
        }
        return null;
    }

    public static boolean c(View view) {
        if (!(view instanceof eg2) && !(view instanceof fo1)) {
            return false;
        }
        return true;
    }

    public static boolean d(View view) {
        if (view instanceof eg2) {
            if (((eg2) view).getCurrentMessagesGroup() == null) {
                return true;
            }
            return false;
        }
        return view instanceof fo1;
    }

    public static void e(View view, boolean z) {
        if (view instanceof eg2) {
            ((eg2) view).setShowTopic(z);
        } else if (view instanceof fo1) {
            ((fo1) view).setShowTopic(z);
        }
    }
}
