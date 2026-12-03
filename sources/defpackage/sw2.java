package defpackage;

import android.app.Activity;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class sw2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public sw2(rl3 rl3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = rl3Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.f = activity;
    }

    @Override
    public final void run() {
        p55 p55Var;
        String p;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                ix2 ix2Var = (ix2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (d21.a) {
                    ue4.b("sync contacts by alert");
                }
                ix2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                return;
            case 1:
                rl3 rl3Var = (rl3) obj2;
                Activity activity = (Activity) obj;
                if (rl3Var.getParentActivity() != null) {
                    rl3Var.v2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        rl3Var.B0 = true;
                        if (z && nt7.z0(activity)) {
                            h2f.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new a82(new ty1(rl3Var, activity, (byte) 13), (byte) 3));
                            return;
                        } else if (z2 && rl3Var.W1 && rl3Var.getUserConfig().V && activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                            pd pdVar = qj.v(activity, new oi3(rl3Var, (byte) 0)).a;
                            rl3Var.V1 = pdVar;
                            rl3Var.showDialog(pdVar);
                            return;
                        } else if (z3 && activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            if (activity instanceof rh0) {
                                pd x = ((rh0) activity).x(2131624121, of6.M0(2131747013, null));
                                rl3Var.V1 = x;
                                rl3Var.showDialog(x);
                                return;
                            }
                            return;
                        } else {
                            rl3Var.C2(true);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                c cVar = (c) obj2;
                iic iicVar = (iic) obj;
                c.S("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                if (cVar.c.f(tL_walletState.public_key)) {
                    c.S("getSecretPhrase: device has secured phrase, requesting");
                    c75 c75Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    o62 o62Var = new o62(cVar, iicVar, z, (byte) 2);
                    if (bArr == null) {
                        p = "";
                    } else {
                        c75Var.getClass();
                        p = c75.p(bArr);
                    }
                    c75.i.execute(new hg2(c75Var, c75Var.l(), p, true, (pic) o62Var));
                    return;
                } else if (!tL_walletState.backup_enabled) {
                    c.m("getSecretPhrase: no server backup!");
                    iicVar.a(null, "NO_LOCAL_BACKUP");
                    return;
                } else {
                    c.S("getSecretPhrase: exportSecretPhrase through password request");
                    int i = cVar.a;
                    sb sbVar = new sb((byte) 5);
                    np0 np0Var = new np0(cVar, iicVar, (byte) 2);
                    if (!z) {
                        p55Var = null;
                    } else {
                        p55Var = new p55(cVar, iicVar);
                    }
                    h68.a(i, sbVar, null, null, null, np0Var, this.c, this.d, new f54((ul4) null, p55Var));
                    return;
                }
        }
    }

    public sw2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
