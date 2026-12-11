package defpackage;

import android.app.Activity;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class ax2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public ax2(am3 am3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = am3Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.f = activity;
    }

    @Override
    public final void run() {
        j75 j75Var;
        String p;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                px2 px2Var = (px2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (o21.a) {
                    lf4.b("sync contacts by alert");
                }
                px2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                return;
            case 1:
                am3 am3Var = (am3) obj2;
                Activity activity = (Activity) obj;
                if (am3Var.getParentActivity() != null) {
                    am3Var.v2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        am3Var.B0 = true;
                        if (z && aw7.z0(activity)) {
                            t4f.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new g82(new tx1(am3Var, activity, (byte) 14), (byte) 3));
                            return;
                        } else if (z2 && am3Var.W1 && am3Var.getUserConfig().V && activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                            ce ceVar = ck.v(activity, new zi3(am3Var, (byte) 0)).a;
                            am3Var.V1 = ceVar;
                            am3Var.showDialog(ceVar);
                            return;
                        } else if (z3 && activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            if (activity instanceof di0) {
                                ce x = ((di0) activity).x(2131624122, jh6.M0(2131746957, null));
                                am3Var.V1 = x;
                                am3Var.showDialog(x);
                                return;
                            }
                            return;
                        } else {
                            am3Var.C2(true);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                c cVar = (c) obj2;
                qkc qkcVar = (qkc) obj;
                c.S("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                if (cVar.c.f(tL_walletState.public_key)) {
                    c.S("getSecretPhrase: device has secured phrase, requesting");
                    w85 w85Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    u62 u62Var = new u62(cVar, qkcVar, z, (byte) 2);
                    if (bArr == null) {
                        p = "";
                    } else {
                        w85Var.getClass();
                        p = w85.p(bArr);
                    }
                    w85.i.execute(new pg2(w85Var, w85Var.l(), p, true, (xkc) u62Var));
                    return;
                } else if (!tL_walletState.backup_enabled) {
                    c.m("getSecretPhrase: no server backup!");
                    qkcVar.a(null, "NO_LOCAL_BACKUP");
                    return;
                } else {
                    c.S("getSecretPhrase: exportSecretPhrase through password request");
                    int i = cVar.a;
                    ub ubVar = new ub((byte) 5);
                    zp0 zp0Var = new zp0(cVar, qkcVar, (byte) 2);
                    if (!z) {
                        j75Var = null;
                    } else {
                        j75Var = new j75(cVar, qkcVar);
                    }
                    t88.a(i, ubVar, null, null, null, zp0Var, this.c, this.d, new m54((wk4) null, j75Var));
                    return;
                }
        }
    }

    public ax2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
