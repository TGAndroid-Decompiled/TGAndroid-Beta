package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Set;
public final class phd extends ggd implements d65, e65 {
    public static final yx5 l = uhd.a;
    public final Context c;
    public final xh9 d;
    public final yx5 e;
    public final Set f;
    public final eh4 i;
    public fua j;
    public dhd k;

    public phd(Context context, xh9 xh9Var, eh4 eh4Var) {
        super((byte) 1);
        this.c = context;
        this.d = xh9Var;
        this.i = eh4Var;
        this.f = (Set) eh4Var.b;
        this.e = l;
    }

    @Override
    public final void U(jid jidVar) {
        this.d.post(new b1e((Object) this, (Object) jidVar, false, (byte) 13));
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
        dhd dhdVar = this.k;
        bhd bhdVar = (bhd) dhdVar.f.s.get(dhdVar.b);
        if (bhdVar != null) {
            if (bhdVar.k) {
                bhdVar.k(new mv2(17, null, null));
            } else {
                bhdVar.onConnectionSuspended(i);
            }
        }
    }
}
