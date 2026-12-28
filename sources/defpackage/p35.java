package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class p35 implements Runnable {
    public final byte a;
    public final z35 b;

    public p35(z35 z35Var, byte b) {
        this.a = b;
        this.b = z35Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z35 z35Var = this.b;
        switch (b) {
            case 0:
                String str = z35Var.j2;
                if (!TextUtils.isEmpty(str)) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.q = str;
                    tLMethod.limit = 50;
                    z35Var.k2 = ConnectionsManager.getInstance(z35Var.a).sendRequest(tLMethod, new i04(z35Var, str, (byte) 9));
                    return;
                }
                return;
            case 1:
                e eVar = z35Var.q1;
                if (eVar != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    eVar.showAsSheet(new PrivacyControlActivity(11, false), obj);
                    return;
                }
                return;
            case 2:
                z35Var.dismiss();
                return;
            default:
                z35Var.h2.O(false);
                return;
        }
    }
}
