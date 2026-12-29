package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pp9 extends u6f {
    public static final int b = 0;

    static {
        u6f.h(new u6f());
    }

    @Override
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        dc7 dc7Var;
        c87 c87Var;
        qp9 qp9Var = (qp9) view;
        nm0 nm0Var = (nm0) v6fVar.H;
        qp9Var.a = nm0Var;
        qp9Var.W = (as9) v6fVar.I;
        qp9Var.Q = fj6.a0;
        qp9Var.c(nm0Var);
        qp9Var.J.b();
        TLRPC.Document i = qp9Var.i();
        if (qp9Var.b0 != i) {
            qp9Var.b0 = i;
            if (i == null) {
                dc7Var = null;
            } else {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.out = true;
                tL_message.id = -Long.valueOf(i.id).hashCode();
                tL_message.peer_id = new TLObject();
                ?? tLObject = new TLObject();
                tL_message.from_id = tLObject;
                ukc ukcVar = tL_message.peer_id;
                int i2 = qp9Var.n;
                long e = t9f.h(i2).e();
                ukcVar.user_id = e;
                tLObject.user_id = e;
                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                tL_message.message = "";
                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                tL_message.media = tL_messageMediaDocument;
                tL_messageMediaDocument.flags |= 3;
                tL_messageMediaDocument.document = i;
                tL_message.flags |= 768;
                nm0 nm0Var2 = qp9Var.a;
                if (nm0Var2 != null && (c87Var = nm0Var2.g) != null && !TextUtils.isEmpty(c87Var.e)) {
                    tL_message.attachPath = qp9Var.a.g.e;
                }
                dc7Var = new dc7(i2, tL_message, false, true);
            }
            qp9Var.a0 = dc7Var;
        }
        qp9Var.g(i);
        qp9Var.l();
        if (qp9Var.R) {
            qp9Var.m(false);
        }
        qp9Var.requestLayout();
        qp9Var.invalidate();
    }

    @Override
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        qp9 qp9Var = new qp9(i, uleVar, context);
        qp9Var.setBackground(new nq9(yle.u0(yle.X5, uleVar)));
        qp9Var.d0 = true;
        return qp9Var;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
