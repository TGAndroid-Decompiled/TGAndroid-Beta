package defpackage;

import android.util.Log;
import java.util.Map;
public final class jta {
    public final ika a;
    public final fja b;
    public final eja c;
    public final b2c d;
    public final ja3 e;
    public final gx8 f;
    public final d03 g;
    public uia h;
    public boolean i;
    public boolean j;
    public String k;

    public jta(ika ikaVar, fja fjaVar, eja ejaVar, b2c b2cVar, ja3 ja3Var, gx8 gx8Var, d03 d03Var) {
        ikaVar.getClass();
        fjaVar.getClass();
        ejaVar.getClass();
        b2cVar.getClass();
        ja3Var.getClass();
        gx8Var.getClass();
        d03Var.getClass();
        this.a = ikaVar;
        this.b = fjaVar;
        this.c = ejaVar;
        this.d = b2cVar;
        this.e = ja3Var;
        this.f = gx8Var;
        this.g = d03Var;
        this.k = "";
        u5e.b(xpe.a(d03Var), new fta(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        u5e.b(xpe.a(this.g), new fta(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        uia uiaVar = this.h;
        if (uiaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (uiaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(uiaVar) && !c(uiaVar)) {
                return;
            }
            u5e.b(xpe.a(this.g), new fn4(this, uiaVar, null, (byte) 1));
        } else {
            ey5.e("localSessionData");
            throw null;
        }
    }

    public final boolean c(uia uiaVar) {
        Map map = uiaVar.c;
        boolean z = true;
        gx8 gx8Var = this.f;
        if (map != null) {
            gx8Var.getClass();
            ex8 ex8Var = (ex8) map.get(gx8Var.a());
            if (ex8Var != null && ex8Var.a == gx8Var.c && ey5.a(ex8Var.b, (String) gx8Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + gx8Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + gx8Var.a());
        return true;
    }

    public final boolean d(defpackage.uia r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jta.d(uia):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.gta r7, defpackage.qz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jta.e(java.lang.String, gta, qz2):java.lang.Object");
    }
}
