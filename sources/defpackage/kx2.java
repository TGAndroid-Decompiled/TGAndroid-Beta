package defpackage;

import android.app.Activity;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class kx2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public kx2(om3 om3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = om3Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.f = activity;
    }

    @Override
    public final void run() {
        m85 m85Var;
        String p;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                yx2 yx2Var = (yx2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (l21.a) {
                    zf4.b("sync contacts by alert");
                }
                yx2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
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
                        if (z && gy7.A0(activity)) {
                            iaf.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new b82(new nx1(om3Var, activity, (byte) 15), (byte) 3));
                            return;
                        } else if (z2 && om3Var.W1 && om3Var.getUserConfig().V && activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                            de deVar = dk.v(activity, new lj3(om3Var, (byte) 0)).a;
                            om3Var.V1 = deVar;
                            om3Var.showDialog(deVar);
                            return;
                        } else if (z3 && activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            if (activity instanceof di0) {
                                de x = ((di0) activity).x(2131624123, wi6.M0(2131746892, null));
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
                vpc vpcVar = (vpc) obj;
                c.V("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                if (cVar.c.f(tL_walletState.public_key)) {
                    c.V("getSecretPhrase: device has secured phrase, requesting");
                    y95 y95Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    o62 o62Var = new o62(cVar, vpcVar, z, (byte) 2);
                    if (bArr == null) {
                        p = "";
                    } else {
                        y95Var.getClass();
                        p = y95.p(bArr);
                    }
                    y95.i.execute(new yg2(y95Var, y95Var.l(), p, true, (cqc) o62Var));
                    return;
                } else if (!tL_walletState.backup_enabled) {
                    c.o("getSecretPhrase: no server backup!");
                    vpcVar.a(null, "NO_LOCAL_BACKUP");
                    return;
                } else {
                    c.V("getSecretPhrase: exportSecretPhrase through password request");
                    int i = cVar.a;
                    vb vbVar = new vb((byte) 5);
                    xp0 xp0Var = new xp0(cVar, vpcVar, (byte) 2);
                    if (!z) {
                        m85Var = null;
                    } else {
                        m85Var = new m85(cVar, vpcVar);
                    }
                    qb8.a(i, vbVar, null, null, null, xp0Var, this.c, this.d, new b64((mn4) null, m85Var));
                    return;
                }
        }
    }

    public kx2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
