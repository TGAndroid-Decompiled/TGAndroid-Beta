package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class bcc extends fgc {
    static {
        fgc.h(new fgc());
    }

    public static ggc i(int i, String str, String str2, String str3, zbc zbcVar) {
        return j(i, str, str2, str3, zbcVar, false, null, null);
    }

    public static ggc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        ggc L = ggc.L(bcc.class);
        L.d = i;
        L.m = str;
        L.n = str2;
        L.o = str3;
        L.E = onClickListener;
        L.e = z;
        L.F = onClickListener2;
        L.H = b0Var;
        return L;
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        View.OnClickListener onClickListener;
        ccc cccVar = (ccc) view;
        CharSequence charSequence = ggcVar.m;
        CharSequence charSequence2 = ggcVar.n;
        CharSequence charSequence3 = ggcVar.o;
        View.OnClickListener onClickListener2 = ggcVar.E;
        boolean z2 = ggcVar.e;
        View.OnClickListener onClickListener3 = ggcVar.F;
        Object obj = ggcVar.H;
        if (obj instanceof View.OnClickListener) {
            onClickListener = (View.OnClickListener) obj;
        } else {
            onClickListener = null;
        }
        cccVar.a(charSequence, charSequence2, charSequence3, onClickListener2, z2, onClickListener3, onClickListener);
    }

    @Override
    public final boolean c(ggc ggcVar, ggc ggcVar2) {
        if (TextUtils.equals(ggcVar.m, ggcVar2.m) && TextUtils.equals(ggcVar.n, ggcVar2.n) && TextUtils.equals(ggcVar.o, ggcVar2.o) && ggcVar.F == ggcVar2.F) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new ccc(context, ewbVar);
    }

    @Override
    public final boolean e(ggc ggcVar, ggc ggcVar2) {
        if (ggcVar.d == ggcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
