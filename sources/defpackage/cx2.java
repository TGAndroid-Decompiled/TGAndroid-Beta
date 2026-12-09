package defpackage;

import android.app.Activity;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class cx2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public cx2(bm3 bm3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = bm3Var;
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
                sx2 sx2Var = (sx2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (o21.a) {
                    mf4.b("sync contacts by alert");
                }
                sx2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                return;
            case 1:
                bm3 bm3Var = (bm3) obj2;
                Activity activity = (Activity) obj;
                if (bm3Var.getParentActivity() != null) {
                    bm3Var.v2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        bm3Var.B0 = true;
                        if (z && mw7.z0(activity)) {
                            c5f.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new j82(new xx1(bm3Var, activity, (byte) 14), (byte) 3));
                            return;
                        } else if (z2 && bm3Var.W1 && bm3Var.getUserConfig().V && activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                            de deVar = dk.v(activity, new aj3(bm3Var, (byte) 0)).a;
                            bm3Var.V1 = deVar;
                            bm3Var.showDialog(deVar);
                            return;
                        } else if (z3 && activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            if (activity instanceof ci0) {
                                de x = ((ci0) activity).x(2131624122, kh6.M0(2131746965, null));
                                bm3Var.V1 = x;
                                bm3Var.showDialog(x);
                                return;
                            }
                            return;
                        } else {
                            bm3Var.B2(true);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                c cVar = (c) obj2;
                zkc zkcVar = (zkc) obj;
                c.S("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                if (cVar.c.f(tL_walletState.public_key)) {
                    c.S("getSecretPhrase: device has secured phrase, requesting");
                    x85 x85Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    x62 x62Var = new x62(cVar, zkcVar, z, (byte) 2);
                    if (bArr == null) {
                        p = "";
                    } else {
                        x85Var.getClass();
                        p = x85.p(bArr);
                    }
                    x85.i.execute(new qg2(x85Var, x85Var.l(), p, true, (glc) x62Var));
                    return;
                } else if (!tL_walletState.backup_enabled) {
                    c.m("getSecretPhrase: no server backup!");
                    zkcVar.a(null, "NO_LOCAL_BACKUP");
                    return;
                } else {
                    c.S("getSecretPhrase: exportSecretPhrase through password request");
                    int i = cVar.a;
                    vb vbVar = new vb((byte) 5);
                    yp0 yp0Var = new yp0(cVar, zkcVar, (byte) 2);
                    if (!z) {
                        j75Var = null;
                    } else {
                        j75Var = new j75(cVar, zkcVar);
                    }
                    d98.a(i, vbVar, null, null, null, yp0Var, this.c, this.d, new o54((ok4) null, j75Var));
                    return;
                }
        }
    }

    public cx2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
