package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Set;
public final class egd extends ved implements n55, o55 {
    public static final ex5 l = jgd.a;
    public final Context c;
    public final eh9 d;
    public final ex5 e;
    public final Set f;
    public final rg4 i;
    public dta j;
    public sfd k;

    public egd(Context context, eh9 eh9Var, rg4 rg4Var) {
        super((byte) 1);
        this.c = context;
        this.d = eh9Var;
        this.i = rg4Var;
        this.f = (Set) rg4Var.b;
        this.e = l;
    }

    @Override
    public final void U(ygd ygdVar) {
        this.d.post(new qzd((Object) this, (Object) ygdVar, false, (byte) 13));
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override
    public final void onConnectionFailed(bv2 bv2Var) {
        this.k.b(bv2Var);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        sfd sfdVar = this.k;
        qfd qfdVar = (qfd) sfdVar.f.s.get(sfdVar.b);
        if (qfdVar != null) {
            if (qfdVar.k) {
                qfdVar.k(new bv2(17, null, null));
            } else {
                qfdVar.onConnectionSuspended(i);
            }
        }
    }
}
