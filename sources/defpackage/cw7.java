package defpackage;

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;
public final class cw7 extends kw7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override
    public final void b(z41 z41Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) z41Var.c;
        if (i >= 34) {
            rv7.d(builder, rv7.b(sv7.a(rv7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            rv7.d(builder, rv7.b(rv7.a(), this.e, this.f));
        }
    }
}
