package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Set;
public final class ocd extends fbd implements z25, a35 {
    public static final ru5 l = tcd.a;
    public final Context c;
    public final rd9 d;
    public final ru5 e;
    public final Set f;
    public final df4 i;
    public upa j;
    public ccd k;

    public ocd(Context context, rd9 rd9Var, df4 df4Var) {
        super((byte) 1);
        this.c = context;
        this.d = rd9Var;
        this.i = df4Var;
        this.f = (Set) df4Var.b;
        this.e = l;
    }

    @Override
    public final void U(idd iddVar) {
        this.d.post(new awd((Object) this, (Object) iddVar, false, (byte) 13));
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
        ccd ccdVar = this.k;
        acd acdVar = (acd) ccdVar.f.s.get(ccdVar.b);
        if (acdVar != null) {
            if (acdVar.k) {
                acdVar.k(new zt2(17, null, null));
            } else {
                acdVar.onConnectionSuspended(i);
            }
        }
    }
}
