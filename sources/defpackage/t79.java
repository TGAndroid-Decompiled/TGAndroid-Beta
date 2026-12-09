package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class t79 implements vd {
    public final a89 a;

    public t79(a89 a89Var) {
        this.a = a89Var;
    }

    @Override
    public final void m(de deVar, int i) {
        a89 a89Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            a89Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
