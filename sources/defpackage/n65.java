package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class n65 implements Runnable {
    public final byte a;
    public final y65 b;

    public n65(y65 y65Var, byte b) {
        this.a = b;
        this.b = y65Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y65 y65Var = this.b;
        switch (b) {
            case 0:
                String str = y65Var.j2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    y65Var.k2 = ConnectionsManager.getInstance(y65Var.a).sendRequest(tL_contacts_search, new i24(y65Var, str, (byte) 8));
                    return;
                }
                return;
            case 1:
                y65Var.dismiss();
                return;
            case 2:
                y65Var.h2.O(false);
                return;
            default:
                e eVar = y65Var.q1;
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
