package defpackage;

import android.view.View;
public abstract class hwg {
    public static xa7 a(View view) {
        if (view instanceof od2) {
            return ((od2) view).getMessageObject();
        }
        if (view instanceof om1) {
            return ((om1) view).getMessageObject();
        }
        return null;
    }

    public static xa7 b(View view) {
        if (view instanceof od2) {
            return ((od2) view).getPrimaryMessageObject();
        }
        if (view instanceof om1) {
            return ((om1) view).getMessageObject();
        }
        return null;
    }

    public static boolean c(View view) {
        if (!(view instanceof od2) && !(view instanceof om1)) {
            return false;
        }
        return true;
    }

    public static boolean d(View view) {
        if (view instanceof od2) {
            if (((od2) view).getCurrentMessagesGroup() == null) {
                return true;
            }
            return false;
        }
        return view instanceof om1;
    }

    public static void e(View view, boolean z) {
        if (view instanceof od2) {
            ((od2) view).setShowTopic(z);
        } else if (view instanceof om1) {
            ((om1) view).setShowTopic(z);
        }
    }
}
