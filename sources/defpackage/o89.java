package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class o89 implements vd {
    public final w89 a;

    public o89(w89 w89Var) {
        this.a = w89Var;
    }

    @Override
    public final void o(de deVar, int i) {
        w89 w89Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            w89Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
