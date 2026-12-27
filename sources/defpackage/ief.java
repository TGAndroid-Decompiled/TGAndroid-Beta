package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Set;
public final class ief extends zcf implements yb5, zb5 {
    public static final f46 l = nef.a;
    public final Context c;
    public final lq9 d;
    public final f46 e;
    public final Set f;
    public final tl4 i;
    public l3b j;
    public wdf k;

    public ief(Context context, lq9 lq9Var, tl4 tl4Var) {
        super((byte) 1);
        this.c = context;
        this.d = lq9Var;
        this.i = tl4Var;
        this.f = (Set) tl4Var.b;
        this.e = l;
    }

    @Override
    public final void U(cff cffVar) {
        this.d.post(new z15((Object) this, (Object) cffVar, false, (byte) 16));
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override
    public final void onConnectionFailed(nx2 nx2Var) {
        this.k.b(nx2Var);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        wdf wdfVar = this.k;
        udf udfVar = (udf) wdfVar.f.s.get(wdfVar.b);
        if (udfVar != null) {
            if (udfVar.k) {
                udfVar.k(new nx2(17, null, null));
            } else {
                udfVar.onConnectionSuspended(i);
            }
        }
    }
}
