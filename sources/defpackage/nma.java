package defpackage;

import android.content.Context;
public final class nma extends so3 {
    public final oma n;

    public nma(oma omaVar, Context context, int i, wie wieVar) {
        super(i, wieVar, context, true, true);
        this.n = omaVar;
    }

    @Override
    public final void t(kg9 kg9Var, int i) {
        tub tubVar;
        boolean z;
        String str;
        sm5 sm5Var = (sm5) kg9Var.a;
        rma rmaVar = this.n.O;
        qzc qzcVar = null;
        if (rmaVar.b2 || rmaVar.c2) {
            int i2 = aje.Wg;
            int i3 = aje.Og;
            cke.X(sm5Var.b, i2, null);
            sm5Var.L = i3;
            sm5Var.w.b(aje.v5, i3, aje.w5);
        }
        tsc tscVar = (tsc) sy6.e0(rmaVar.a).m1.get(i);
        cic cicVar = tscVar.peer;
        long j = cicVar.user_id;
        if (j != 0) {
            qzcVar = gj7.w1(rmaVar.a).b2(Long.valueOf(tscVar.peer.user_id));
            tubVar = null;
        } else {
            long j2 = cicVar.channel_id;
            if (j2 != 0) {
                j = -j2;
                tubVar = gj7.w1(rmaVar.a).O0(Long.valueOf(tscVar.peer.channel_id));
            } else {
                long j3 = cicVar.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    tubVar = gj7.w1(rmaVar.a).O0(Long.valueOf(tscVar.peer.chat_id));
                } else {
                    tubVar = null;
                    j = 0;
                }
            }
        }
        boolean z2 = false;
        if (j == sm5Var.getDialogId()) {
            z = true;
        } else {
            z = false;
        }
        sm5Var.setTag(Long.valueOf(j));
        if (qzcVar != null) {
            str = n6f.k(qzcVar, true);
        } else if (tubVar != null) {
            str = tubVar.title;
        } else {
            str = "";
        }
        sm5Var.a(j, true, str);
        if (rmaVar.O1.h(j) >= 0) {
            z2 = true;
        }
        if (sm5Var.x) {
            sm5Var.w.a(z2, z);
        }
    }
}
