package defpackage;

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;
public final class iw7 extends qw7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override
    public final void b(z41 z41Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) z41Var.c;
        if (i >= 34) {
            xv7.d(builder, xv7.b(yv7.a(xv7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            xv7.d(builder, xv7.b(xv7.a(), this.e, this.f));
        }
    }
}
