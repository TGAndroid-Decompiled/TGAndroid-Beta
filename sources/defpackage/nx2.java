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

    public nx2(nm3 nm3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = nm3Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.f = activity;
    }

    @Override
    public final void run() {
        z75 z75Var;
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
                    zf4.b("sync contacts by alert");
                }
                by2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                return;
            case 1:
                nm3 nm3Var = (nm3) obj2;
                Activity activity = (Activity) obj;
                if (nm3Var.getParentActivity() != null) {
                    nm3Var.v2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        nm3Var.B0 = true;
                        if (z && xw7.z0(activity)) {
                            n6f.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new g82(new tx1(nm3Var, activity, (byte) 14), (byte) 3));
                            return;
                        } else if (z2 && nm3Var.W1 && nm3Var.getUserConfig().V && activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                            de deVar = dk.v(activity, new lj3(nm3Var, (byte) 0)).a;
                            nm3Var.V1 = deVar;
                            nm3Var.showDialog(deVar);
                            return;
                        } else if (z3 && activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            if (activity instanceof di0) {
                                de x = ((di0) activity).x(2131624122, fi6.M0(2131746941, null));
                                nm3Var.V1 = x;
                                nm3Var.showDialog(x);
                                return;
                            }
                            return;
                        } else {
                            nm3Var.C2(true);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                c cVar = (c) obj2;
                jmc jmcVar = (jmc) obj;
                c.S("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                if (cVar.c.f(tL_walletState.public_key)) {
                    c.S("getSecretPhrase: device has secured phrase, requesting");
                    n95 n95Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    u62 u62Var = new u62(cVar, jmcVar, z, (byte) 2);
                    if (bArr == null) {
                        p = "";
                    } else {
                        n95Var.getClass();
                        p = n95.p(bArr);
                    }
                    n95.i.execute(new yg2(n95Var, n95Var.l(), p, true, (qmc) u62Var));
                    return;
                } else if (!tL_walletState.backup_enabled) {
                    c.m("getSecretPhrase: no server backup!");
                    jmcVar.a(null, "NO_LOCAL_BACKUP");
                    return;
                } else {
                    c.S("getSecretPhrase: exportSecretPhrase through password request");
                    int i = cVar.a;
                    vb vbVar = new vb((byte) 5);
                    zp0 zp0Var = new zp0(cVar, jmcVar, (byte) 2);
                    if (!z) {
                        z75Var = null;
                    } else {
                        z75Var = new z75(cVar, jmcVar);
                    }
                    v98.a(i, vbVar, null, null, null, zp0Var, this.c, this.d, new a64((il4) null, z75Var));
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
