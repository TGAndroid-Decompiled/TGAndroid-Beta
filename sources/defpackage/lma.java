package defpackage;

import android.util.Log;
import java.util.Map;
public final class lma {
    public final rea a;
    public final rda b;
    public final qda c;
    public final qye d;
    public final a83 e;
    public final nt8 f;
    public final ux2 g;
    public gda h;
    public boolean i;
    public boolean j;
    public String k;

    public lma(rea reaVar, rda rdaVar, qda qdaVar, qye qyeVar, a83 a83Var, nt8 nt8Var, ux2 ux2Var) {
        reaVar.getClass();
        rdaVar.getClass();
        qdaVar.getClass();
        qyeVar.getClass();
        a83Var.getClass();
        nt8Var.getClass();
        ux2Var.getClass();
        this.a = reaVar;
        this.b = rdaVar;
        this.c = qdaVar;
        this.d = qyeVar;
        this.e = a83Var;
        this.f = nt8Var;
        this.g = ux2Var;
        this.k = "";
        w4h.b(arh.a(ux2Var), new hma(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        w4h.b(arh.a(this.g), new hma(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        gda gdaVar = this.h;
        if (gdaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (gdaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(gdaVar) && !c(gdaVar)) {
                return;
            }
            w4h.b(arh.a(this.g), new nl4(this, gdaVar, null, (byte) 1));
        } else {
            lv5.f("localSessionData");
            throw null;
        }
    }

    public final boolean c(gda gdaVar) {
        Map map = gdaVar.c;
        boolean z = true;
        nt8 nt8Var = this.f;
        if (map != null) {
            nt8Var.getClass();
            lt8 lt8Var = (lt8) map.get(nt8Var.a());
            if (lt8Var != null && lt8Var.a == nt8Var.c && lv5.a(lt8Var.b, (String) nt8Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + nt8Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + nt8Var.a());
        return true;
    }

    public final boolean d(defpackage.gda r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lma.d(gda):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.ima r7, defpackage.hx2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lma.e(java.lang.String, ima, hx2):java.lang.Object");
    }
}
