package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class r8 implements te {
    public final byte a;
    public final x8 b;

    public r8(x8 x8Var, byte b) {
        this.a = b;
        this.b = x8Var;
    }

    @Override
    public final void q(bf bfVar, int i) {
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
                    qe4.g(e, true);
                    return;
                }
            default:
                tl6 tl6Var = new tl6();
                tl6Var.J = (byte) 2;
                x8Var.presentFragment(tl6Var, true);
                return;
        }
    }
}
