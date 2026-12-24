package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
public final class ugc extends xkc {
    static {
        xkc.h(new xkc());
    }

    public static ykc i(int i, String str, String str2, String str3, sgc sgcVar) {
        return j(i, str, str2, str3, sgcVar, false, null, null);
    }

    public static ykc j(int i, String str, String str2, String str3, View.OnClickListener onClickListener, boolean z, View.OnClickListener onClickListener2, b0 b0Var) {
        ykc M = ykc.M(ugc.class);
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
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        View.OnClickListener onClickListener;
        vgc vgcVar = (vgc) view;
        CharSequence charSequence = ykcVar.m;
        CharSequence charSequence2 = ykcVar.n;
        CharSequence charSequence3 = ykcVar.o;
        View.OnClickListener onClickListener2 = ykcVar.E;
        boolean z2 = ykcVar.e;
        View.OnClickListener onClickListener3 = ykcVar.F;
        Object obj = ykcVar.H;
        if (obj instanceof View.OnClickListener) {
            onClickListener = (View.OnClickListener) obj;
        } else {
            onClickListener = null;
        }
        vgcVar.a(charSequence, charSequence2, charSequence3, onClickListener2, z2, onClickListener3, onClickListener);
    }

    @Override
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        if (TextUtils.equals(ykcVar.m, ykcVar2.m) && TextUtils.equals(ykcVar.n, ykcVar2.n) && TextUtils.equals(ykcVar.o, ykcVar2.o) && ykcVar.F == ykcVar2.F) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new vgc(context, k0cVar);
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.d == ykcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
