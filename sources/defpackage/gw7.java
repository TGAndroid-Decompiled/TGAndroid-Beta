package defpackage;

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;
public final class gw7 extends ow7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override
    public final void b(z41 z41Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) z41Var.c;
        if (i >= 34) {
            vv7.d(builder, vv7.b(wv7.a(vv7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            vv7.d(builder, vv7.b(vv7.a(), this.e, this.f));
        }
    }
}
