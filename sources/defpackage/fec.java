package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class fec extends jic {
    static {
        jic.h(new jic());
    }

    public static kic i(int i, String str, String str2, String str3, dec decVar) {
        return j(i, str, str2, str3, decVar, false, null, null);
    }

    public static kic j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        kic M = kic.M(fec.class);
        M.d = i;
        M.m = str;
        M.n = str2;
        M.o = str3;
        M.E = onClickListener;
        M.e = z;
        M.F = onClickListener2;
        M.H = b0Var;
        return M;
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        View.OnClickListener onClickListener;
        gec gecVar = (gec) view;
        CharSequence charSequence = kicVar.m;
        CharSequence charSequence2 = kicVar.n;
        CharSequence charSequence3 = kicVar.o;
        View.OnClickListener onClickListener2 = kicVar.E;
        boolean z2 = kicVar.e;
        View.OnClickListener onClickListener3 = kicVar.F;
        Object obj = kicVar.H;
        if (obj instanceof View.OnClickListener) {
            onClickListener = (View.OnClickListener) obj;
        } else {
            onClickListener = null;
        }
        gecVar.a(charSequence, charSequence2, charSequence3, onClickListener2, z2, onClickListener3, onClickListener);
    }

    @Override
    public final boolean c(kic kicVar, kic kicVar2) {
        if (TextUtils.equals(kicVar.m, kicVar2.m) && TextUtils.equals(kicVar.n, kicVar2.n) && TextUtils.equals(kicVar.o, kicVar2.o) && kicVar.F == kicVar2.F) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new gec(context, cybVar);
    }

    @Override
    public final boolean e(kic kicVar, kic kicVar2) {
        if (kicVar.d == kicVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
