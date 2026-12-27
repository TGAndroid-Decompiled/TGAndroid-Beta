package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class q75 implements Runnable {
    public final byte a;
    public final b85 b;

    public q75(b85 b85Var, byte b) {
        this.a = b;
        this.b = b85Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b85 b85Var = this.b;
        switch (b) {
            case 0:
                String str = b85Var.j2;
                if (!TextUtils.isEmpty(str)) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.q = str;
                    tLMethod.limit = 50;
                    b85Var.k2 = ConnectionsManager.getInstance(b85Var.a).sendRequest(tLMethod, new l34(b85Var, str, (byte) 9));
                    return;
                }
                return;
            case 1:
                b85Var.dismiss();
                return;
            case 2:
                b85Var.h2.O(false);
                return;
            default:
                e eVar = b85Var.q1;
                if (eVar != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    eVar.showAsSheet(new PrivacyControlActivity(11, false), obj);
                    return;
                }
                return;
        }
    }
}
