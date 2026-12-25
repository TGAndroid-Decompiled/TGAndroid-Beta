package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cwc extends xrc {
    static {
        xrc.h(new xrc());
    }

    public static yrc i(TLObject tLObject, String str, CharSequence charSequence, boolean z) {
        long j;
        yrc M = yrc.M(cwc.class);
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
            charSequence = uo6.M0(2131750413, null);
        }
        M.n = charSequence;
        M.e = z;
        return M;
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        bwc bwcVar = (bwc) view;
        bwcVar.getClass();
        int i = d7c.s6;
        z6c z6cVar = bwcVar.f0;
        int u0 = d7c.u0(i, z6cVar);
        int u02 = d7c.u0(d7c.Rl, z6cVar);
        if (yrcVar.e) {
            u0 = u02;
        }
        boolean z2 = true;
        bwcVar.e0 = true;
        bwcVar.U = u0;
        bwcVar.V = u02;
        if (yrcVar.H != null) {
            z2 = false;
        }
        bwcVar.h0 = z2;
        if (z2 && bwcVar.g0 == null) {
            bwcVar.g0 = fwc.m(bwcVar.getContext(), z6cVar);
        }
        bwcVar.d(yrcVar.H, yrcVar.m, yrcVar.n, z);
    }

    @Override
    public final boolean c(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.y == yrcVar2.y && yrcVar.e == yrcVar2.e && TextUtils.equals(yrcVar.n, yrcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new bwc(context, z6cVar);
    }

    @Override
    public final boolean e(yrc yrcVar, yrc yrcVar2) {
        if (yrcVar.y == yrcVar2.y) {
            return true;
        }
        return false;
    }
}
