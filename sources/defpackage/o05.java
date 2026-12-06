package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class o05 implements Runnable {
    public final byte a;
    public final z05 b;

    public o05(z05 z05Var, byte b) {
        this.a = b;
        this.b = z05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z05 z05Var = this.b;
        switch (b) {
            case 0:
                String str = z05Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    z05Var.h2 = ConnectionsManager.getInstance(z05Var.a).sendRequest(tL_contacts_search, new vy3(z05Var, str, (byte) 8));
                    return;
                }
                return;
            case 1:
                z05Var.dismiss();
                return;
            case 2:
                z05Var.e2.O(false);
                return;
            default:
                e eVar = z05Var.n1;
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
