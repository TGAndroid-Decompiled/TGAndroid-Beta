package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class r8 implements wd {
    public final byte a;
    public final x8 b;

    public r8(x8 x8Var, byte b) {
        this.a = b;
        this.b = x8Var;
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        x8 x8Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    x8Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            default:
                ut6 ut6Var = new ut6();
                ut6Var.J = (byte) 2;
                x8Var.presentFragment(ut6Var, true);
                return;
        }
    }
}
