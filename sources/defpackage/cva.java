package defpackage;

import android.util.Log;
import java.util.Map;
public final class cva {
    public final hma a;
    public final dla b;
    public final cla c;
    public final q4c d;
    public final ea3 e;
    public final xy8 f;
    public final a03 g;
    public ska h;
    public boolean i;
    public boolean j;
    public String k;

    public cva(hma hmaVar, dla dlaVar, cla claVar, q4c q4cVar, ea3 ea3Var, xy8 xy8Var, a03 a03Var) {
        hmaVar.getClass();
        dlaVar.getClass();
        claVar.getClass();
        q4cVar.getClass();
        ea3Var.getClass();
        xy8Var.getClass();
        a03Var.getClass();
        this.a = hmaVar;
        this.b = dlaVar;
        this.c = claVar;
        this.d = q4cVar;
        this.e = ea3Var;
        this.f = xy8Var;
        this.g = a03Var;
        this.k = "";
        y8e.b(use.a(a03Var), new yua(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        y8e.b(use.a(this.g), new yua(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        ska skaVar = this.h;
        if (skaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (skaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(skaVar) && !c(skaVar)) {
                return;
            }
            y8e.b(use.a(this.g), new zm4(this, skaVar, null, (byte) 1));
        } else {
            ry5.e("localSessionData");
            throw null;
        }
    }

    public final boolean c(ska skaVar) {
        Map map = skaVar.c;
        boolean z = true;
        xy8 xy8Var = this.f;
        if (map != null) {
            xy8Var.getClass();
            vy8 vy8Var = (vy8) map.get(xy8Var.a());
            if (vy8Var != null && vy8Var.a == xy8Var.c && ry5.a(vy8Var.b, (String) xy8Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + xy8Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + xy8Var.a());
        return true;
    }

    public final boolean d(defpackage.ska r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cva.d(ska):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.zua r7, defpackage.nz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cva.e(java.lang.String, zua, nz2):java.lang.Object");
    }
}
