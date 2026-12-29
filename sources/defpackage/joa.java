package defpackage;

import android.content.Context;
public final class joa extends to3 {
    public final koa n;

    public joa(koa koaVar, Context context, int i, ule uleVar) {
        super(i, uleVar, context, true, true);
        this.n = koaVar;
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        bxb bxbVar;
        boolean z;
        String str;
        um5 um5Var = (um5) ci9Var.a;
        noa noaVar = this.n.O;
        k2d k2dVar = null;
        if (noaVar.b2 || noaVar.c2) {
            int i2 = yle.Wg;
            int i3 = yle.Og;
            ane.X(um5Var.b, i2, null);
            um5Var.L = i3;
            um5Var.w.b(yle.v5, i3, yle.w5);
        }
        mvc mvcVar = (mvc) zz6.e0(noaVar.a).m1.get(i);
        ukc ukcVar = mvcVar.peer;
        long j = ukcVar.user_id;
        if (j != 0) {
            k2dVar = mk7.w1(noaVar.a).b2(Long.valueOf(mvcVar.peer.user_id));
            bxbVar = null;
        } else {
            long j2 = ukcVar.channel_id;
            if (j2 != 0) {
                j = -j2;
                bxbVar = mk7.w1(noaVar.a).O0(Long.valueOf(mvcVar.peer.channel_id));
            } else {
                long j3 = ukcVar.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    bxbVar = mk7.w1(noaVar.a).O0(Long.valueOf(mvcVar.peer.chat_id));
                } else {
                    bxbVar = null;
                    j = 0;
                }
            }
        }
        boolean z2 = false;
        if (j == um5Var.getDialogId()) {
            z = true;
        } else {
            z = false;
        }
        um5Var.setTag(Long.valueOf(j));
        if (k2dVar != null) {
            str = faf.k(k2dVar, true);
        } else if (bxbVar != null) {
            str = bxbVar.title;
        } else {
            str = "";
        }
        um5Var.a(j, true, str);
        if (noaVar.O1.h(j) >= 0) {
            z2 = true;
        }
        if (um5Var.x) {
            um5Var.w.a(z2, z);
        }
    }
}
