package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class v49 implements md {
    public final c59 a;

    public v49(c59 c59Var) {
        this.a = c59Var;
    }

    @Override
    public final void n(pd pdVar, int i) {
        c59 c59Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            c59Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
