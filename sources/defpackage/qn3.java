package defpackage;

import android.app.Activity;
public final class qn3 implements cxc {
    public final byte a;
    public final Activity b;

    public qn3(Activity activity, byte b) {
        this.a = b;
        this.b = activity;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Activity activity = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                if (bool.booleanValue()) {
                    if (!zif.a()) {
                        zif.f();
                        return;
                    } else {
                        activity.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 1);
                        return;
                    }
                }
                return;
            default:
                if (bool.booleanValue()) {
                    if (!zif.a()) {
                        zif.f();
                        return;
                    } else {
                        activity.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 1);
                        return;
                    }
                }
                return;
        }
    }
}
