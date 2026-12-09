package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class s15 implements Runnable {
    public final byte a;
    public final d25 b;

    public s15(d25 d25Var, byte b) {
        this.a = b;
        this.b = d25Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d25 d25Var = this.b;
        switch (b) {
            case 0:
                String str = d25Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    d25Var.h2 = ConnectionsManager.getInstance(d25Var.a).sendRequest(tL_contacts_search, new zy3(d25Var, str, (byte) 8));
                    return;
                }
                return;
            case 1:
                d25Var.dismiss();
                return;
            case 2:
                d25Var.e2.O(false);
                return;
            default:
                e eVar = d25Var.n1;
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
