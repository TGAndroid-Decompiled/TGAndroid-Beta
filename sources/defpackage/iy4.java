package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class iy4 implements Runnable {
    public final byte a;
    public final ty4 b;

    public iy4(ty4 ty4Var, byte b) {
        this.a = b;
        this.b = ty4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ty4 ty4Var = this.b;
        switch (b) {
            case 0:
                String str = ty4Var.k2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    ty4Var.l2 = ConnectionsManager.getInstance(ty4Var.a).sendRequest(tL_contacts_search, new yw3(ty4Var, str, (byte) 8));
                    return;
                }
                return;
            case 1:
                ty4Var.dismiss();
                return;
            case 2:
                ty4Var.i2.O(false);
                return;
            default:
                e eVar = ty4Var.r1;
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
