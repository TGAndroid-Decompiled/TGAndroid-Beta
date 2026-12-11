package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class j79 implements ud {
    public final r79 a;

    public j79(r79 r79Var) {
        this.a = r79Var;
    }

    @Override
    public final void p(ce ceVar, int i) {
        r79 r79Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            r79Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
