package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class c96 extends to9 {
    public final Context c;
    public final d96 d;

    public c96(d96 d96Var, Context context) {
        this.d = d96Var;
        this.c = context;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.r1.size();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        TLObject N0;
        String str;
        d96 d96Var = this.d;
        long F1 = fi7.F1((TLRPC.Peer) d96Var.r1.get(i));
        int i2 = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
        int i3 = d96Var.a;
        if (i2 > 0) {
            N0 = pq7.v1(i3).a2(Long.valueOf(F1));
            str = xo6.M0(2131742791, null);
        } else {
            N0 = pq7.v1(i3).N0(Long.valueOf(-F1));
            str = null;
        }
        int i4 = d96Var.u1;
        View view = vp9Var.a;
        boolean z = false;
        if (i4 == 0) {
            mxa mxaVar = (mxa) view;
            if (F1 == fi7.F1(d96Var.v1)) {
                z = true;
            }
            mxaVar.c(F1, z, null);
            return;
        }
        mp5 mp5Var = (mp5) view;
        if (i != b() - 1) {
            z = true;
        }
        mp5Var.e(N0, null, str, z);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        boolean z;
        View mp5Var;
        int i2 = this.d.u1;
        if (i2 == 0) {
            mp5Var = new mxa(2, null, this.c);
            mp5Var.setLayoutParams(new hp9(cn.M(80.0f), cn.M(100.0f)));
        } else {
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            mp5Var = new mp5(2, 0, null, this.c, false, z);
        }
        return new vp9(mp5Var);
    }

    @Override
    public final void y(vp9 vp9Var) {
        long j;
        vp9Var.b();
        long F1 = fi7.F1(this.d.v1);
        View view = vp9Var.a;
        boolean z = true;
        if (view instanceof mp5) {
            mp5 mp5Var = (mp5) view;
            Object object = mp5Var.getObject();
            if (object != null) {
                if (object instanceof TLRPC.Chat) {
                    j = -((TLRPC.Chat) object).id;
                } else {
                    j = ((TLRPC.User) object).id;
                }
            } else {
                j = 0;
            }
            if (F1 != j) {
                z = false;
            }
            mp5Var.c(z, false);
            return;
        }
        mxa mxaVar = (mxa) view;
        if (F1 != mxaVar.getCurrentDialog()) {
            z = false;
        }
        mxaVar.b(z, false);
    }
}
