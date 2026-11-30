package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Set;
public final class obd extends fad implements b25, c25 {
    public static final ut5 l = tbd.a;
    public final Context c;
    public final qc9 d;
    public final ut5 e;
    public final Set f;
    public final ie4 i;
    public qoa j;
    public cbd k;

    public obd(Context context, qc9 qc9Var, ie4 ie4Var) {
        super((byte) 1);
        this.c = context;
        this.d = qc9Var;
        this.i = ie4Var;
        this.f = (Set) ie4Var.b;
        this.e = l;
    }

    @Override
    public final void U(icd icdVar) {
        this.d.post(new avd((Object) this, (Object) icdVar, false, (byte) 13));
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override
    public final void onConnectionFailed(gt2 gt2Var) {
        this.k.b(gt2Var);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        cbd cbdVar = this.k;
        abd abdVar = (abd) cbdVar.f.s.get(cbdVar.b);
        if (abdVar != null) {
            if (abdVar.k) {
                abdVar.k(new gt2(17, null, null));
            } else {
                abdVar.onConnectionSuspended(i);
            }
        }
    }
}
