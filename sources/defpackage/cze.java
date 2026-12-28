package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class cze extends c3f {
    static {
        c3f.h(new c3f());
    }

    public static d3f i(int i, String str, String str2, String str3, aze azeVar) {
        return j(i, str, str2, str3, azeVar, false, null, null);
    }

    public static d3f j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, a0 a0Var) {
        d3f M = d3f.M(cze.class);
        M.d = i;
        M.m = str;
        M.n = str2;
        M.o = str3;
        M.E = onClickListener;
        M.e = z;
        M.F = onClickListener2;
        M.H = a0Var;
        return M;
    }

    @Override
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        View.OnClickListener onClickListener;
        dze dzeVar = (dze) view;
        CharSequence charSequence = d3fVar.m;
        CharSequence charSequence2 = d3fVar.n;
        CharSequence charSequence3 = d3fVar.o;
        View.OnClickListener onClickListener2 = d3fVar.E;
        boolean z2 = d3fVar.e;
        View.OnClickListener onClickListener3 = d3fVar.F;
        Object obj = d3fVar.H;
        if (obj instanceof View.OnClickListener) {
            onClickListener = (View.OnClickListener) obj;
        } else {
            onClickListener = null;
        }
        dzeVar.a(charSequence, charSequence2, charSequence3, onClickListener2, z2, onClickListener3, onClickListener);
    }

    @Override
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        if (TextUtils.equals(d3fVar.m, d3fVar2.m) && TextUtils.equals(d3fVar.n, d3fVar2.n) && TextUtils.equals(d3fVar.o, d3fVar2.o) && d3fVar.F == d3fVar2.F) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        return new dze(context, wieVar);
    }

    @Override
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        if (d3fVar.d == d3fVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
