package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Set;
public final class aid extends rgd implements g65, h65 {
    public static final by5 l = fid.a;
    public final Context c;
    public final bi9 d;
    public final by5 e;
    public final Set f;
    public final hh4 i;
    public jua j;
    public ohd k;

    public aid(Context context, bi9 bi9Var, hh4 hh4Var) {
        super((byte) 1);
        this.c = context;
        this.d = bi9Var;
        this.i = hh4Var;
        this.f = (Set) hh4Var.b;
        this.e = l;
    }

    @Override
    public final void U(uid uidVar) {
        this.d.post(new n1e((Object) this, (Object) uidVar, false, (byte) 13));
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override
    public final void onConnectionFailed(mv2 mv2Var) {
        this.k.b(mv2Var);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        ohd ohdVar = this.k;
        mhd mhdVar = (mhd) ohdVar.f.s.get(ohdVar.b);
        if (mhdVar != null) {
            if (mhdVar.k) {
                mhdVar.k(new mv2(17, null, null));
            } else {
                mhdVar.onConnectionSuspended(i);
            }
        }
    }
}
