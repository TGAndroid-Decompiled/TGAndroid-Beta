package defpackage;

import android.util.Log;
import java.util.Map;
public final class mpa {
    public final nga a;
    public final lfa b;
    public final kfa c;
    public final oxb d;
    public final n93 e;
    public final rt8 f;
    public final jz2 g;
    public afa h;
    public boolean i;
    public boolean j;
    public String k;

    public mpa(nga ngaVar, lfa lfaVar, kfa kfaVar, oxb oxbVar, n93 n93Var, rt8 rt8Var, jz2 jz2Var) {
        ngaVar.getClass();
        lfaVar.getClass();
        kfaVar.getClass();
        oxbVar.getClass();
        n93Var.getClass();
        rt8Var.getClass();
        jz2Var.getClass();
        this.a = ngaVar;
        this.b = lfaVar;
        this.c = kfaVar;
        this.d = oxbVar;
        this.e = n93Var;
        this.f = rt8Var;
        this.g = jz2Var;
        this.k = "";
        j1e.b(hle.a(jz2Var), new ipa(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        j1e.b(hle.a(this.g), new ipa(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        afa afaVar = this.h;
        if (afaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (afaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(afaVar) && !c(afaVar)) {
                return;
            }
            j1e.b(hle.a(this.g), new yl4(this, afaVar, null, (byte) 1));
        } else {
            ov5.e("localSessionData");
            throw null;
        }
    }

    public final boolean c(afa afaVar) {
        Map map = afaVar.c;
        boolean z = true;
        rt8 rt8Var = this.f;
        if (map != null) {
            rt8Var.getClass();
            pt8 pt8Var = (pt8) map.get(rt8Var.a());
            if (pt8Var != null && pt8Var.a == rt8Var.c && ov5.a(pt8Var.b, (String) rt8Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + rt8Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + rt8Var.a());
        return true;
    }

    public final boolean d(defpackage.afa r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mpa.d(afa):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.jpa r7, defpackage.wy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mpa.e(java.lang.String, jpa, wy2):java.lang.Object");
    }
}
