package defpackage;

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;
public final class rs7 extends zs7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override
    public final void b(o41 o41Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) o41Var.c;
        if (i >= 34) {
            gs7.d(builder, gs7.b(hs7.a(gs7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            gs7.d(builder, gs7.b(gs7.a(), this.e, this.f));
        }
    }
}
