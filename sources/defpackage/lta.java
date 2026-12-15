package defpackage;

import android.util.Log;
import java.util.Map;
public final class lta {
    public final kka a;
    public final hja b;
    public final gja c;
    public final d2c d;
    public final ja3 e;
    public final ix8 f;
    public final d03 g;
    public wia h;
    public boolean i;
    public boolean j;
    public String k;

    public lta(kka kkaVar, hja hjaVar, gja gjaVar, d2c d2cVar, ja3 ja3Var, ix8 ix8Var, d03 d03Var) {
        kkaVar.getClass();
        hjaVar.getClass();
        gjaVar.getClass();
        d2cVar.getClass();
        ja3Var.getClass();
        ix8Var.getClass();
        d03Var.getClass();
        this.a = kkaVar;
        this.b = hjaVar;
        this.c = gjaVar;
        this.d = d2cVar;
        this.e = ja3Var;
        this.f = ix8Var;
        this.g = d03Var;
        this.k = "";
        w5e.b(zpe.a(d03Var), new hta(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        w5e.b(zpe.a(this.g), new hta(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        wia wiaVar = this.h;
        if (wiaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (wiaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(wiaVar) && !c(wiaVar)) {
                return;
            }
            w5e.b(zpe.a(this.g), new fn4(this, wiaVar, null, (byte) 1));
        } else {
            gy5.e("localSessionData");
            throw null;
        }
    }

    public final boolean c(wia wiaVar) {
        Map map = wiaVar.c;
        boolean z = true;
        ix8 ix8Var = this.f;
        if (map != null) {
            ix8Var.getClass();
            gx8 gx8Var = (gx8) map.get(ix8Var.a());
            if (gx8Var != null && gx8Var.a == ix8Var.c && gy5.a(gx8Var.b, (String) ix8Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + ix8Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + ix8Var.a());
        return true;
    }

    public final boolean d(defpackage.wia r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lta.d(wia):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.ita r7, defpackage.qz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lta.e(java.lang.String, ita, qz2):java.lang.Object");
    }
}
