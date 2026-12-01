package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class e49 implements ed {
    public final l49 a;

    public e49(l49 l49Var) {
        this.a = l49Var;
    }

    @Override
    public final void r(hd hdVar, int i) {
        l49 l49Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            l49Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
