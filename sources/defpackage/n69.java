package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class n69 implements td {
    public final u69 a;

    public n69(u69 u69Var) {
        this.a = u69Var;
    }

    @Override
    public final void r(wd wdVar, int i) {
        u69 u69Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            u69Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
