package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class q8 implements vd {
    public final byte a;
    public final w8 b;

    public q8(w8 w8Var, byte b) {
        this.a = b;
        this.b = w8Var;
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        w8 w8Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    w8Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            default:
                nn6 nn6Var = new nn6();
                nn6Var.G = (byte) 2;
                w8Var.presentFragment(nn6Var, true);
                return;
        }
    }
}
