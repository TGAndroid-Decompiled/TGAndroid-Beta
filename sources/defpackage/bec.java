package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class bec extends fic {
    static {
        fic.h(new fic());
    }

    public static gic i(int i, String str, String str2, String str3, zdc zdcVar) {
        return j(i, str, str2, str3, zdcVar, false, null, null);
    }

    public static gic j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        gic M = gic.M(bec.class);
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
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        View.OnClickListener onClickListener;
        cec cecVar = (cec) view;
        CharSequence charSequence = gicVar.m;
        CharSequence charSequence2 = gicVar.n;
        CharSequence charSequence3 = gicVar.o;
        View.OnClickListener onClickListener2 = gicVar.E;
        boolean z2 = gicVar.e;
        View.OnClickListener onClickListener3 = gicVar.F;
        Object obj = gicVar.H;
        if (obj instanceof View.OnClickListener) {
            onClickListener = (View.OnClickListener) obj;
        } else {
            onClickListener = null;
        }
        cecVar.a(charSequence, charSequence2, charSequence3, onClickListener2, z2, onClickListener3, onClickListener);
    }

    @Override
    public final boolean c(gic gicVar, gic gicVar2) {
        if (TextUtils.equals(gicVar.m, gicVar2.m) && TextUtils.equals(gicVar.n, gicVar2.n) && TextUtils.equals(gicVar.o, gicVar2.o) && gicVar.F == gicVar2.F) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new cec(context, yxbVar);
    }

    @Override
    public final boolean e(gic gicVar, gic gicVar2) {
        if (gicVar.d == gicVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
