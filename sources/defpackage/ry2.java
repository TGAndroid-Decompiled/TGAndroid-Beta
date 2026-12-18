package defpackage;

import android.app.Activity;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class ry2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public ry2(bp3 bp3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = bp3Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.f = activity;
    }

    @Override
    public final void run() {
        sc5 sc5Var;
        String p;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                gz2 gz2Var = (gz2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (g31.a) {
                    pj4.b("sync contacts by alert");
                }
                gz2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                return;
            case 1:
                bp3 bp3Var = (bp3) obj2;
                Activity activity = (Activity) obj;
                if (bp3Var.getParentActivity() != null) {
                    bp3Var.y2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        bp3Var.E0 = true;
                        if (z && e38.y0(activity)) {
                            uhf.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new j92(new py1(bp3Var, activity, (byte) 14), (byte) 3));
                            return;
                        } else if (z2 && bp3Var.Z1 && bp3Var.getUserConfig().Y && activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                            ee eeVar = ek.v(activity, new am3(bp3Var, (byte) 0)).a;
                            bp3Var.Y1 = eeVar;
                            bp3Var.showDialog(eeVar);
                            return;
                        } else if (z3 && activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            if (activity instanceof pi0) {
                                ee x = ((pi0) activity).x(2131624138, on6.M0(2131746905, null));
                                bp3Var.Y1 = x;
                                bp3Var.showDialog(x);
                                return;
                            }
                            return;
                        } else {
                            bp3Var.J2(true);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                c cVar = (c) obj2;
                rvc rvcVar = (rvc) obj;
                c.S("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                if (cVar.c.f(tL_walletState.public_key)) {
                    c.S("getSecretPhrase: device has secured phrase, requesting");
                    ge5 ge5Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    w72 w72Var = new w72(cVar, rvcVar, z, (byte) 2);
                    if (bArr == null) {
                        p = "";
                    } else {
                        ge5Var.getClass();
                        p = ge5.p(bArr);
                    }
                    ge5.i.execute(new bi2(ge5Var, ge5Var.l(), p, true, (yvc) w72Var));
                    return;
                } else if (!tL_walletState.backup_enabled) {
                    c.m("getSecretPhrase: no server backup!");
                    rvcVar.a(null, "NO_LOCAL_BACKUP");
                    return;
                } else {
                    c.S("getSecretPhrase: exportSecretPhrase through password request");
                    int i = cVar.a;
                    vb vbVar = new vb((byte) 5);
                    pq0 pq0Var = new pq0(cVar, rvcVar, (byte) 2);
                    if (!z) {
                        sc5Var = null;
                    } else {
                        sc5Var = new sc5(cVar, rvcVar);
                    }
                    sg8.a(i, vbVar, null, null, null, pq0Var, this.c, this.d, new w84((cp4) null, sc5Var));
                    return;
                }
        }
    }

    public ry2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
