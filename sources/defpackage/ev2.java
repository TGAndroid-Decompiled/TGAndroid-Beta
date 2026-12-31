package defpackage;

import android.app.Activity;
import java.util.HashMap;
import org.telegram.ui.Wallet.c;
public final class ev2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Object e;
    public final Object f;

    public ev2(jl3 jl3Var, boolean z, boolean z2, boolean z3, Activity activity) {
        this.a = (byte) 1;
        this.e = jl3Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.f = activity;
    }

    @Override
    public final void run() {
        x65 x65Var;
        String p;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                uv2 uv2Var = (uv2) obj2;
                HashMap hashMap = (HashMap) obj;
                if (n21.a) {
                    qe4.b("sync contacts by alert");
                }
                uv2Var.F(hashMap, true, this.b, this.c, false, false, this.d);
                return;
            case 1:
                jl3 jl3Var = (jl3) obj2;
                Activity activity = (Activity) obj;
                if (jl3Var.getParentActivity() != null) {
                    jl3Var.y2 = false;
                    boolean z2 = this.c;
                    boolean z3 = this.d;
                    if (z || z2 || z3) {
                        jl3Var.E0 = true;
                        if (z && gu7.z0(activity)) {
                            l6i.e(new String[]{"android.permission.POST_NOTIFICATIONS"}, new v62(new mw1(jl3Var, activity, (byte) 15), (byte) 3));
                            return;
                        } else if (z2 && jl3Var.Z1 && jl3Var.getUserConfig().Y && activity.shouldShowRequestPermissionRationale("android.permission.READ_CONTACTS")) {
                            bf bfVar = sk.v(activity, new ki3(jl3Var, (byte) 0)).a;
                            jl3Var.Y1 = bfVar;
                            jl3Var.showDialog(bfVar);
                            return;
                        } else if (z3 && activity.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            if (activity instanceof ni0) {
                                bf x = ((ni0) activity).x(2131624139, rf6.M0(2131746831, null));
                                jl3Var.Y1 = x;
                                jl3Var.showDialog(x);
                                return;
                            }
                            return;
                        } else {
                            jl3Var.J2(true);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                c cVar = (c) obj2;
                rjf rjfVar = (rjf) obj;
                c.V("getSecretPhrase: ready!");
                bcd bcdVar = (bcd) cVar.e;
                if (cVar.c.f(bcdVar.public_key)) {
                    c.V("getSecretPhrase: device has secured phrase, requesting");
                    l85 l85Var = cVar.c;
                    byte[] bArr = bcdVar.public_key;
                    j52 j52Var = new j52(cVar, rjfVar, z, (byte) 2);
                    if (bArr == null) {
                        p = "";
                    } else {
                        l85Var.getClass();
                        p = l85.p(bArr);
                    }
                    l85.i.execute(new ef2(l85Var, l85Var.l(), p, true, (yjf) j52Var));
                    return;
                } else if (!bcdVar.backup_enabled) {
                    c.o("getSecretPhrase: no server backup!");
                    rjfVar.a(null, "NO_LOCAL_BACKUP");
                    return;
                } else {
                    c.V("getSecretPhrase: exportSecretPhrase through password request");
                    int i = cVar.a;
                    vb vbVar = new vb((byte) 5);
                    eq0 eq0Var = new eq0(cVar, rjfVar, (byte) 2);
                    if (!z) {
                        x65Var = null;
                    } else {
                        x65Var = new x65(cVar, rjfVar);
                    }
                    e6i.a(i, vbVar, null, null, null, eq0Var, this.c, this.d, new k44((u65) null, x65Var));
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
