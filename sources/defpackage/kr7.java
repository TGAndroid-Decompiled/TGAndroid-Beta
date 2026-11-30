package defpackage;

import android.app.Notification;
public abstract class kr7 {
    public static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z) {
        return builder.setAllowGeneratedReplies(z);
    }
}
