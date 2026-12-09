package defpackage;

import android.util.Log;
import java.util.Map;
public final class dsa {
    public final bja a;
    public final zha b;
    public final yha c;
    public final g0c d;
    public final x93 e;
    public final mw8 f;
    public final tz2 g;
    public oha h;
    public boolean i;
    public boolean j;
    public String k;

    public dsa(bja bjaVar, zha zhaVar, yha yhaVar, g0c g0cVar, x93 x93Var, mw8 mw8Var, tz2 tz2Var) {
        bjaVar.getClass();
        zhaVar.getClass();
        yhaVar.getClass();
        g0cVar.getClass();
        x93Var.getClass();
        mw8Var.getClass();
        tz2Var.getClass();
        this.a = bjaVar;
        this.b = zhaVar;
        this.c = yhaVar;
        this.d = g0cVar;
        this.e = x93Var;
        this.f = mw8Var;
        this.g = tz2Var;
        this.k = "";
        x3e.b(vne.a(tz2Var), new zra(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        x3e.b(vne.a(this.g), new zra(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        oha ohaVar = this.h;
        if (ohaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (ohaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(ohaVar) && !c(ohaVar)) {
                return;
            }
            x3e.b(vne.a(this.g), new om4(this, ohaVar, null, (byte) 1));
        } else {
            hx5.e("localSessionData");
            throw null;
        }
    }

    public final boolean c(oha ohaVar) {
        Map map = ohaVar.c;
        boolean z = true;
        mw8 mw8Var = this.f;
        if (map != null) {
            mw8Var.getClass();
            kw8 kw8Var = (kw8) map.get(mw8Var.a());
            if (kw8Var != null && kw8Var.a == mw8Var.c && hx5.a(kw8Var.b, (String) mw8Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + mw8Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + mw8Var.a());
        return true;
    }

    public final boolean d(defpackage.oha r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dsa.d(oha):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.asa r7, defpackage.gz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dsa.e(java.lang.String, asa, gz2):java.lang.Object");
    }
}
