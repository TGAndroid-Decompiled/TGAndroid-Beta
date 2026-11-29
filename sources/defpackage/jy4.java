package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class jy4 implements Runnable {
    public final byte a;
    public final uy4 b;

    public jy4(uy4 uy4Var, byte b) {
        this.a = b;
        this.b = uy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uy4 uy4Var = this.b;
        switch (b) {
            case 0:
                String str = uy4Var.k2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    uy4Var.l2 = ConnectionsManager.getInstance(uy4Var.a).sendRequest(tL_contacts_search, new sx3(uy4Var, str, (byte) 8));
                    return;
                }
                return;
            case 1:
                uy4Var.dismiss();
                return;
            case 2:
                uy4Var.i2.O(false);
                return;
            default:
                e eVar = uy4Var.r1;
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
