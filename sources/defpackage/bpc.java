package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bpc extends xkc {
    static {
        xkc.h(new xkc());
    }

    public static ykc i(TLObject tLObject, String str, CharSequence charSequence, boolean z) {
        long j;
        ykc M = ykc.M(bpc.class);
        M.H = tLObject;
        if (tLObject instanceof TLRPC.User) {
            j = ((TLRPC.User) tLObject).id;
        } else if (tLObject instanceof TLRPC.Chat) {
            j = -((TLRPC.Chat) tLObject).id;
        } else {
            j = 0;
        }
        M.y = j;
        M.m = str;
        if (z) {
            charSequence = wi6.M0(2131750447, null);
        }
        M.n = charSequence;
        M.e = z;
        return M;
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        apc apcVar = (apc) view;
        apcVar.getClass();
        int i = p0c.s6;
        k0c k0cVar = apcVar.c0;
        int u0 = p0c.u0(i, k0cVar);
        int u02 = p0c.u0(p0c.Rl, k0cVar);
        if (ykcVar.e) {
            u0 = u02;
        }
        boolean z2 = true;
        apcVar.b0 = true;
        apcVar.R = u0;
        apcVar.S = u02;
        if (ykcVar.H != null) {
            z2 = false;
        }
        apcVar.e0 = z2;
        if (z2 && apcVar.d0 == null) {
            apcVar.d0 = epc.m(apcVar.getContext(), k0cVar);
        }
        apcVar.d(ykcVar.H, ykcVar.m, ykcVar.n, z);
    }

    @Override
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.y == ykcVar2.y && ykcVar.e == ykcVar2.e && TextUtils.equals(ykcVar.n, ykcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new apc(context, k0cVar);
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        if (ykcVar.y == ykcVar2.y) {
            return true;
        }
        return false;
    }
}
