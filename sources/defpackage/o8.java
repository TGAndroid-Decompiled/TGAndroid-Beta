package defpackage;

import android.content.Intent;
import android.net.Uri;
import org.telegram.messenger.a;
public final class o8 implements nd {
    public final byte a;
    public final u8 b;

    public o8(u8 u8Var, byte b) {
        this.a = b;
        this.b = u8Var;
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        u8 u8Var = this.b;
        switch (b) {
            case 0:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    u8Var.getParentActivity().startActivity(intent);
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            default:
                tl6 tl6Var = new tl6();
                tl6Var.G = (byte) 2;
                u8Var.presentFragment(tl6Var, true);
                return;
        }
    }
}
