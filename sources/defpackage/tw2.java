package defpackage;

import android.app.Activity;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class tw2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public tw2(sl3 sl3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = sl3Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.f = activity;
    }

    @Override
    public final void run() {
        r55 r55Var;
        String p;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                jx2 jx2Var = (jx2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (e21.a) {
                    ve4.b("sync contacts by alert");
                }
                jx2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                return;
            case 1:
                sl3 sl3Var = (sl3) obj2;
                Activity activity = (Activity) obj;
                if (sl3Var.getParentActivity() != null) {
                    sl3Var.v2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        sl3Var.B0 = true;
                        if (z && ot7.z0(activity)) {
                            h2f.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new b82(new uy1(sl3Var, activity, (byte) 13), (byte) 3));
                            return;
                        } else if (z2 && sl3Var.W1 && sl3Var.getUserConfig().V && activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                            qd qdVar = rj.v(activity, new pi3(sl3Var, (byte) 0)).a;
                            sl3Var.V1 = qdVar;
                            sl3Var.showDialog(qdVar);
                            return;
                        } else if (z3 && activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            if (activity instanceof sh0) {
                                qd x = ((sh0) activity).x(2131624121, qf6.M0(2131747013, null));
                                sl3Var.V1 = x;
                                sl3Var.showDialog(x);
                                return;
                            }
                            return;
                        } else {
                            sl3Var.C2(true);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                c cVar = (c) obj2;
                jic jicVar = (jic) obj;
                c.S("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                if (cVar.c.f(tL_walletState.public_key)) {
                    c.S("getSecretPhrase: device has secured phrase, requesting");
                    e75 e75Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    p62 p62Var = new p62(cVar, jicVar, z, (byte) 2);
                    if (bArr == null) {
                        p = "";
                    } else {
                        e75Var.getClass();
                        p = e75.p(bArr);
                    }
                    e75.i.execute(new ig2(e75Var, e75Var.l(), p, true, (qic) p62Var));
                    return;
                } else if (!tL_walletState.backup_enabled) {
                    c.m("getSecretPhrase: no server backup!");
                    jicVar.a(null, "NO_LOCAL_BACKUP");
                    return;
                } else {
                    c.S("getSecretPhrase: exportSecretPhrase through password request");
                    int i = cVar.a;
                    sb sbVar = new sb((byte) 5);
                    op0 op0Var = new op0(cVar, jicVar, (byte) 2);
                    if (!z) {
                        r55Var = null;
                    } else {
                        r55Var = new r55(cVar, jicVar);
                    }
                    i68.a(i, sbVar, null, null, null, op0Var, this.c, this.d, new g54((vl4) null, r55Var));
                    return;
                }
        }
    }

    public tw2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
