package defpackage;

import android.util.Log;
import java.util.Map;
public final class k2b {
    public final rta a;
    public final nsa b;
    public final msa c;
    public final rvd d;
    public final lc3 e;
    public final k59 f;
    public final c23 g;
    public csa h;
    public boolean i;
    public boolean j;
    public String k;

    public k2b(rta rtaVar, nsa nsaVar, msa msaVar, rvd rvdVar, lc3 lc3Var, k59 k59Var, c23 c23Var) {
        rtaVar.getClass();
        nsaVar.getClass();
        msaVar.getClass();
        rvdVar.getClass();
        lc3Var.getClass();
        k59Var.getClass();
        c23Var.getClass();
        this.a = rtaVar;
        this.b = nsaVar;
        this.c = msaVar;
        this.d = rvdVar;
        this.e = lc3Var;
        this.f = k59Var;
        this.g = c23Var;
        this.k = "";
        i2g.b(fng.a(c23Var), new g2b(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        i2g.b(fng.a(this.g), new g2b(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        csa csaVar = this.h;
        if (csaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (csaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(csaVar) && !c(csaVar)) {
                return;
            }
            i2g.b(fng.a(this.g), new ur4(this, csaVar, null, (byte) 1));
        } else {
            i46.f("localSessionData");
            throw null;
        }
    }

    public final boolean c(csa csaVar) {
        Map map = csaVar.c;
        boolean z = true;
        k59 k59Var = this.f;
        if (map != null) {
            k59Var.getClass();
            i59 i59Var = (i59) map.get(k59Var.a());
            if (i59Var != null && i59Var.a == k59Var.c && i46.a(i59Var.b, (String) k59Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + k59Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + k59Var.a());
        return true;
    }

    public final boolean d(defpackage.csa r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k2b.d(csa):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.h2b r7, defpackage.p13 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k2b.e(java.lang.String, h2b, p13):java.lang.Object");
    }
}
