package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
public final class oi implements te {
    public final byte a;
    public final Context b;

    public oi(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                j4h.u(context, n21.g);
                return;
            case 1:
                try {
                    context.startActivity(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + context.getPackageName())));
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 2:
                try {
                    context.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                    return;
                } catch (Exception unused) {
                    return;
                }
            default:
                try {
                    context.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                    return;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
