package defpackage;

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;
public final class mw7 extends uw7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override
    public final void b(h51 h51Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) h51Var.c;
        if (i >= 34) {
            bw7.d(builder, bw7.b(cw7.a(bw7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            bw7.d(builder, bw7.b(bw7.a(), this.e, this.f));
        }
    }
}
