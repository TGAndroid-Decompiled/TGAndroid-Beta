package defpackage;

import android.app.Activity;
import android.content.Intent;
public final class voc implements fd {
    public final byte a;
    public final Activity b;
    public final Intent c;

    public voc(Activity activity, Intent intent, byte b) {
        this.a = b;
        this.b = activity;
        this.c = intent;
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        Intent intent = this.c;
        Activity activity = this.b;
        switch (b) {
            case 0:
                activity.startActivity(intent);
                return;
            default:
                activity.startActivity(intent);
                return;
        }
    }
}
