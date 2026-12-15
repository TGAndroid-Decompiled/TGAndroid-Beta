package defpackage;

import android.content.Context;
import android.view.View;
public final class lla extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        Object obj = kicVar.H;
        if (obj instanceof l19) {
            l19 l19Var = (l19) obj;
            ((nla) view).b(kicVar.m, l19Var.d, l19Var.e, z);
        } else if (obj instanceof aj7) {
            ((nla) view).a(kicVar.m, ((aj7) obj).b, true, z);
        }
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new nla(context);
    }
}
