package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Set;
public final class m8g extends d7g implements x75, y75 {
    public static final sy5 l = r8g.a;
    public final Context c;
    public final yi9 d;
    public final sy5 e;
    public final Set f;
    public final bi4 i;
    public gua j;
    public a8g k;

    public m8g(Context context, yi9 yi9Var, bi4 bi4Var) {
        super((byte) 1);
        this.c = context;
        this.d = yi9Var;
        this.i = bi4Var;
        this.f = (Set) bi4Var.b;
        this.e = l;
    }

    @Override
    public final void U(g9g g9gVar) {
        this.d.post(new ay4((Object) this, (Object) g9gVar, false, (byte) 16));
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
        a8g a8gVar = this.k;
        y7g y7gVar = (y7g) a8gVar.f.s.get(a8gVar.b);
        if (y7gVar != null) {
            if (y7gVar.k) {
                y7gVar.k(new wu2(17, null, null));
            } else {
                y7gVar.onConnectionSuspended(i);
            }
        }
    }
}
