package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Set;
public final class s4g extends j3g implements w75, x75 {
    public static final ry5 l = x4g.a;
    public final Context c;
    public final gh9 d;
    public final ry5 e;
    public final Set f;
    public final ai4 i;
    public nsa j;
    public g4g k;

    public s4g(Context context, gh9 gh9Var, ai4 ai4Var) {
        super((byte) 1);
        this.c = context;
        this.d = gh9Var;
        this.i = ai4Var;
        this.f = (Set) ai4Var.b;
        this.e = l;
    }

    @Override
    public final void U(m5g m5gVar) {
        this.d.post(new zx4((Object) this, (Object) m5gVar, false, (byte) 16));
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override
    public final void onConnectionFailed(vu2 vu2Var) {
        this.k.b(vu2Var);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        g4g g4gVar = this.k;
        e4g e4gVar = (e4g) g4gVar.f.s.get(g4gVar.b);
        if (e4gVar != null) {
            if (e4gVar.k) {
                e4gVar.k(new vu2(17, null, null));
            } else {
                e4gVar.onConnectionSuspended(i);
            }
        }
    }
}
