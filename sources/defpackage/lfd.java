package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Set;
public final class lfd extends ced implements j45, k45 {
    public static final aw5 l = qfd.a;
    public final Context c;
    public final ag9 d;
    public final aw5 e;
    public final Set f;
    public final ng4 i;
    public hsa j;
    public zed k;

    public lfd(Context context, ag9 ag9Var, ng4 ng4Var) {
        super((byte) 1);
        this.c = context;
        this.d = ag9Var;
        this.i = ng4Var;
        this.f = (Set) ng4Var.b;
        this.e = l;
    }

    @Override
    public final void U(fgd fgdVar) {
        this.d.post(new xyd((Object) this, (Object) fgdVar, false, (byte) 13));
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override
    public final void onConnectionFailed(wu2 wu2Var) {
        this.k.b(wu2Var);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        zed zedVar = this.k;
        xed xedVar = (xed) zedVar.f.s.get(zedVar.b);
        if (xedVar != null) {
            if (xedVar.k) {
                xedVar.k(new wu2(17, null, null));
            } else {
                xedVar.onConnectionSuspended(i);
            }
        }
    }
}
