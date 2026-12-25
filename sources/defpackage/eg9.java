package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class eg9 implements we {
    public final ng9 a;

    public eg9(ng9 ng9Var) {
        this.a = ng9Var;
    }

    @Override
    public final void y(ef efVar, int i) {
        ng9 ng9Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            ng9Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
