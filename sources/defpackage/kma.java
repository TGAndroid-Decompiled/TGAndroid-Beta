package defpackage;

import android.util.Log;
import java.util.Map;
public final class kma {
    public final oda a;
    public final mca b;
    public final lca c;
    public final iub d;
    public final x73 e;
    public final qq8 f;
    public final vx2 g;
    public bca h;
    public boolean i;
    public boolean j;
    public String k;

    public kma(oda odaVar, mca mcaVar, lca lcaVar, iub iubVar, x73 x73Var, qq8 qq8Var, vx2 vx2Var) {
        odaVar.getClass();
        mcaVar.getClass();
        lcaVar.getClass();
        iubVar.getClass();
        x73Var.getClass();
        qq8Var.getClass();
        vx2Var.getClass();
        this.a = odaVar;
        this.b = mcaVar;
        this.c = lcaVar;
        this.d = iubVar;
        this.e = x73Var;
        this.f = qq8Var;
        this.g = vx2Var;
        this.k = "";
        cxd.b(uge.a(vx2Var), new gma(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        cxd.b(uge.a(this.g), new gma(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        bca bcaVar = this.h;
        if (bcaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (bcaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(bcaVar) && !c(bcaVar)) {
                return;
            }
            cxd.b(uge.a(this.g), new ck4(this, bcaVar, null, (byte) 1));
        } else {
            us5.e("localSessionData");
            throw null;
        }
    }

    public final boolean c(bca bcaVar) {
        Map map = bcaVar.c;
        boolean z = true;
        qq8 qq8Var = this.f;
        if (map != null) {
            qq8Var.getClass();
            oq8 oq8Var = (oq8) map.get(qq8Var.a());
            if (oq8Var != null && oq8Var.a == qq8Var.c && us5.a(oq8Var.b, (String) qq8Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + qq8Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + qq8Var.a());
        return true;
    }

    public final boolean d(defpackage.bca r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kma.d(bca):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.hma r7, defpackage.ix2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kma.e(java.lang.String, hma, ix2):java.lang.Object");
    }
}
