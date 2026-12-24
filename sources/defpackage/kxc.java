package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kxc extends gtc {
    static {
        gtc.h(new gtc());
    }

    public static htc i(TLObject tLObject, String str, CharSequence charSequence, boolean z) {
        long j;
        htc M = htc.M(kxc.class);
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
            charSequence = xo6.M0(2131750414, null);
        }
        M.n = charSequence;
        M.e = z;
        return M;
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        jxc jxcVar = (jxc) view;
        jxcVar.getClass();
        int i = l8c.s6;
        h8c h8cVar = jxcVar.f0;
        int u0 = l8c.u0(i, h8cVar);
        int u02 = l8c.u0(l8c.Rl, h8cVar);
        if (htcVar.e) {
            u0 = u02;
        }
        boolean z2 = true;
        jxcVar.e0 = true;
        jxcVar.U = u0;
        jxcVar.V = u02;
        if (htcVar.H != null) {
            z2 = false;
        }
        jxcVar.h0 = z2;
        if (z2 && jxcVar.g0 == null) {
            jxcVar.g0 = nxc.m(jxcVar.getContext(), h8cVar);
        }
        jxcVar.d(htcVar.H, htcVar.m, htcVar.n, z);
    }

    @Override
    public final boolean c(htc htcVar, htc htcVar2) {
        if (htcVar.y == htcVar2.y && htcVar.e == htcVar2.e && TextUtils.equals(htcVar.n, htcVar2.n)) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new jxc(context, h8cVar);
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        if (htcVar.y == htcVar2.y) {
            return true;
        }
        return false;
    }
}
