package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class m49 implements te {
    public final t49 a;

    public m49(t49 t49Var) {
        this.a = t49Var;
    }

    @Override
    public final void q(bf bfVar, int i) {
        t49 t49Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            t49Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
