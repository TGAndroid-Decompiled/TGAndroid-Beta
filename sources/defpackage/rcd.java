package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Set;
public final class rcd extends ibd implements a35, b35 {
    public static final su5 l = wcd.a;
    public final Context c;
    public final ud9 d;
    public final su5 e;
    public final Set f;
    public final ef4 i;
    public xpa j;
    public fcd k;

    public rcd(Context context, ud9 ud9Var, ef4 ef4Var) {
        super((byte) 1);
        this.c = context;
        this.d = ud9Var;
        this.i = ef4Var;
        this.f = (Set) ef4Var.b;
        this.e = l;
    }

    @Override
    public final void U(ldd lddVar) {
        this.d.post(new dwd((Object) this, (Object) lddVar, false, (byte) 13));
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override
    public final void onConnectionFailed(zt2 zt2Var) {
        this.k.b(zt2Var);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        fcd fcdVar = this.k;
        dcd dcdVar = (dcd) fcdVar.f.s.get(fcdVar.b);
        if (dcdVar != null) {
            if (dcdVar.k) {
                dcdVar.k(new zt2(17, null, null));
            } else {
                dcdVar.onConnectionSuspended(i);
            }
        }
    }
}
