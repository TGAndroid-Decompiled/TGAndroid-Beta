package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qge extends kce {
    static {
        kce.h(new kce());
    }

    public static lce i(TLObject tLObject, String str, CharSequence charSequence, boolean z) {
        long j;
        lce M = lce.M(qge.class);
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
            charSequence = qo6.M0(2131750413, null);
        }
        M.n = charSequence;
        M.e = z;
        return M;
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        pge pgeVar = (pge) view;
        pgeVar.getClass();
        int i = ord.s6;
        krd krdVar = pgeVar.f0;
        int u0 = ord.u0(i, krdVar);
        int u02 = ord.u0(ord.Rl, krdVar);
        if (lceVar.e) {
            u0 = u02;
        }
        boolean z2 = true;
        pgeVar.e0 = true;
        pgeVar.U = u0;
        pgeVar.V = u02;
        if (lceVar.H != null) {
            z2 = false;
        }
        pgeVar.h0 = z2;
        if (z2 && pgeVar.g0 == null) {
            pgeVar.g0 = tge.m(pgeVar.getContext(), krdVar);
        }
        pgeVar.d(lceVar.H, lceVar.m, lceVar.n, z);
    }

    @Override
    public final boolean c(lce lceVar, lce lceVar2) {
        if (lceVar.y == lceVar2.y && lceVar.e == lceVar2.e && TextUtils.equals(lceVar.n, lceVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new pge(context, krdVar);
    }

    @Override
    public final boolean e(lce lceVar, lce lceVar2) {
        if (lceVar.y == lceVar2.y) {
            return true;
        }
        return false;
    }
}
