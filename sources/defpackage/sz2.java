package defpackage;

import android.app.Activity;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class sz2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public sz2(eq3 eq3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = eq3Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.f = activity;
    }

    @Override
    public final void run() {
        xd5 xd5Var;
        String p;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                h03 h03Var = (h03) obj2;
                HashMap hashMap = (HashMap) obj;
                if (e41.a) {
                    rk4.b("sync contacts by alert");
                }
                h03Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                return;
            case 1:
                eq3 eq3Var = (eq3) obj2;
                Activity activity = (Activity) obj;
                if (eq3Var.getParentActivity() != null) {
                    eq3Var.y2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        eq3Var.E0 = true;
                        if (z && e48.A0(activity)) {
                            zif.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new ea2(new uw1(eq3Var, activity, (byte) 16), (byte) 3));
                            return;
                        } else if (z2 && eq3Var.Z1 && eq3Var.getUserConfig().Y && activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                            ef efVar = el.v(activity, new dn3(eq3Var, (byte) 0)).a;
                            eq3Var.Y1 = efVar;
                            eq3Var.showDialog(efVar);
                            return;
                        } else if (z3 && activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            if (activity instanceof pj0) {
                                ef x = ((pj0) activity).x(2131624139, uo6.M0(2131746864, null));
                                eq3Var.Y1 = x;
                                eq3Var.showDialog(x);
                                return;
                            }
                            return;
                        } else {
                            eq3Var.J2(true);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                c cVar = (c) obj2;
                vwc vwcVar = (vwc) obj;
                c.V("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                if (cVar.c.f(tL_walletState.public_key)) {
                    c.V("getSecretPhrase: device has secured phrase, requesting");
                    lf5 lf5Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    r82 r82Var = new r82(cVar, vwcVar, z, (byte) 2);
                    if (bArr == null) {
                        p = "";
                    } else {
                        lf5Var.getClass();
                        p = lf5.p(bArr);
                    }
                    lf5.i.execute(new dj2(lf5Var, lf5Var.l(), p, true, (cxc) r82Var));
                    return;
                } else if (!tL_walletState.backup_enabled) {
                    c.o("getSecretPhrase: no server backup!");
                    vwcVar.a(null, "NO_LOCAL_BACKUP");
                    return;
                } else {
                    c.V("getSecretPhrase: exportSecretPhrase through password request");
                    int i = cVar.a;
                    vb vbVar = new vb((byte) 5);
                    or0 or0Var = new or0(cVar, vwcVar, (byte) 2);
                    if (!z) {
                        xd5Var = null;
                    } else {
                        xd5Var = new xd5(cVar, vwcVar);
                    }
                    eh8.a(i, vbVar, null, null, null, or0Var, this.c, this.d, new ba4((w85) null, xd5Var));
                    return;
                }
        }
    }

    public sz2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
