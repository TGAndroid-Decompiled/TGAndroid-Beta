package defpackage;

import android.util.Log;
import java.util.Map;
public final class rna {
    public final uea a;
    public final sda b;
    public final rda c;
    public final pvb d;
    public final a83 e;
    public final yr8 f;
    public final xx2 g;
    public hda h;
    public boolean i;
    public boolean j;
    public String k;

    public rna(uea ueaVar, sda sdaVar, rda rdaVar, pvb pvbVar, a83 a83Var, yr8 yr8Var, xx2 xx2Var) {
        ueaVar.getClass();
        sdaVar.getClass();
        rdaVar.getClass();
        pvbVar.getClass();
        a83Var.getClass();
        yr8Var.getClass();
        xx2Var.getClass();
        this.a = ueaVar;
        this.b = sdaVar;
        this.c = rdaVar;
        this.d = pvbVar;
        this.e = a83Var;
        this.f = yr8Var;
        this.g = xx2Var;
        this.k = "";
        czd.b(yie.a(xx2Var), new nna(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        czd.b(yie.a(this.g), new nna(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        hda hdaVar = this.h;
        if (hdaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (hdaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(hdaVar) && !c(hdaVar)) {
                return;
            }
            czd.b(yie.a(this.g), new ik4(this, hdaVar, null, (byte) 1));
        } else {
            xt5.e("localSessionData");
            throw null;
        }
    }

    public final boolean c(hda hdaVar) {
        Map map = hdaVar.c;
        boolean z = true;
        yr8 yr8Var = this.f;
        if (map != null) {
            yr8Var.getClass();
            wr8 wr8Var = (wr8) map.get(yr8Var.a());
            if (wr8Var != null && wr8Var.a == yr8Var.c && xt5.a(wr8Var.b, (String) yr8Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + yr8Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + yr8Var.a());
        return true;
    }

    public final boolean d(defpackage.hda r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rna.d(hda):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.ona r7, defpackage.kx2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rna.e(java.lang.String, ona, kx2):java.lang.Object");
    }
}
