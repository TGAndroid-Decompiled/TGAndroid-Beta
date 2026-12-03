package defpackage;

import android.content.Context;
import android.os.Bundle;
import java.util.Set;
public final class qdd extends hcd implements t35, u35 {
    public static final lv5 l = vdd.a;
    public final Context c;
    public final ke9 d;
    public final lv5 e;
    public final Set f;
    public final yf4 i;
    public nqa j;
    public edd k;

    public qdd(Context context, ke9 ke9Var, yf4 yf4Var) {
        super((byte) 1);
        this.c = context;
        this.d = ke9Var;
        this.i = yf4Var;
        this.f = (Set) yf4Var.b;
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
    public final void onConnectionFailed(ru2 ru2Var) {
        this.k.b(ru2Var);
    }

    @Override
    public final void onConnectionSuspended(int i) {
        edd eddVar = this.k;
        cdd cddVar = (cdd) eddVar.f.s.get(eddVar.b);
        if (cddVar != null) {
            if (cddVar.k) {
                cddVar.k(new ru2(17, null, null));
            } else {
                cddVar.onConnectionSuspended(i);
            }
        }
    }
}
