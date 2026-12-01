package defpackage;

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;
public final class cs7 extends ks7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override
    public final void b(c41 c41Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) c41Var.c;
        if (i >= 34) {
            rr7.d(builder, rr7.b(sr7.a(rr7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            rr7.d(builder, rr7.b(rr7.a(), this.e, this.f));
        }
    }
}
