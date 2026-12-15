package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class q89 implements vd {
    public final y89 a;

    public q89(y89 y89Var) {
        this.a = y89Var;
    }

    @Override
    public final void o(de deVar, int i) {
        y89 y89Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            y89Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
