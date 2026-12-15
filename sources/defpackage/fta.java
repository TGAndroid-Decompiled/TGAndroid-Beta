package defpackage;

import android.util.Log;
import java.util.Map;
public final class fta {
    public final eka a;
    public final bja b;
    public final aja c;
    public final s1c d;
    public final ja3 e;
    public final cx8 f;
    public final d03 g;
    public qia h;
    public boolean i;
    public boolean j;
    public String k;

    public fta(eka ekaVar, bja bjaVar, aja ajaVar, s1c s1cVar, ja3 ja3Var, cx8 cx8Var, d03 d03Var) {
        ekaVar.getClass();
        bjaVar.getClass();
        ajaVar.getClass();
        s1cVar.getClass();
        ja3Var.getClass();
        cx8Var.getClass();
        d03Var.getClass();
        this.a = ekaVar;
        this.b = bjaVar;
        this.c = ajaVar;
        this.d = s1cVar;
        this.e = ja3Var;
        this.f = cx8Var;
        this.g = d03Var;
        this.k = "";
        i5e.b(lpe.a(d03Var), new bta(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        i5e.b(lpe.a(this.g), new bta(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        qia qiaVar = this.h;
        if (qiaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (qiaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(qiaVar) && !c(qiaVar)) {
                return;
            }
            i5e.b(lpe.a(this.g), new cn4(this, qiaVar, null, (byte) 1));
        } else {
            by5.e("localSessionData");
            throw null;
        }
    }

    public final boolean c(qia qiaVar) {
        Map map = qiaVar.c;
        boolean z = true;
        cx8 cx8Var = this.f;
        if (map != null) {
            cx8Var.getClass();
            ax8 ax8Var = (ax8) map.get(cx8Var.a());
            if (ax8Var != null && ax8Var.a == cx8Var.c && by5.a(ax8Var.b, (String) cx8Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + cx8Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + cx8Var.a());
        return true;
    }

    public final boolean d(defpackage.qia r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fta.d(qia):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.cta r7, defpackage.qz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fta.e(java.lang.String, cta, qz2):java.lang.Object");
    }
}
