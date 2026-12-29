package defpackage;

import android.util.Log;
import java.util.Map;
public final class fta {
    public final cla a;
    public final zja b;
    public final yja c;
    public final upe d;
    public final p93 e;
    public final ny8 f;
    public final jz2 g;
    public oja h;
    public boolean i;
    public boolean j;
    public String k;

    public fta(cla claVar, zja zjaVar, yja yjaVar, upe upeVar, p93 p93Var, ny8 ny8Var, jz2 jz2Var) {
        claVar.getClass();
        zjaVar.getClass();
        yjaVar.getClass();
        upeVar.getClass();
        p93Var.getClass();
        ny8Var.getClass();
        jz2Var.getClass();
        this.a = claVar;
        this.b = zjaVar;
        this.c = yjaVar;
        this.d = upeVar;
        this.e = p93Var;
        this.f = ny8Var;
        this.g = jz2Var;
        this.k = "";
        uwg.b(pih.a(jz2Var), new bta(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        uwg.b(pih.a(this.g), new bta(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        oja ojaVar = this.h;
        if (ojaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (ojaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(ojaVar) && !c(ojaVar)) {
                return;
            }
            uwg.b(pih.a(this.g), new ao4(this, ojaVar, null, (byte) 1));
        } else {
            vy5.f("localSessionData");
            throw null;
        }
    }

    public final boolean c(oja ojaVar) {
        Map map = ojaVar.c;
        boolean z = true;
        ny8 ny8Var = this.f;
        if (map != null) {
            ny8Var.getClass();
            ly8 ly8Var = (ly8) map.get(ny8Var.a());
            if (ly8Var != null && ly8Var.a == ny8Var.c && vy5.a(ly8Var.b, (String) ny8Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + ny8Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + ny8Var.a());
        return true;
    }

    public final boolean d(defpackage.oja r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fta.d(oja):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.cta r7, defpackage.wy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fta.e(java.lang.String, cta, wy2):java.lang.Object");
    }
}
