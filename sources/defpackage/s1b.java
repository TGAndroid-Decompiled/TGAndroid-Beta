package defpackage;

import android.util.Log;
import java.util.Map;
public final class s1b {
    public final ysa a;
    public final vra b;
    public final ura c;
    public final cbc d;
    public final rc3 e;
    public final q49 f;
    public final i23 g;
    public kra h;
    public boolean i;
    public boolean j;
    public String k;

    public s1b(ysa ysaVar, vra vraVar, ura uraVar, cbc cbcVar, rc3 rc3Var, q49 q49Var, i23 i23Var) {
        ysaVar.getClass();
        vraVar.getClass();
        uraVar.getClass();
        cbcVar.getClass();
        rc3Var.getClass();
        q49Var.getClass();
        i23Var.getClass();
        this.a = ysaVar;
        this.b = vraVar;
        this.c = uraVar;
        this.d = cbcVar;
        this.e = rc3Var;
        this.f = q49Var;
        this.g = i23Var;
        this.k = "";
        the.b(q2f.a(i23Var), new o1b(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        the.b(q2f.a(this.g), new o1b(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        kra kraVar = this.h;
        if (kraVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (kraVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(kraVar) && !c(kraVar)) {
                return;
            }
            the.b(q2f.a(this.g), new bs4(this, kraVar, null, (byte) 1));
        } else {
            n46.e("localSessionData");
            throw null;
        }
    }

    public final boolean c(kra kraVar) {
        Map map = kraVar.c;
        boolean z = true;
        q49 q49Var = this.f;
        if (map != null) {
            q49Var.getClass();
            o49 o49Var = (o49) map.get(q49Var.a());
            if (o49Var != null && o49Var.a == q49Var.c && n46.a(o49Var.b, (String) q49Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + q49Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + q49Var.a());
        return true;
    }

    public final boolean d(defpackage.kra r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1b.d(kra):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.p1b r7, defpackage.v13 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1b.e(java.lang.String, p1b, v13):java.lang.Object");
    }
}
