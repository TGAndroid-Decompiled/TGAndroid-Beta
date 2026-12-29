package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class u99 implements re {
    public final ba9 a;

    public u99(ba9 ba9Var) {
        this.a = ba9Var;
    }

    @Override
    public final void u(ze zeVar, int i) {
        ba9 ba9Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            ba9Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
