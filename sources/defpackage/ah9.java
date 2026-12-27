package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class ah9 implements ve {
    public final hh9 a;

    public ah9(hh9 hh9Var) {
        this.a = hh9Var;
    }

    @Override
    public final void o(df dfVar, int i) {
        hh9 hh9Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            hh9Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
