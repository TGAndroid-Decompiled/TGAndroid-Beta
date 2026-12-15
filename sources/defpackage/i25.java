package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class i25 implements Runnable {
    public final byte a;
    public final t25 b;

    public i25(t25 t25Var, byte b) {
        this.a = b;
        this.b = t25Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t25 t25Var = this.b;
        switch (b) {
            case 0:
                String str = t25Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    t25Var.h2 = ConnectionsManager.getInstance(t25Var.a).sendRequest(tL_contacts_search, new nz3(t25Var, str, (byte) 8));
                    return;
                }
                return;
            case 1:
                t25Var.dismiss();
                return;
            case 2:
                t25Var.e2.O(false);
                return;
            default:
                e eVar = t25Var.n1;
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
