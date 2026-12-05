package defpackage;

import android.util.Log;
import java.util.Map;
public final class uqa {
    public final vha a;
    public final tga b;
    public final sga c;
    public final fzb d;
    public final n93 e;
    public final bv8 f;
    public final jz2 g;
    public iga h;
    public boolean i;
    public boolean j;
    public String k;

    public uqa(vha vhaVar, tga tgaVar, sga sgaVar, fzb fzbVar, n93 n93Var, bv8 bv8Var, jz2 jz2Var) {
        vhaVar.getClass();
        tgaVar.getClass();
        sgaVar.getClass();
        fzbVar.getClass();
        n93Var.getClass();
        bv8Var.getClass();
        jz2Var.getClass();
        this.a = vhaVar;
        this.b = tgaVar;
        this.c = sgaVar;
        this.d = fzbVar;
        this.e = n93Var;
        this.f = bv8Var;
        this.g = jz2Var;
        this.k = "";
        z2e.b(wme.a(jz2Var), new qqa(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        z2e.b(wme.a(this.g), new qqa(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        iga igaVar = this.h;
        if (igaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (igaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(igaVar) && !c(igaVar)) {
                return;
            }
            z2e.b(wme.a(this.g), new im4(this, igaVar, null, (byte) 1));
        } else {
            yv5.e("localSessionData");
            throw null;
        }
    }

    public final boolean c(iga igaVar) {
        Map map = igaVar.c;
        boolean z = true;
        bv8 bv8Var = this.f;
        if (map != null) {
            bv8Var.getClass();
            zu8 zu8Var = (zu8) map.get(bv8Var.a());
            if (zu8Var != null && zu8Var.a == bv8Var.c && yv5.a(zu8Var.b, (String) bv8Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + bv8Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + bv8Var.a());
        return true;
    }

    public final boolean d(defpackage.iga r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uqa.d(iga):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.rqa r7, defpackage.wy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uqa.e(java.lang.String, rqa, wy2):java.lang.Object");
    }
}
