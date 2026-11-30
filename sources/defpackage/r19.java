package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class r19 implements ed {
    public final z19 a;

    public r19(z19 z19Var) {
        this.a = z19Var;
    }

    @Override
    public final void w(hd hdVar, int i) {
        z19 z19Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            z19Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
