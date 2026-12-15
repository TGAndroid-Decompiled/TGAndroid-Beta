package defpackage;

import android.util.Log;
import java.util.Map;
public final class ita {
    public final hka a;
    public final eja b;
    public final dja c;
    public final z1c d;
    public final ja3 e;
    public final fx8 f;
    public final d03 g;
    public tia h;
    public boolean i;
    public boolean j;
    public String k;

    public ita(hka hkaVar, eja ejaVar, dja djaVar, z1c z1cVar, ja3 ja3Var, fx8 fx8Var, d03 d03Var) {
        hkaVar.getClass();
        ejaVar.getClass();
        djaVar.getClass();
        z1cVar.getClass();
        ja3Var.getClass();
        fx8Var.getClass();
        d03Var.getClass();
        this.a = hkaVar;
        this.b = ejaVar;
        this.c = djaVar;
        this.d = z1cVar;
        this.e = ja3Var;
        this.f = fx8Var;
        this.g = d03Var;
        this.k = "";
        s5e.b(vpe.a(d03Var), new eta(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        s5e.b(vpe.a(this.g), new eta(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        tia tiaVar = this.h;
        if (tiaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (tiaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(tiaVar) && !c(tiaVar)) {
                return;
            }
            s5e.b(vpe.a(this.g), new en4(this, tiaVar, null, (byte) 1));
        } else {
            dy5.e("localSessionData");
            throw null;
        }
    }

    public final boolean c(tia tiaVar) {
        Map map = tiaVar.c;
        boolean z = true;
        fx8 fx8Var = this.f;
        if (map != null) {
            fx8Var.getClass();
            dx8 dx8Var = (dx8) map.get(fx8Var.a());
            if (dx8Var != null && dx8Var.a == fx8Var.c && dy5.a(dx8Var.b, (String) fx8Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + fx8Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + fx8Var.a());
        return true;
    }

    public final boolean d(defpackage.tia r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ita.d(tia):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.fta r7, defpackage.qz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ita.e(java.lang.String, fta, qz2):java.lang.Object");
    }
}
