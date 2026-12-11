package defpackage;

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;
public final class fv7 extends nv7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override
    public final void b(z41 z41Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) z41Var.c;
        if (i >= 34) {
            uu7.d(builder, uu7.b(vu7.a(uu7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            uu7.d(builder, uu7.b(uu7.a(), this.e, this.f));
        }
    }
}
