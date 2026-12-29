package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class q35 implements Runnable {
    public final byte a;
    public final a45 b;

    public q35(a45 a45Var, byte b) {
        this.a = b;
        this.b = a45Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a45 a45Var = this.b;
        switch (b) {
            case 0:
                String str = a45Var.j2;
                if (!TextUtils.isEmpty(str)) {
                    ?? tLMethod = new TLMethod();
                    tLMethod.q = str;
                    tLMethod.limit = 50;
                    a45Var.k2 = ConnectionsManager.getInstance(a45Var.a).sendRequest(tLMethod, new j04(a45Var, str, (byte) 9));
                    return;
                }
                return;
            case 1:
                e eVar = a45Var.q1;
                if (eVar != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    eVar.showAsSheet(new PrivacyControlActivity(11, false), obj);
                    return;
                }
                return;
            case 2:
                a45Var.dismiss();
                return;
            default:
                a45Var.h2.O(false);
                return;
        }
    }
}
