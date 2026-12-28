package defpackage;

import android.util.Log;
import java.util.Map;
public final class mra {
    public final hja a;
    public final fia b;
    public final eia c;
    public final tme d;
    public final o93 e;
    public final ww8 f;
    public final hz2 g;
    public uha h;
    public boolean i;
    public boolean j;
    public String k;

    public mra(hja hjaVar, fia fiaVar, eia eiaVar, tme tmeVar, o93 o93Var, ww8 ww8Var, hz2 hz2Var) {
        hjaVar.getClass();
        fiaVar.getClass();
        eiaVar.getClass();
        tmeVar.getClass();
        o93Var.getClass();
        ww8Var.getClass();
        hz2Var.getClass();
        this.a = hjaVar;
        this.b = fiaVar;
        this.c = eiaVar;
        this.d = tmeVar;
        this.e = o93Var;
        this.f = ww8Var;
        this.g = hz2Var;
        this.k = "";
        atg.b(bfh.a(hz2Var), new ira(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        atg.b(bfh.a(this.g), new ira(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        uha uhaVar = this.h;
        if (uhaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (uhaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(uhaVar) && !c(uhaVar)) {
                return;
            }
            atg.b(bfh.a(this.g), new zn4(this, uhaVar, null, (byte) 1));
        } else {
            uy5.f("localSessionData");
            throw null;
        }
    }

    public final boolean c(uha uhaVar) {
        Map map = uhaVar.c;
        boolean z = true;
        ww8 ww8Var = this.f;
        if (map != null) {
            ww8Var.getClass();
            uw8 uw8Var = (uw8) map.get(ww8Var.a());
            if (uw8Var != null && uw8Var.a == ww8Var.c && uy5.a(uw8Var.b, (String) ww8Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + ww8Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + ww8Var.a());
        return true;
    }

    public final boolean d(defpackage.uha r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mra.d(uha):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.jra r7, defpackage.uy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mra.e(java.lang.String, jra, uy2):java.lang.Object");
    }
}
