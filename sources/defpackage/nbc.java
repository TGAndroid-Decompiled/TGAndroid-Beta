package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class nbc extends xfc {
    static {
        xfc.h(new xfc());
    }

    public static yfc i(int i, String str, String str2, String str3, lbc lbcVar) {
        return j(i, str, str2, str3, lbcVar, false, null, null);
    }

    public static yfc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        yfc L = yfc.L(nbc.class);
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
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        View.OnClickListener onClickListener;
        obc obcVar = (obc) view;
        CharSequence charSequence = yfcVar.m;
        CharSequence charSequence2 = yfcVar.n;
        CharSequence charSequence3 = yfcVar.o;
        View.OnClickListener onClickListener2 = yfcVar.E;
        boolean z2 = yfcVar.e;
        View.OnClickListener onClickListener3 = yfcVar.F;
        Object obj = yfcVar.H;
        if (obj instanceof View.OnClickListener) {
            onClickListener = (View.OnClickListener) obj;
        } else {
            onClickListener = null;
        }
        obcVar.a(charSequence, charSequence2, charSequence3, onClickListener2, z2, onClickListener3, onClickListener);
    }

    @Override
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        if (TextUtils.equals(yfcVar.m, yfcVar2.m) && TextUtils.equals(yfcVar.n, yfcVar2.n) && TextUtils.equals(yfcVar.o, yfcVar2.o) && yfcVar.F == yfcVar2.F) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new obc(context, nvbVar);
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.d == yfcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
