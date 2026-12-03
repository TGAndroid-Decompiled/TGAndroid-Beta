package defpackage;

import android.app.Notification;
import android.os.Build;
import android.support.v4.media.session.MediaSessionCompat$Token;
public final class ss7 extends at7 {
    public int[] e;
    public MediaSessionCompat$Token f;

    @Override
    public final void b(p41 p41Var) {
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) p41Var.c;
        if (i >= 34) {
            hs7.d(builder, hs7.b(is7.a(hs7.a(), null, 0, null, Boolean.FALSE), this.e, this.f));
        } else {
            hs7.d(builder, hs7.b(hs7.a(), this.e, this.f));
        }
    }
}
