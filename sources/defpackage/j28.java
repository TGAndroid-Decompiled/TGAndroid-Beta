package defpackage;

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;
public final class j28 extends r28 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override
    public final void b(q51 q51Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) q51Var.c;
        if (i >= 34) {
            y18.d(builder, y18.b(z18.a(y18.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            y18.d(builder, y18.b(y18.a(), this.e, this.f));
        }
    }
}
