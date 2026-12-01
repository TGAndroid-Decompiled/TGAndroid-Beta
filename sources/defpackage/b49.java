package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class b49 implements ed {
    public final j49 a;

    public b49(j49 j49Var) {
        this.a = j49Var;
    }

    @Override
    public final void r(hd hdVar, int i) {
        j49 j49Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            j49Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
