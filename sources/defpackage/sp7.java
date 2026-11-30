package defpackage;

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;
public final class sp7 extends aq7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override
    public final void b(r31 r31Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) r31Var.c;
        if (i >= 34) {
            hp7.d(builder, hp7.b(ip7.a(hp7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            hp7.d(builder, hp7.b(hp7.a(), this.e, this.f));
        }
    }
}
