package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Set;
public final class iad extends z8d implements c25, d25 {
    public static final mt5 l = nad.a;
    public final Context c;
    public final tb9 d;
    public final mt5 e;
    public final Set f;
    public final q0c i;
    public sna j;
    public w9d k;

    public iad(Context context, tb9 tb9Var, q0c q0cVar) {
        super((byte) 1);
        this.c = context;
        this.d = tb9Var;
        this.i = q0cVar;
        this.f = (Set) q0cVar.a;
        this.e = l;
    }

    @Override
    public final void U(cbd cbdVar) {
        this.d.post(new ttd((Object) this, (Object) cbdVar, false, (byte) 13));
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override
    public final void onConnectionFailed(cu2 cu2Var) {
        this.k.b(cu2Var);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        w9d w9dVar = this.k;
        u9d u9dVar = (u9d) w9dVar.f.s.get(w9dVar.b);
        if (u9dVar != null) {
            if (u9dVar.k) {
                u9dVar.k(new cu2(17, null, null));
            } else {
                u9dVar.onConnectionSuspended(i);
            }
        }
    }
}
