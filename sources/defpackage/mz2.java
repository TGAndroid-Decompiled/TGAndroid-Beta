package defpackage;

import android.app.Activity;
import java.util.HashMap;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class mz2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public mz2(zp3 zp3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = zp3Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.f = activity;
    }

    @Override
    public final void run() {
        ud5 ud5Var;
        String p;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                b03 b03Var = (b03) obj2;
                HashMap hashMap = (HashMap) obj;
                if (a41.a) {
                    mk4.b("sync contacts by alert");
                }
                b03Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                return;
            case 1:
                zp3 zp3Var = (zp3) obj2;
                Activity activity = (Activity) obj;
                if (zp3Var.getParentActivity() != null) {
                    zp3Var.y2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        zp3Var.E0 = true;
                        if (z && n48.A0(activity)) {
                            o3h.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new z92(new pw1(zp3Var, activity, (byte) 16), (byte) 3));
                            return;
                        } else if (z2 && zp3Var.Z1 && zp3Var.getUserConfig().Y && activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                            df dfVar = dl.v(activity, new ym3(zp3Var, (byte) 0)).a;
                            zp3Var.Y1 = dfVar;
                            zp3Var.showDialog(dfVar);
                            return;
                        } else if (z3 && activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            if (activity instanceof mj0) {
                                df x = ((mj0) activity).x(2131624139, qo6.M0(2131746864, null));
                                zp3Var.Y1 = x;
                                zp3Var.showDialog(x);
                                return;
                            }
                            return;
                        } else {
                            zp3Var.J2(true);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                c cVar = (c) obj2;
                jhe jheVar = (jhe) obj;
                c.V("getSecretPhrase: ready!");
                TL_wallet.TL_walletState tL_walletState = (TL_wallet.TL_walletState) cVar.e;
                if (cVar.c.f(tL_walletState.public_key)) {
                    c.V("getSecretPhrase: device has secured phrase, requesting");
                    hf5 hf5Var = cVar.c;
                    byte[] bArr = tL_walletState.public_key;
                    m82 m82Var = new m82(cVar, jheVar, z, (byte) 2);
                    if (bArr == null) {
                        p = "";
                    } else {
                        hf5Var.getClass();
                        p = hf5.p(bArr);
                    }
                    hf5.i.execute(new wi2(hf5Var, hf5Var.l(), p, true, (qhe) m82Var));
                    return;
                } else if (!tL_walletState.backup_enabled) {
                    c.o("getSecretPhrase: no server backup!");
                    jheVar.a(null, "NO_LOCAL_BACKUP");
                    return;
                } else {
                    c.V("getSecretPhrase: exportSecretPhrase through password request");
                    int i = cVar.a;
                    vb vbVar = new vb((byte) 5);
                    kr0 kr0Var = new kr0(cVar, jheVar, (byte) 2);
                    if (!z) {
                        ud5Var = null;
                    } else {
                        ud5Var = new ud5(cVar, jheVar);
                    }
                    zh8.a(i, vbVar, null, null, null, kr0Var, this.c, this.d, new x94((lb5) null, ud5Var));
                    return;
                }
        }
    }

    public mz2(Object obj, Object obj2, boolean z, boolean z2, boolean z3, byte b) {
        this.a = b;
        this.e = obj;
        this.f = obj2;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }
}
