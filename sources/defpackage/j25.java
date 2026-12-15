package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class j25 implements Runnable {
    public final byte a;
    public final u25 b;

    public j25(u25 u25Var, byte b) {
        this.a = b;
        this.b = u25Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u25 u25Var = this.b;
        switch (b) {
            case 0:
                String str = u25Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    u25Var.h2 = ConnectionsManager.getInstance(u25Var.a).sendRequest(tL_contacts_search, new oz3(u25Var, str, (byte) 8));
                    return;
                }
                return;
            case 1:
                u25Var.dismiss();
                return;
            case 2:
                u25Var.e2.O(false);
                return;
            default:
                e eVar = u25Var.n1;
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
