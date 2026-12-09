package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class hcc extends rgc {
    static {
        rgc.h(new rgc());
    }

    public static sgc i(int i, String str, String str2, String str3, fcc fccVar) {
        return j(i, str, str2, str3, fccVar, false, null, null);
    }

    public static sgc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        sgc L = sgc.L(hcc.class);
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
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        View.OnClickListener onClickListener;
        icc iccVar = (icc) view;
        CharSequence charSequence = sgcVar.m;
        CharSequence charSequence2 = sgcVar.n;
        CharSequence charSequence3 = sgcVar.o;
        View.OnClickListener onClickListener2 = sgcVar.E;
        boolean z2 = sgcVar.e;
        View.OnClickListener onClickListener3 = sgcVar.F;
        Object obj = sgcVar.H;
        if (obj instanceof View.OnClickListener) {
            onClickListener = (View.OnClickListener) obj;
        } else {
            onClickListener = null;
        }
        iccVar.a(charSequence, charSequence2, charSequence3, onClickListener2, z2, onClickListener3, onClickListener);
    }

    @Override
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        if (TextUtils.equals(sgcVar.m, sgcVar2.m) && TextUtils.equals(sgcVar.n, sgcVar2.n) && TextUtils.equals(sgcVar.o, sgcVar2.o) && sgcVar.F == sgcVar2.F) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new icc(context, iwbVar);
    }

    @Override
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        if (sgcVar.d == sgcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
