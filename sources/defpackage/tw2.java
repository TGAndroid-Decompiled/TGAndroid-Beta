package defpackage;

import android.app.Activity;
import java.util.HashMap;
import org.telegram.ui.Wallet.c;
public final class tw2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public tw2(an3 an3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = an3Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.f = activity;
    }

    @Override
    public final void run() {
        r95 r95Var;
        String p;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                jx2 jx2Var = (jx2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (z21.a) {
                    ug4.b("sync contacts by alert");
                }
                jx2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                return;
            case 1:
                an3 an3Var = (an3) obj2;
                Activity activity = (Activity) obj;
                if (an3Var.getParentActivity() != null) {
                    an3Var.y2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        an3Var.E0 = true;
                        if (z && oy7.A0(activity)) {
                            gyh.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new a82(new ox1(an3Var, activity, (byte) 15), (byte) 3));
                            return;
                        } else if (z2 && an3Var.Z1 && an3Var.getUserConfig().Y && activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                            ze zeVar = qk.v(activity, new bk3(an3Var, (byte) 0)).a;
                            an3Var.Y1 = zeVar;
                            an3Var.showDialog(zeVar);
                            return;
                        } else if (z3 && activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            if (activity instanceof ti0) {
                                ze x = ((ti0) activity).x(2131624139, fj6.M0(2131746831, null));
                                an3Var.Y1 = x;
                                an3Var.showDialog(x);
                                return;
                            }
                            return;
                        } else {
                            an3Var.J2(true);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                c cVar = (c) obj2;
                nbf nbfVar = (nbf) obj;
                c.V("getSecretPhrase: ready!");
                v4d v4dVar = (v4d) cVar.e;
                if (cVar.c.f(v4dVar.public_key)) {
                    c.V("getSecretPhrase: device has secured phrase, requesting");
                    fb5 fb5Var = cVar.c;
                    byte[] bArr = v4dVar.public_key;
                    n62 n62Var = new n62(cVar, nbfVar, z, (byte) 2);
                    if (bArr == null) {
                        p = "";
                    } else {
                        fb5Var.getClass();
                        p = fb5.p(bArr);
                    }
                    fb5.i.execute(new lg2(fb5Var, fb5Var.l(), p, true, (ubf) n62Var));
                    return;
                } else if (!v4dVar.backup_enabled) {
                    c.o("getSecretPhrase: no server backup!");
                    nbfVar.a(null, "NO_LOCAL_BACKUP");
                    return;
                } else {
                    c.V("getSecretPhrase: exportSecretPhrase through password request");
                    int i = cVar.a;
                    tb tbVar = new tb((byte) 5);
                    mq0 mq0Var = new mq0(cVar, nbfVar, (byte) 2);
                    if (!z) {
                        r95Var = null;
                    } else {
                        r95Var = new r95(cVar, nbfVar);
                    }
                    tb8.a(i, tbVar, null, null, null, mq0Var, this.c, this.d, new i64((s45) null, r95Var));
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
