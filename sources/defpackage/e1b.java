package defpackage;

import android.util.Log;
import java.util.Map;
public final class e1b {
    public final gsa a;
    public final era b;
    public final dra c;
    public final lac d;
    public final pb3 e;
    public final b49 f;
    public final i13 g;
    public tqa h;
    public boolean i;
    public boolean j;
    public String k;

    public e1b(gsa gsaVar, era eraVar, dra draVar, lac lacVar, pb3 pb3Var, b49 b49Var, i13 i13Var) {
        gsaVar.getClass();
        eraVar.getClass();
        draVar.getClass();
        lacVar.getClass();
        pb3Var.getClass();
        b49Var.getClass();
        i13Var.getClass();
        this.a = gsaVar;
        this.b = eraVar;
        this.c = draVar;
        this.d = lacVar;
        this.e = pb3Var;
        this.f = b49Var;
        this.g = i13Var;
        this.k = "";
        lge.b(h1f.a(i13Var), new a1b(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        lge.b(h1f.a(this.g), new a1b(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        tqa tqaVar = this.h;
        if (tqaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (tqaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(tqaVar) && !c(tqaVar)) {
                return;
            }
            lge.b(h1f.a(this.g), new wq4(this, tqaVar, null, (byte) 1));
        } else {
            j36.e("localSessionData");
            throw null;
        }
    }

    public final boolean c(tqa tqaVar) {
        Map map = tqaVar.c;
        boolean z = true;
        b49 b49Var = this.f;
        if (map != null) {
            b49Var.getClass();
            z39 z39Var = (z39) map.get(b49Var.a());
            if (z39Var != null && z39Var.a == b49Var.c && j36.a(z39Var.b, (String) b49Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + b49Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + b49Var.a());
        return true;
    }

    public final boolean d(defpackage.tqa r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e1b.d(tqa):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.b1b r7, defpackage.v03 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e1b.e(java.lang.String, b1b, v03):java.lang.Object");
    }
}
