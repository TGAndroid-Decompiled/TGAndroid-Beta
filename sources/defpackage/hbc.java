package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class hbc extends qfc {
    static {
        qfc.h(new qfc());
    }

    public static rfc i(int i, String str, String str2, String str3, fbc fbcVar) {
        return j(i, str, str2, str3, fbcVar, false, null, null);
    }

    public static rfc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        rfc L = rfc.L(hbc.class);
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
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        View.OnClickListener onClickListener;
        ibc ibcVar = (ibc) view;
        CharSequence charSequence = rfcVar.m;
        CharSequence charSequence2 = rfcVar.n;
        CharSequence charSequence3 = rfcVar.o;
        View.OnClickListener onClickListener2 = rfcVar.E;
        boolean z2 = rfcVar.e;
        View.OnClickListener onClickListener3 = rfcVar.F;
        Object obj = rfcVar.H;
        if (obj instanceof View.OnClickListener) {
            onClickListener = (View.OnClickListener) obj;
        } else {
            onClickListener = null;
        }
        ibcVar.a(charSequence, charSequence2, charSequence3, onClickListener2, z2, onClickListener3, onClickListener);
    }

    @Override
    public final boolean c(rfc rfcVar, rfc rfcVar2) {
        if (TextUtils.equals(rfcVar.m, rfcVar2.m) && TextUtils.equals(rfcVar.n, rfcVar2.n) && TextUtils.equals(rfcVar.o, rfcVar2.o) && rfcVar.F == rfcVar2.F) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new ibc(context, hvbVar);
    }

    @Override
    public final boolean e(rfc rfcVar, rfc rfcVar2) {
        if (rfcVar.d == rfcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
