package defpackage;

import android.view.View;
public abstract class a4g {
    public static vh7 a(View view) {
        if (view instanceof wf2) {
            return ((wf2) view).getMessageObject();
        }
        if (view instanceof zn1) {
            return ((zn1) view).getMessageObject();
        }
        return null;
    }

    public static vh7 b(View view) {
        if (view instanceof wf2) {
            return ((wf2) view).getPrimaryMessageObject();
        }
        if (view instanceof zn1) {
            return ((zn1) view).getMessageObject();
        }
        return null;
    }

    public static boolean c(View view) {
        if (!(view instanceof wf2) && !(view instanceof zn1)) {
            return false;
        }
        return true;
    }

    public static boolean d(View view) {
        if (view instanceof wf2) {
            if (((wf2) view).getCurrentMessagesGroup() == null) {
                return true;
            }
            return false;
        }
        return view instanceof zn1;
    }

    public static void e(View view, boolean z) {
        if (view instanceof wf2) {
            ((wf2) view).setShowTopic(z);
        } else if (view instanceof zn1) {
            ((zn1) view).setShowTopic(z);
        }
    }
}
