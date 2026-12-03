package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Set;
public final class qdd extends hcd implements v35, w35 {
    public static final nv5 l = vdd.a;
    public final Context c;
    public final le9 d;
    public final nv5 e;
    public final Set f;
    public final ag4 i;
    public oqa j;
    public edd k;

    public qdd(Context context, le9 le9Var, ag4 ag4Var) {
        super((byte) 1);
        this.c = context;
        this.d = le9Var;
        this.i = ag4Var;
        this.f = (Set) ag4Var.b;
        this.e = l;
    }

    @Override
    public final void U(ked kedVar) {
        this.d.post(new cxd((Object) this, (Object) kedVar, false, (byte) 13));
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
        edd eddVar = this.k;
        cdd cddVar = (cdd) eddVar.f.s.get(eddVar.b);
        if (cddVar != null) {
            if (cddVar.k) {
                cddVar.k(new su2(17, null, null));
            } else {
                cddVar.onConnectionSuspended(i);
            }
        }
    }
}
