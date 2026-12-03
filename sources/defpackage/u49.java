package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class u49 implements md {
    public final b59 a;

    public u49(b59 b59Var) {
        this.a = b59Var;
    }

    @Override
    public final void n(pd pdVar, int i) {
        b59 b59Var = this.a;
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.parse("package:" + a.b.getPackageName()));
            b59Var.getParentActivity().startActivity(intent);
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
