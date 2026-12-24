package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_contacts_search;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class u25 implements Runnable {
    public final byte a;
    public final e35 b;

    public u25(e35 e35Var, byte b) {
        this.a = b;
        this.b = e35Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e35 e35Var = this.b;
        switch (b) {
            case 0:
                String str = e35Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
                    tLMethod_contacts_search.q = str;
                    tLMethod_contacts_search.limit = 50;
                    e35Var.h2 = ConnectionsManager.getInstance(e35Var.a).sendRequest(tLMethod_contacts_search, new oz3(e35Var, str, (byte) 9));
                    return;
                }
                return;
            case 1:
                e35Var.dismiss();
                return;
            case 2:
                e35Var.e2.O(false);
                return;
            default:
                e eVar = e35Var.n1;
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
