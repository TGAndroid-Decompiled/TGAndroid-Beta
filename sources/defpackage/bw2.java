package defpackage;

import android.app.Activity;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class bw2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public bw2(bl3 bl3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = bl3Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.f = activity;
    }

    @Override
    public final void run() {
        y35 y35Var;
        String p;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                rw2 rw2Var = (rw2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (f21.a) {
                    fd4.b("sync contacts by alert");
                }
                rw2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                return;
            case 1:
                bl3 bl3Var = (bl3) obj2;
                Activity activity = (Activity) obj;
                if (bl3Var.getParentActivity() != null) {
                    bl3Var.v2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        bl3Var.B0 = true;
                        if (z && xq7.F0(activity)) {
                            wye.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new p72(new ox1(bl3Var, activity, (byte) 14), (byte) 3));
                            return;
                        } else if (z2 && bl3Var.W1 && bl3Var.getUserConfig().V && activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                            ie ieVar = jk.v(activity, new zh3(bl3Var, (byte) 0)).a;
                            bl3Var.V1 = ieVar;
                            bl3Var.showDialog(ieVar);
                            return;
                        } else if (z3 && activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            if (activity instanceof uh0) {
                                ie x = ((uh0) activity).x(2131624119, nd6.M0(2131746994, null));
                                bl3Var.V1 = x;
                                bl3Var.showDialog(x);
                                return;
                            }
                            return;
                        } else {
                            bl3Var.C2(true);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                c cVar = (c) obj2;
                kfc kfcVar = (kfc) obj;
                c.P("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                if (cVar.c.f(tL_walletState.public_key)) {
                    c.P("getSecretPhrase: device has secured phrase, requesting");
                    d55 d55Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    f62 f62Var = new f62(cVar, kfcVar, z, (byte) 2);
                    if (bArr == null) {
                        p = "";
                    } else {
                        d55Var.getClass();
                        p = d55.p(bArr);
                    }
                    d55.i.execute(new xf2(d55Var, d55Var.l(), p, true, (rfc) f62Var));
                    return;
                } else if (!tL_walletState.backup_enabled) {
                    c.m("getSecretPhrase: no server backup!");
                    kfcVar.a(null, "NO_LOCAL_BACKUP");
                    return;
                } else {
                    c.P("getSecretPhrase: exportSecretPhrase through password request");
                    int i = cVar.a;
                    sb sbVar = new sb((byte) 5);
                    qp0 qp0Var = new qp0(cVar, kfcVar, (byte) 2);
                    if (!z) {
                        y35Var = null;
                    } else {
                        y35Var = new y35(cVar, kfcVar);
                    }
                    q38.a(i, sbVar, null, null, null, qp0Var, this.c, this.d, new h44((qi4) null, y35Var));
                    return;
                }
        }
    }

    public bw2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
