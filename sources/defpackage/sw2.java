package defpackage;

import android.app.Activity;
import java.util.HashMap;
import org.telegram.ui.Wallet.c;
public final class sw2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public sw2(zm3 zm3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = zm3Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.f = activity;
    }

    @Override
    public final void run() {
        q95 q95Var;
        String p;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                hx2 hx2Var = (hx2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (y21.a) {
                    tg4.b("sync contacts by alert");
                }
                hx2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                return;
            case 1:
                zm3 zm3Var = (zm3) obj2;
                Activity activity = (Activity) obj;
                if (zm3Var.getParentActivity() != null) {
                    zm3Var.y2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        zm3Var.E0 = true;
                        if (z && ix7.A0(activity)) {
                            nuh.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new z72(new av1(zm3Var, activity, (byte) 16), (byte) 3));
                            return;
                        } else if (z2 && zm3Var.Z1 && zm3Var.getUserConfig().Y && activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                            ze zeVar = qk.v(activity, new ak3(zm3Var, (byte) 0)).a;
                            zm3Var.Y1 = zeVar;
                            zm3Var.showDialog(zeVar);
                            return;
                        } else if (z3 && activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            if (activity instanceof ti0) {
                                ze x = ((ti0) activity).x(2131624139, ki6.M0(2131746864, null));
                                zm3Var.Y1 = x;
                                zm3Var.showDialog(x);
                                return;
                            }
                            return;
                        } else {
                            zm3Var.J2(true);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                c cVar = (c) obj2;
                w7f w7fVar = (w7f) obj;
                c.V("getSecretPhrase: ready!");
                b2d b2dVar = (b2d) cVar.e;
                if (cVar.c.f(b2dVar.public_key)) {
                    c.V("getSecretPhrase: device has secured phrase, requesting");
                    db5 db5Var = cVar.c;
                    byte[] bArr = b2dVar.public_key;
                    m62 m62Var = new m62(cVar, w7fVar, z, (byte) 2);
                    if (bArr == null) {
                        p = "";
                    } else {
                        db5Var.getClass();
                        p = db5.p(bArr);
                    }
                    db5.i.execute(new kg2(db5Var, db5Var.l(), p, true, (d8f) m62Var));
                    return;
                } else if (!b2dVar.backup_enabled) {
                    c.o("getSecretPhrase: no server backup!");
                    w7fVar.a(null, "NO_LOCAL_BACKUP");
                    return;
                } else {
                    c.V("getSecretPhrase: exportSecretPhrase through password request");
                    int i = cVar.a;
                    tb tbVar = new tb((byte) 5);
                    mq0 mq0Var = new mq0(cVar, w7fVar, (byte) 2);
                    if (!z) {
                        q95Var = null;
                    } else {
                        q95Var = new q95(cVar, w7fVar);
                    }
                    ba8.a(i, tbVar, null, null, null, mq0Var, this.c, this.d, new h64((r45) null, q95Var));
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
