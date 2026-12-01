package defpackage;

import android.util.Log;
import java.util.Map;
public final class uoa {
    public final vfa a;
    public final tea b;
    public final sea c;
    public final rwb d;
    public final u83 e;
    public final zs8 f;
    public final qy2 g;
    public iea h;
    public boolean i;
    public boolean j;
    public String k;

    public uoa(vfa vfaVar, tea teaVar, sea seaVar, rwb rwbVar, u83 u83Var, zs8 zs8Var, qy2 qy2Var) {
        vfaVar.getClass();
        teaVar.getClass();
        seaVar.getClass();
        rwbVar.getClass();
        u83Var.getClass();
        zs8Var.getClass();
        qy2Var.getClass();
        this.a = vfaVar;
        this.b = teaVar;
        this.c = seaVar;
        this.d = rwbVar;
        this.e = u83Var;
        this.f = zs8Var;
        this.g = qy2Var;
        this.k = "";
        g0e.b(fke.a(qy2Var), new qoa(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        g0e.b(fke.a(this.g), new qoa(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        iea ieaVar = this.h;
        if (ieaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (ieaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(ieaVar) && !c(ieaVar)) {
                return;
            }
            g0e.b(fke.a(this.g), new el4(this, ieaVar, null, (byte) 1));
        } else {
            uu5.e("localSessionData");
            throw null;
        }
    }

    public final boolean c(iea ieaVar) {
        Map map = ieaVar.c;
        boolean z = true;
        zs8 zs8Var = this.f;
        if (map != null) {
            zs8Var.getClass();
            xs8 xs8Var = (xs8) map.get(zs8Var.a());
            if (xs8Var != null && xs8Var.a == zs8Var.c && uu5.a(xs8Var.b, (String) zs8Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + zs8Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + zs8Var.a());
        return true;
    }

    public final boolean d(defpackage.iea r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uoa.d(iea):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.roa r7, defpackage.dy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uoa.e(java.lang.String, roa, dy2):java.lang.Object");
    }
}
