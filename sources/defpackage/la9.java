package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class la9 implements vd {
    public final sa9 a;

    public la9(sa9 sa9Var) {
        this.a = sa9Var;
    }

    @Override
    public final void u(de deVar, int i) {
        sa9 sa9Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            sa9Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
