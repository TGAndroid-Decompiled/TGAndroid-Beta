package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class k89 implements vd {
    public final s89 a;

    public k89(s89 s89Var) {
        this.a = s89Var;
    }

    @Override
    public final void o(de deVar, int i) {
        s89 s89Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            s89Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
