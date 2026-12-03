package defpackage;

import android.util.Log;
import java.util.Map;
public final class npa {
    public final oga a;
    public final mfa b;
    public final lfa c;
    public final oxb d;
    public final o93 e;
    public final st8 f;
    public final kz2 g;
    public bfa h;
    public boolean i;
    public boolean j;
    public String k;

    public npa(oga ogaVar, mfa mfaVar, lfa lfaVar, oxb oxbVar, o93 o93Var, st8 st8Var, kz2 kz2Var) {
        ogaVar.getClass();
        mfaVar.getClass();
        lfaVar.getClass();
        oxbVar.getClass();
        o93Var.getClass();
        st8Var.getClass();
        kz2Var.getClass();
        this.a = ogaVar;
        this.b = mfaVar;
        this.c = lfaVar;
        this.d = oxbVar;
        this.e = o93Var;
        this.f = st8Var;
        this.g = kz2Var;
        this.k = "";
        j1e.b(hle.a(kz2Var), new jpa(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        j1e.b(hle.a(this.g), new jpa(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        bfa bfaVar = this.h;
        if (bfaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (bfaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(bfaVar) && !c(bfaVar)) {
                return;
            }
            j1e.b(hle.a(this.g), new zl4(this, bfaVar, null, (byte) 1));
        } else {
            qv5.e("localSessionData");
            throw null;
        }
    }

    public final boolean c(bfa bfaVar) {
        Map map = bfaVar.c;
        boolean z = true;
        st8 st8Var = this.f;
        if (map != null) {
            st8Var.getClass();
            qt8 qt8Var = (qt8) map.get(st8Var.a());
            if (qt8Var != null && qt8Var.a == st8Var.c && qv5.a(qt8Var.b, (String) st8Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + st8Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + st8Var.a());
        return true;
    }

    public final boolean d(defpackage.bfa r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.npa.d(bfa):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.kpa r7, defpackage.xy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.npa.e(java.lang.String, kpa, xy2):java.lang.Object");
    }
}
