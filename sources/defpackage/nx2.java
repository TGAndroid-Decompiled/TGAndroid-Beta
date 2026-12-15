package defpackage;

import android.app.Activity;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class nx2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public nx2(om3 om3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = om3Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.f = activity;
    }

    @Override
    public final void run() {
        b85 b85Var;
        String p;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                by2 by2Var = (by2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (o21.a) {
                    bg4.b("sync contacts by alert");
                }
                by2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                return;
            case 1:
                om3 om3Var = (om3) obj2;
                Activity activity = (Activity) obj;
                if (om3Var.getParentActivity() != null) {
                    om3Var.v2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        om3Var.B0 = true;
                        if (z && ax7.z0(activity)) {
                            x6f.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new g82(new ux1(om3Var, activity, (byte) 14), (byte) 3));
                            return;
                        } else if (z2 && om3Var.W1 && om3Var.getUserConfig().V && activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                            de deVar = dk.v(activity, new mj3(om3Var, (byte) 0)).a;
                            om3Var.V1 = deVar;
                            om3Var.showDialog(deVar);
                            return;
                        } else if (z3 && activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            if (activity instanceof di0) {
                                de x = ((di0) activity).x(2131624122, hi6.M0(2131746941, null));
                                om3Var.V1 = x;
                                om3Var.showDialog(x);
                                return;
                            }
                            return;
                        } else {
                            om3Var.C2(true);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                c cVar = (c) obj2;
                qmc qmcVar = (qmc) obj;
                c.S("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                if (cVar.c.f(tL_walletState.public_key)) {
                    c.S("getSecretPhrase: device has secured phrase, requesting");
                    p95 p95Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    u62 u62Var = new u62(cVar, qmcVar, z, (byte) 2);
                    if (bArr == null) {
                        p = "";
                    } else {
                        p95Var.getClass();
                        p = p95.p(bArr);
                    }
                    p95.i.execute(new yg2(p95Var, p95Var.l(), p, true, (xmc) u62Var));
                    return;
                } else if (!tL_walletState.backup_enabled) {
                    c.m("getSecretPhrase: no server backup!");
                    qmcVar.a(null, "NO_LOCAL_BACKUP");
                    return;
                } else {
                    c.S("getSecretPhrase: exportSecretPhrase through password request");
                    int i = cVar.a;
                    vb vbVar = new vb((byte) 5);
                    zp0 zp0Var = new zp0(cVar, qmcVar, (byte) 2);
                    if (!z) {
                        b85Var = null;
                    } else {
                        b85Var = new b85(cVar, qmcVar);
                    }
                    y98.a(i, vbVar, null, null, null, zp0Var, this.c, this.d, new c64((kl4) null, b85Var));
                    return;
                }
        }
    }

    public nx2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
