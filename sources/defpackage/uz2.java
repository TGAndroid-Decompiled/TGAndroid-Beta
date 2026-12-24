package defpackage;

import android.app.Activity;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class uz2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public uz2(gq3 gq3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = gq3Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.f = activity;
    }

    @Override
    public final void run() {
        be5 be5Var;
        String p;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                j03 j03Var = (j03) obj2;
                HashMap hashMap = (HashMap) obj;
                if (g41.a) {
                    tk4.b("sync contacts by alert");
                }
                j03Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                return;
            case 1:
                gq3 gq3Var = (gq3) obj2;
                Activity activity = (Activity) obj;
                if (gq3Var.getParentActivity() != null) {
                    gq3Var.y2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        gq3Var.E0 = true;
                        if (z && s48.A0(activity)) {
                            hkf.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new ga2(new ww1(gq3Var, activity, (byte) 16), (byte) 3));
                            return;
                        } else if (z2 && gq3Var.Z1 && gq3Var.getUserConfig().Y && activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                            ef efVar = el.v(activity, new fn3(gq3Var, (byte) 0)).a;
                            gq3Var.Y1 = efVar;
                            gq3Var.showDialog(efVar);
                            return;
                        } else if (z3 && activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            if (activity instanceof pj0) {
                                ef x = ((pj0) activity).x(2131624139, xo6.M0(2131746861, null));
                                gq3Var.Y1 = x;
                                gq3Var.showDialog(x);
                                return;
                            }
                            return;
                        } else {
                            gq3Var.J2(true);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                c cVar = (c) obj2;
                dyc dycVar = (dyc) obj;
                c.V("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                if (cVar.c.f(tL_walletState.public_key)) {
                    c.V("getSecretPhrase: device has secured phrase, requesting");
                    pf5 pf5Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    t82 t82Var = new t82(cVar, dycVar, z, (byte) 2);
                    if (bArr == null) {
                        p = "";
                    } else {
                        pf5Var.getClass();
                        p = pf5.p(bArr);
                    }
                    pf5.i.execute(new fj2(pf5Var, pf5Var.l(), p, true, (kyc) t82Var));
                    return;
                } else if (!tL_walletState.backup_enabled) {
                    c.o("getSecretPhrase: no server backup!");
                    dycVar.a(null, "NO_LOCAL_BACKUP");
                    return;
                } else {
                    c.V("getSecretPhrase: exportSecretPhrase through password request");
                    int i = cVar.a;
                    vb vbVar = new vb((byte) 5);
                    pr0 pr0Var = new pr0(cVar, dycVar, (byte) 2);
                    if (!z) {
                        be5Var = null;
                    } else {
                        be5Var = new be5(cVar, dycVar);
                    }
                    ei8.a(i, vbVar, null, null, null, pr0Var, this.c, this.d, new da4((rb5) null, be5Var));
                    return;
                }
        }
    }

    public uz2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
