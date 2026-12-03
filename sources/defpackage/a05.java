package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class a05 implements Runnable {
    public final byte a;
    public final l05 b;

    public a05(l05 l05Var, byte b) {
        this.a = b;
        this.b = l05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l05 l05Var = this.b;
        switch (b) {
            case 0:
                String str = l05Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    l05Var.h2 = ConnectionsManager.getInstance(l05Var.a).sendRequest(tL_contacts_search, new qy3(l05Var, str, (byte) 8));
                    return;
                }
                return;
            case 1:
                l05Var.dismiss();
                return;
            case 2:
                l05Var.e2.O(false);
                return;
            default:
                e eVar = l05Var.n1;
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
