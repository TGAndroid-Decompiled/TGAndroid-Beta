package defpackage;

import android.util.Log;
import java.util.Map;
public final class npa {
    public final oga a;
    public final mfa b;
    public final lfa c;
    public final pxb d;
    public final n93 e;
    public final st8 f;
    public final jz2 g;
    public bfa h;
    public boolean i;
    public boolean j;
    public String k;

    public npa(oga ogaVar, mfa mfaVar, lfa lfaVar, pxb pxbVar, n93 n93Var, st8 st8Var, jz2 jz2Var) {
        ogaVar.getClass();
        mfaVar.getClass();
        lfaVar.getClass();
        pxbVar.getClass();
        n93Var.getClass();
        st8Var.getClass();
        jz2Var.getClass();
        this.a = ogaVar;
        this.b = mfaVar;
        this.c = lfaVar;
        this.d = pxbVar;
        this.e = n93Var;
        this.f = st8Var;
        this.g = jz2Var;
        this.k = "";
        k1e.b(ile.a(jz2Var), new jpa(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        k1e.b(ile.a(this.g), new jpa(this, null, (byte) 1));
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
            k1e.b(ile.a(this.g), new zl4(this, bfaVar, null, (byte) 1));
        } else {
            pv5.e("localSessionData");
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
            if (qt8Var != null && qt8Var.a == st8Var.c && pv5.a(qt8Var.b, (String) st8Var.d.getValue())) {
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

    public final java.lang.Object e(java.lang.String r6, defpackage.kpa r7, defpackage.wy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.npa.e(java.lang.String, kpa, wy2):java.lang.Object");
    }
}
