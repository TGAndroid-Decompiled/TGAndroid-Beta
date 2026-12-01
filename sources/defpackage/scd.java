package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Set;
public final class scd extends jbd implements z25, a35 {
    public static final ru5 l = xcd.a;
    public final Context c;
    public final vd9 d;
    public final ru5 e;
    public final Set f;
    public final df4 i;
    public ypa j;
    public gcd k;

    public scd(Context context, vd9 vd9Var, df4 df4Var) {
        super((byte) 1);
        this.c = context;
        this.d = vd9Var;
        this.i = df4Var;
        this.f = (Set) df4Var.b;
        this.e = l;
    }

    @Override
    public final void U(mdd mddVar) {
        this.d.post(new ewd((Object) this, (Object) mddVar, false, (byte) 13));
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
        gcd gcdVar = this.k;
        ecd ecdVar = (ecd) gcdVar.f.s.get(gcdVar.b);
        if (ecdVar != null) {
            if (ecdVar.k) {
                ecdVar.k(new zt2(17, null, null));
            } else {
                ecdVar.onConnectionSuspended(i);
            }
        }
    }
}
