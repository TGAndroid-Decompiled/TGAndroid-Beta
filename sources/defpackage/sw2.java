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
        z55 z55Var;
        String p;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                ix2 ix2Var = (ix2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (e21.a) {
                    ef4.b("sync contacts by alert");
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
                        if (z && av7.z0(activity)) {
                            d4f.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new a82(new ty1(rl3Var, activity, (byte) 13), (byte) 3));
                            return;
                        } else if (z2 && rl3Var.W1 && rl3Var.getUserConfig().V && activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                            qd qdVar = rj.v(activity, new oi3(rl3Var, (byte) 0)).a;
                            rl3Var.V1 = qdVar;
                            rl3Var.showDialog(qdVar);
                            return;
                        } else if (z3 && activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            if (activity instanceof sh0) {
                                qd x = ((sh0) activity).x(2131624121, ag6.M0(2131746973, null));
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
                yjc yjcVar = (yjc) obj;
                c.S("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                if (cVar.c.f(tL_walletState.public_key)) {
                    c.S("getSecretPhrase: device has secured phrase, requesting");
                    m75 m75Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    o62 o62Var = new o62(cVar, yjcVar, z, (byte) 2);
                    if (bArr == null) {
                        p = "";
                    } else {
                        m75Var.getClass();
                        p = m75.p(bArr);
                    }
                    m75.i.execute(new hg2(m75Var, m75Var.l(), p, true, (fkc) o62Var));
                    return;
                } else if (!tL_walletState.backup_enabled) {
                    c.m("getSecretPhrase: no server backup!");
                    yjcVar.a(null, "NO_LOCAL_BACKUP");
                    return;
                } else {
                    c.S("getSecretPhrase: exportSecretPhrase through password request");
                    int i = cVar.a;
                    sb sbVar = new sb((byte) 5);
                    op0 op0Var = new op0(cVar, yjcVar, (byte) 2);
                    if (!z) {
                        z55Var = null;
                    } else {
                        z55Var = new z55(cVar, yjcVar);
                    }
                    r78.a(i, sbVar, null, null, null, op0Var, this.c, this.d, new g54((qk4) null, z55Var));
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
