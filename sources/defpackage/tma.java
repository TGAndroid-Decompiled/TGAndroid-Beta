package defpackage;

import android.util.Log;
import java.util.Map;
public final class tma {
    public final uda a;
    public final sca b;
    public final rca c;
    public final uub d;
    public final w83 e;
    public final xq8 f;
    public final sy2 g;
    public hca h;
    public boolean i;
    public boolean j;
    public String k;

    public tma(uda udaVar, sca scaVar, rca rcaVar, uub uubVar, w83 w83Var, xq8 xq8Var, sy2 sy2Var) {
        udaVar.getClass();
        scaVar.getClass();
        rcaVar.getClass();
        uubVar.getClass();
        w83Var.getClass();
        xq8Var.getClass();
        sy2Var.getClass();
        this.a = udaVar;
        this.b = scaVar;
        this.c = rcaVar;
        this.d = uubVar;
        this.e = w83Var;
        this.f = xq8Var;
        this.g = sy2Var;
        this.k = "";
        vxd.b(nhe.a(sy2Var), new pma(this, null, (byte) 0));
    }

    public final void a() {
        this.i = false;
        if (this.h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f.a());
        vxd.b(nhe.a(this.g), new pma(this, null, (byte) 1));
    }

    public final void b() {
        this.i = true;
        hca hcaVar = this.h;
        if (hcaVar == null) {
            this.j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
        } else if (hcaVar != null) {
            Log.d("FirebaseSessions", "App foregrounded on " + this.f.a());
            if (!d(hcaVar) && !c(hcaVar)) {
                return;
            }
            vxd.b(nhe.a(this.g), new kk4(this, hcaVar, null, (byte) 1));
        } else {
            pt5.e("localSessionData");
            throw null;
        }
    }

    public final boolean c(hca hcaVar) {
        Map map = hcaVar.c;
        boolean z = true;
        xq8 xq8Var = this.f;
        if (map != null) {
            xq8Var.getClass();
            vq8 vq8Var = (vq8) map.get(xq8Var.a());
            if (vq8Var != null && vq8Var.a == xq8Var.c && pt5.a(vq8Var.b, (String) xq8Var.d.getValue())) {
                z = false;
            }
            if (z) {
                Log.d("FirebaseSessions", "Process " + xq8Var.a() + " is stale");
            }
            return z;
        }
        Log.d("FirebaseSessions", "No process data for " + xq8Var.a());
        return true;
    }

    public final boolean d(defpackage.hca r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tma.d(hca):boolean");
    }

    public final java.lang.Object e(java.lang.String r6, defpackage.qma r7, defpackage.fy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tma.e(java.lang.String, qma, fy2):java.lang.Object");
    }
}
