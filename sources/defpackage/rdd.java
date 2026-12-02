package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Set;
public final class rdd extends icd implements u35, v35 {
    public static final mv5 l = wdd.a;
    public final Context c;
    public final le9 d;
    public final mv5 e;
    public final Set f;
    public final zf4 i;
    public oqa j;
    public fdd k;

    public rdd(Context context, le9 le9Var, zf4 zf4Var) {
        super((byte) 1);
        this.c = context;
        this.d = le9Var;
        this.i = zf4Var;
        this.f = (Set) zf4Var.b;
        this.e = l;
    }

    @Override
    public final void U(led ledVar) {
        this.d.post(new dxd((Object) this, (Object) ledVar, false, (byte) 13));
    }

    @Override
    public final void onConnected(Bundle bundle) {
        this.j.B(this);
    }

    @Override
    public final void onConnectionFailed(ru2 ru2Var) {
        this.k.b(ru2Var);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        fdd fddVar = this.k;
        ddd dddVar = (ddd) fddVar.f.s.get(fddVar.b);
        if (dddVar != null) {
            if (dddVar.k) {
                dddVar.k(new ru2(17, null, null));
            } else {
                dddVar.onConnectionSuspended(i);
            }
        }
    }
}
