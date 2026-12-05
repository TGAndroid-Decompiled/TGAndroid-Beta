package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class e69 implements nd {
    public final l69 a;

    public e69(l69 l69Var) {
        this.a = l69Var;
    }

    @Override
    public final void n(qd qdVar, int i) {
        l69 l69Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            l69Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
