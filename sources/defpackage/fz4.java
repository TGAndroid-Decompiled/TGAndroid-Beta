package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class fz4 implements Runnable {
    public final byte a;
    public final qz4 b;

    public fz4(qz4 qz4Var, byte b) {
        this.a = b;
        this.b = qz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qz4 qz4Var = this.b;
        switch (b) {
            case 0:
                String str = qz4Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    qz4Var.h2 = ConnectionsManager.getInstance(qz4Var.a).sendRequest(tL_contacts_search, new wx3(qz4Var, str, (byte) 8));
                    return;
                }
                return;
            case 1:
                qz4Var.dismiss();
                return;
            case 2:
                qz4Var.e2.O(false);
                return;
            default:
                e eVar = qz4Var.n1;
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
