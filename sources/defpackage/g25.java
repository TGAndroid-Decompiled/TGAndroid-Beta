package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class g25 implements Runnable {
    public final byte a;
    public final r25 b;

    public g25(r25 r25Var, byte b) {
        this.a = b;
        this.b = r25Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r25 r25Var = this.b;
        switch (b) {
            case 0:
                String str = r25Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    r25Var.h2 = ConnectionsManager.getInstance(r25Var.a).sendRequest(tL_contacts_search, new lz3(r25Var, str, (byte) 8));
                    return;
                }
                return;
            case 1:
                r25Var.dismiss();
                return;
            case 2:
                r25Var.e2.O(false);
                return;
            default:
                e eVar = r25Var.n1;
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
