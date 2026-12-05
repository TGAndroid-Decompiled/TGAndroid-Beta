package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Set;
public final class ffd extends wdd implements d45, e45 {
    public static final vv5 l = kfd.a;
    public final Context c;
    public final qf9 d;
    public final vv5 e;
    public final Set f;
    public final jg4 i;
    public ura j;
    public ted k;

    public ffd(Context context, qf9 qf9Var, jg4 jg4Var) {
        super((byte) 1);
        this.c = context;
        this.d = qf9Var;
        this.i = jg4Var;
        this.f = (Set) jg4Var.b;
        this.e = l;
    }

    @Override
    public final void U(zfd zfdVar) {
        this.d.post(new syd((Object) this, (Object) zfdVar, false, (byte) 13));
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override
    public final void onConnectionFailed(su2 su2Var) {
        this.k.b(su2Var);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        ted tedVar = this.k;
        red redVar = (red) tedVar.f.s.get(tedVar.b);
        if (redVar != null) {
            if (redVar.k) {
                redVar.k(new su2(17, null, null));
            } else {
                redVar.onConnectionSuspended(i);
            }
        }
    }
}
