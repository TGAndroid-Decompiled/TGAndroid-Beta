package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class kf9 implements wd {
    public final tf9 a;

    public kf9(tf9 tf9Var) {
        this.a = tf9Var;
    }

    @Override
    public final void p(ee eeVar, int i) {
        tf9 tf9Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            tf9Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
