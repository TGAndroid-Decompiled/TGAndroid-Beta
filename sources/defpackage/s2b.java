package defpackage;

import android.util.Log;
import java.util.Map;
public final class s2b {
    public final yta a;
    public final vsa b;
    public final usa c;
    public final ncc d;
    public final tc3 e;
    public final p59 f;
    public final k23 g;
    public ksa h;
    public boolean i;
    public boolean j;
    public String k;

    public s2b(yta ytaVar, vsa vsaVar, usa usaVar, ncc nccVar, tc3 tc3Var, p59 p59Var, k23 k23Var) {
        ytaVar.getClass();
        vsaVar.getClass();
        usaVar.getClass();
        nccVar.getClass();
        tc3Var.getClass();
        p59Var.getClass();
        k23Var.getClass();
        this.a = ytaVar;
        this.b = vsaVar;
        this.c = usaVar;
        this.d = nccVar;
        this.e = tc3Var;
        this.f = p59Var;
        this.g = k23Var;
        this.k = "";
        bje.b(v3f.a(k23Var), new o2b(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        bje.b(v3f.a(this.g), new o2b(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        ksa ksaVar = this.h;
        if (ksaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (ksaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(ksaVar) && !c(ksaVar)) {
                return;
            }
            bje.b(v3f.a(this.g), new ds4(this, ksaVar, null, (byte) 1));
        } else {
            q46.e("localSessionData");
            throw null;
        }
    }

    public final boolean c(ksa ksaVar) {
        Map map = ksaVar.c;
        boolean z = true;
        p59 p59Var = this.f;
        if (map != null) {
            p59Var.getClass();
            n59 n59Var = (n59) map.get(p59Var.a());
            if (n59Var != null && n59Var.a == p59Var.c && q46.a(n59Var.b, (String) p59Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + p59Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + p59Var.a());
        return true;
    }

    public final boolean d(defpackage.ksa r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s2b.d(ksa):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.p2b r7, defpackage.x13 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s2b.e(java.lang.String, p2b, x13):java.lang.Object");
    }
}
