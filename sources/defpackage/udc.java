package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class udc extends yhc {
    static {
        yhc.h(new yhc());
    }

    public static zhc i(int i, String str, String str2, String str3, sdc sdcVar) {
        return j(i, str, str2, str3, sdcVar, false, null, null);
    }

    public static zhc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        zhc M = zhc.M(udc.class);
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
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        View.OnClickListener onClickListener;
        vdc vdcVar = (vdc) view;
        CharSequence charSequence = zhcVar.m;
        CharSequence charSequence2 = zhcVar.n;
        CharSequence charSequence3 = zhcVar.o;
        View.OnClickListener onClickListener2 = zhcVar.E;
        boolean z2 = zhcVar.e;
        View.OnClickListener onClickListener3 = zhcVar.F;
        Object obj = zhcVar.H;
        if (obj instanceof View.OnClickListener) {
            onClickListener = (View.OnClickListener) obj;
        } else {
            onClickListener = null;
        }
        vdcVar.a(charSequence, charSequence2, charSequence3, onClickListener2, z2, onClickListener3, onClickListener);
    }

    @Override
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        if (TextUtils.equals(zhcVar.m, zhcVar2.m) && TextUtils.equals(zhcVar.n, zhcVar2.n) && TextUtils.equals(zhcVar.o, zhcVar2.o) && zhcVar.F == zhcVar2.F) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new vdc(context, rxbVar);
    }

    @Override
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        if (zhcVar.d == zhcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
