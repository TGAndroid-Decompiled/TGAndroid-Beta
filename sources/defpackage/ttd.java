package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Set;
public final class ttd extends ksd implements bc5, cc5 {
    public static final k46 l = ytd.a;
    public final Context c;
    public final rp9 d;
    public final k46 e;
    public final Set f;
    public final yl4 i;
    public t2b j;
    public htd k;

    public ttd(Context context, rp9 rp9Var, yl4 yl4Var) {
        super((byte) 1);
        this.c = context;
        this.d = rp9Var;
        this.i = yl4Var;
        this.f = (Set) yl4Var.b;
        this.e = l;
    }

    @Override
    public final void U(nud nudVar) {
        this.d.post(new d25((Object) this, (Object) nudVar, false, (byte) 16));
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override
    public final void onConnectionFailed(tx2 tx2Var) {
        this.k.b(tx2Var);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        htd htdVar = this.k;
        ftd ftdVar = (ftd) htdVar.f.s.get(htdVar.b);
        if (ftdVar != null) {
            if (ftdVar.k) {
                ftdVar.k(new tx2(17, null, null));
            } else {
                ftdVar.onConnectionSuspended(i);
            }
        }
    }
}
