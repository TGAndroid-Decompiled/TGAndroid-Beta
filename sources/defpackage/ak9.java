package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ak9 extends zef {
    public static final int b = 0;

    static {
        zef.h(new zef());
    }

    @Override
    public final void b(View view, aff affVar, boolean z, kgf kgfVar, pgf pgfVar) {
        z77 z77Var;
        f47 f47Var;
        bk9 bk9Var = (bk9) view;
        hm0 hm0Var = (hm0) affVar.H;
        bk9Var.a = hm0Var;
        bk9Var.W = (jm9) affVar.I;
        bk9Var.Q = rf6.a0;
        bk9Var.c(hm0Var);
        bk9Var.J.f();
        TLRPC.Document j = bk9Var.j();
        if (bk9Var.b0 != j) {
            bk9Var.b0 = j;
            if (j == null) {
                z77Var = null;
            } else {
                fac facVar = new fac();
                facVar.out = true;
                facVar.id = -Long.valueOf(j.id).hashCode();
                facVar.peer_id = new TLObject();
                ?? tLObject = new TLObject();
                facVar.from_id = tLObject;
                bnc bncVar = facVar.peer_id;
                int i = bk9Var.n;
                long e = zhf.h(i).e();
                bncVar.user_id = e;
                tLObject.user_id = e;
                facVar.date = (int) (System.currentTimeMillis() / 1000);
                facVar.message = "";
                mfc mfcVar = new mfc();
                facVar.media = mfcVar;
                mfcVar.flags |= 3;
                mfcVar.document = j;
                facVar.flags |= 768;
                hm0 hm0Var2 = bk9Var.a;
                if (hm0Var2 != null && (f47Var = hm0Var2.g) != null && !TextUtils.isEmpty(f47Var.e)) {
                    facVar.attachPath = bk9Var.a.g.e;
                }
                z77Var = new z77(i, facVar, false, true);
            }
            bk9Var.a0 = z77Var;
        }
        bk9Var.h(j);
        bk9Var.l();
        if (bk9Var.R) {
            bk9Var.n(false);
        }
        bk9Var.requestLayout();
        bk9Var.invalidate();
    }

    @Override
    public final View d(Context context, rb9 rb9Var, int i, wue wueVar) {
        bk9 bk9Var = new bk9(i, wueVar, context);
        bk9Var.setBackground(new wk9(ave.u0(ave.X5, wueVar)));
        bk9Var.d0 = true;
        return bk9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
