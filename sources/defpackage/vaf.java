package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;
public final class vaf extends u6f {
    static {
        u6f.h(new u6f());
    }

    public static v6f i(TLObject tLObject, String str, CharSequence charSequence, boolean z) {
        long j;
        v6f M = v6f.M(vaf.class);
        M.H = tLObject;
        if (tLObject instanceof k2d) {
            j = ((k2d) tLObject).id;
        } else if (tLObject instanceof bxb) {
            j = -((bxb) tLObject).id;
        } else {
            j = 0;
        }
        M.y = j;
        M.m = str;
        if (z) {
            charSequence = fj6.M0(2131750413, null);
        }
        M.n = charSequence;
        M.e = z;
        return M;
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        uaf uafVar = (uaf) view;
        uafVar.getClass();
        int i = yle.s6;
        ule uleVar = uafVar.f0;
        int u0 = yle.u0(i, uleVar);
        int u02 = yle.u0(yle.Rl, uleVar);
        if (v6fVar.e) {
            u0 = u02;
        }
        boolean z2 = true;
        uafVar.e0 = true;
        uafVar.U = u0;
        uafVar.V = u02;
        if (v6fVar.H != null) {
            z2 = false;
        }
        uafVar.h0 = z2;
        if (z2 && uafVar.g0 == null) {
            uafVar.g0 = yaf.m(uafVar.getContext(), uleVar);
        }
        uafVar.e(v6fVar.H, v6fVar.m, v6fVar.n, z);
    }

    @Override
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        if (v6fVar.y == v6fVar2.y && v6fVar.e == v6fVar2.e && TextUtils.equals(v6fVar.n, v6fVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        return new uaf(context, uleVar);
    }

    @Override
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        if (v6fVar.y == v6fVar2.y) {
            return true;
        }
        return false;
    }
}
