package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
public abstract class bu7 {
    public static Notification.BubbleMetadata a(cu7 cu7Var) {
        boolean z;
        if (cu7Var == null) {
            return null;
        }
        PendingIntent pendingIntent = cu7Var.a;
        IconCompat iconCompat = cu7Var.b;
        iconCompat.getClass();
        Notification.BubbleMetadata.Builder builder = new Notification.BubbleMetadata.Builder(pendingIntent, zxe.a(iconCompat, null));
        Notification.BubbleMetadata.Builder deleteIntent = builder.setDeleteIntent(null);
        boolean z2 = true;
        if ((cu7Var.d & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        Notification.BubbleMetadata.Builder autoExpandBubble = deleteIntent.setAutoExpandBubble(z);
        if ((cu7Var.d & 2) == 0) {
            z2 = false;
        }
        autoExpandBubble.setSuppressNotification(z2);
        int i = cu7Var.c;
        if (i != 0) {
            builder.setDesiredHeight(i);
        }
        return builder.build();
    }
}
