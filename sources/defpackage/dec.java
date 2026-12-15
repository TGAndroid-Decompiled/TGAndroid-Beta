package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class dec extends hic {
    static {
        hic.h(new hic());
    }

    public static iic i(int i, String str, String str2, String str3, bec becVar) {
        return j(i, str, str2, str3, becVar, false, null, null);
    }

    public static iic j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        iic M = iic.M(dec.class);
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
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        View.OnClickListener onClickListener;
        eec eecVar = (eec) view;
        CharSequence charSequence = iicVar.m;
        CharSequence charSequence2 = iicVar.n;
        CharSequence charSequence3 = iicVar.o;
        View.OnClickListener onClickListener2 = iicVar.E;
        boolean z2 = iicVar.e;
        View.OnClickListener onClickListener3 = iicVar.F;
        Object obj = iicVar.H;
        if (obj instanceof View.OnClickListener) {
            onClickListener = (View.OnClickListener) obj;
        } else {
            onClickListener = null;
        }
        eecVar.a(charSequence, charSequence2, charSequence3, onClickListener2, z2, onClickListener3, onClickListener);
    }

    @Override
    public final boolean c(iic iicVar, iic iicVar2) {
        if (TextUtils.equals(iicVar.m, iicVar2.m) && TextUtils.equals(iicVar.n, iicVar2.n) && TextUtils.equals(iicVar.o, iicVar2.o) && iicVar.F == iicVar2.F) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new eec(context, aybVar);
    }

    @Override
    public final boolean e(iic iicVar, iic iicVar2) {
        if (iicVar.d == iicVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
