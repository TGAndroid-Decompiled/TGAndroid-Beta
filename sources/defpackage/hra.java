package defpackage;

import android.util.Log;
import java.util.Map;
public final class hra {
    public final gia a;
    public final eha b;
    public final dha c;
    public final mzb d;
    public final s93 e;
    public final hv8 f;
    public final oz2 g;
    public tga h;
    public boolean i;
    public boolean j;
    public String k;

    public hra(gia giaVar, eha ehaVar, dha dhaVar, mzb mzbVar, s93 s93Var, hv8 hv8Var, oz2 oz2Var) {
        giaVar.getClass();
        ehaVar.getClass();
        dhaVar.getClass();
        mzbVar.getClass();
        s93Var.getClass();
        hv8Var.getClass();
        oz2Var.getClass();
        this.a = giaVar;
        this.b = ehaVar;
        this.c = dhaVar;
        this.d = mzbVar;
        this.e = s93Var;
        this.f = hv8Var;
        this.g = oz2Var;
        this.k = "";
        e3e.b(cne.a(oz2Var), new dra(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        e3e.b(cne.a(this.g), new dra(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        tga tgaVar = this.h;
        if (tgaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (tgaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(tgaVar) && !c(tgaVar)) {
                return;
            }
            e3e.b(cne.a(this.g), new km4(this, tgaVar, null, (byte) 1));
        } else {
            dw5.e("localSessionData");
            throw null;
        }
    }

    public final boolean c(tga tgaVar) {
        Map map = tgaVar.c;
        boolean z = true;
        hv8 hv8Var = this.f;
        if (map != null) {
            hv8Var.getClass();
            fv8 fv8Var = (fv8) map.get(hv8Var.a());
            if (fv8Var != null && fv8Var.a == hv8Var.c && dw5.a(fv8Var.b, (String) hv8Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + hv8Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + hv8Var.a());
        return true;
    }

    public final boolean d(defpackage.tga r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hra.d(tga):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.era r7, defpackage.bz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hra.e(java.lang.String, era, bz2):java.lang.Object");
    }
}
