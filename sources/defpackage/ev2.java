package defpackage;

import android.app.Activity;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class ev2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public ev2(dk3 dk3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = dk3Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.f = activity;
    }

    @Override
    public final void run() {
        d35 d35Var;
        String p;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                uv2 uv2Var = (uv2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (g11.a) {
                    yc4.b("sync contacts by alert");
                }
                uv2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                return;
            case 1:
                dk3 dk3Var = (dk3) obj2;
                Activity activity = (Activity) obj;
                if (dk3Var.getParentActivity() != null) {
                    dk3Var.v2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        dk3Var.B0 = true;
                        if (z && nq7.F0(activity)) {
                            kye.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new s62(new ux1(dk3Var, activity, (byte) 13), (byte) 3));
                            return;
                        } else if (z2 && dk3Var.W1 && dk3Var.getUserConfig().V && activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                            hd hdVar = ij.v(activity, new zg3(dk3Var, (byte) 0)).a;
                            dk3Var.V1 = hdVar;
                            dk3Var.showDialog(hdVar);
                            return;
                        } else if (z3 && activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            if (activity instanceof ug0) {
                                hd x = ((ug0) activity).x(2131624121, sc6.M0(2131747018, null));
                                dk3Var.V1 = x;
                                dk3Var.showDialog(x);
                                return;
                            }
                            return;
                        } else {
                            dk3Var.B2(true);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                c cVar = (c) obj2;
                zec zecVar = (zec) obj;
                c.P("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                if (cVar.c.f(tL_walletState.public_key)) {
                    c.P("getSecretPhrase: device has secured phrase, requesting");
                    h45 h45Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    k52 k52Var = new k52(cVar, zecVar, z, (byte) 2);
                    if (bArr == null) {
                        p = "";
                    } else {
                        h45Var.getClass();
                        p = h45.p(bArr);
                    }
                    h45.i.execute(new af2(h45Var, h45Var.l(), p, true, (gfc) k52Var));
                    return;
                } else if (!tL_walletState.backup_enabled) {
                    c.m("getSecretPhrase: no server backup!");
                    zecVar.a(null, "NO_LOCAL_BACKUP");
                    return;
                } else {
                    c.P("getSecretPhrase: exportSecretPhrase through password request");
                    int i = cVar.a;
                    rb rbVar = new rb((byte) 5);
                    qo0 qo0Var = new qo0(cVar, zecVar, (byte) 2);
                    if (!z) {
                        d35Var = null;
                    } else {
                        d35Var = new d35(cVar, zecVar);
                    }
                    g38.a(i, rbVar, null, null, null, qo0Var, this.c, this.d, new l34((lm4) null, d35Var));
                    return;
                }
        }
    }

    public ev2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
