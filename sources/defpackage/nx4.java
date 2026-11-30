package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class nx4 implements Runnable {
    public final byte a;
    public final yx4 b;

    public nx4(yx4 yx4Var, byte b) {
        this.a = b;
        this.b = yx4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yx4 yx4Var = this.b;
        switch (b) {
            case 0:
                String str = yx4Var.k2;
                if (!TextUtils.isEmpty(str)) {
                    TLRPC.TL_contacts_search tL_contacts_search = new TLRPC.TL_contacts_search();
                    tL_contacts_search.q = str;
                    tL_contacts_search.limit = 50;
                    yx4Var.l2 = ConnectionsManager.getInstance(yx4Var.a).sendRequest(tL_contacts_search, new vw3(yx4Var, str, (byte) 8));
                    return;
                }
                return;
            case 1:
                yx4Var.dismiss();
                return;
            case 2:
                yx4Var.i2.O(false);
                return;
            default:
                e eVar = yx4Var.r1;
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
