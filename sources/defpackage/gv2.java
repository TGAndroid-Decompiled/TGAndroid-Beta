package defpackage;

import android.app.Activity;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class gv2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public gv2(gk3 gk3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = gk3Var;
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
                wv2 wv2Var = (wv2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (g11.a) {
                    ed4.b("sync contacts by alert");
                }
                wv2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                return;
            case 1:
                gk3 gk3Var = (gk3) obj2;
                Activity activity = (Activity) obj;
                if (gk3Var.getParentActivity() != null) {
                    gk3Var.v2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        gk3Var.B0 = true;
                        if (z && ur7.F0(activity)) {
                            e0f.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new t62(new ux1(gk3Var, activity, (byte) 13), (byte) 3));
                            return;
                        } else if (z2 && gk3Var.W1 && gk3Var.getUserConfig().V && activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                            id idVar = jj.v(activity, new ch3(gk3Var, (byte) 0)).a;
                            gk3Var.V1 = idVar;
                            gk3Var.showDialog(idVar);
                            return;
                        } else if (z3 && activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            if (activity instanceof ug0) {
                                id x = ((ug0) activity).x(2131624121, xd6.M0(2131747018, null));
                                gk3Var.V1 = x;
                                gk3Var.showDialog(x);
                                return;
                            }
                            return;
                        } else {
                            gk3Var.B2(true);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                c cVar = (c) obj2;
                ggc ggcVar = (ggc) obj;
                c.S("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                if (cVar.c.f(tL_walletState.public_key)) {
                    c.S("getSecretPhrase: device has secured phrase, requesting");
                    l55 l55Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    j52 j52Var = new j52(cVar, ggcVar, z, (byte) 2);
                    if (bArr == null) {
                        p = "";
                    } else {
                        l55Var.getClass();
                        p = l55.p(bArr);
                    }
                    l55.i.execute(new bf2(l55Var, l55Var.l(), p, true, (ngc) j52Var));
                    return;
                } else if (!tL_walletState.backup_enabled) {
                    c.m("getSecretPhrase: no server backup!");
                    ggcVar.a(null, "NO_LOCAL_BACKUP");
                    return;
                } else {
                    c.S("getSecretPhrase: exportSecretPhrase through password request");
                    int i = cVar.a;
                    sb sbVar = new sb((byte) 5);
                    qo0 qo0Var = new qo0(cVar, ggcVar, (byte) 2);
                    if (!z) {
                        y35Var = null;
                    } else {
                        y35Var = new y35(cVar, ggcVar);
                    }
                    n48.a(i, sbVar, null, null, null, qo0Var, this.c, this.d, new o34((qm4) null, y35Var));
                    return;
                }
        }
    }

    public gv2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
