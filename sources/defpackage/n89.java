package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class n89 implements vd {
    public final v89 a;

    public n89(v89 v89Var) {
        this.a = v89Var;
    }

    @Override
    public final void o(de deVar, int i) {
        v89 v89Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            v89Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
