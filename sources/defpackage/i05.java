package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class i05 implements Runnable {
    public final byte a;
    public final t05 b;

    public i05(t05 t05Var, byte b) {
        this.a = b;
        this.b = t05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t05 t05Var = this.b;
        switch (b) {
            case 0:
                String str = t05Var.g2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    t05Var.h2 = ConnectionsManager.getInstance(t05Var.a).sendRequest(tL_contacts_search, new ry3(t05Var, str, (byte) 8));
                    return;
                }
                return;
            case 1:
                t05Var.dismiss();
                return;
            case 2:
                t05Var.e2.O(false);
                return;
            default:
                e eVar = t05Var.n1;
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
