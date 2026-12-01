package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class ez4 implements Runnable {
    public final byte a;
    public final pz4 b;

    public ez4(pz4 pz4Var, byte b) {
        this.a = b;
        this.b = pz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pz4 pz4Var = this.b;
        switch (b) {
            case 0:
                String str = pz4Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    pz4Var.h2 = ConnectionsManager.getInstance(pz4Var.a).sendRequest(tL_contacts_search, new vx3(pz4Var, str, (byte) 8));
                    return;
                }
                return;
            case 1:
                pz4Var.dismiss();
                return;
            case 2:
                pz4Var.e2.O(false);
                return;
            default:
                e eVar = pz4Var.n1;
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
