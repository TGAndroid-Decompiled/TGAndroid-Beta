package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class fh9 implements we {
    public final mh9 a;

    public fh9(mh9 mh9Var) {
        this.a = mh9Var;
    }

    @Override
    public final void y(ef efVar, int i) {
        mh9 mh9Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            mh9Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
