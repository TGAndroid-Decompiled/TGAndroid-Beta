package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_contacts_search;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class t75 implements Runnable {
    public final byte a;
    public final e85 b;

    public t75(e85 e85Var, byte b) {
        this.a = b;
        this.b = e85Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e85 e85Var = this.b;
        switch (b) {
            case 0:
                String str = e85Var.j2;
                if (!TextUtils.isEmpty(str)) {
                    TLMethod_contacts_search tLMethod_contacts_search = new TLMethod_contacts_search();
                    tLMethod_contacts_search.q = str;
                    tLMethod_contacts_search.limit = 50;
                    e85Var.k2 = ConnectionsManager.getInstance(e85Var.a).sendRequest(tLMethod_contacts_search, new o34(e85Var, str, (byte) 9));
                    return;
                }
                return;
            case 1:
                e85Var.dismiss();
                return;
            case 2:
                e85Var.h2.O(false);
                return;
            default:
                e eVar = e85Var.q1;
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
