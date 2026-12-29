package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;
public class to3 extends bh9 {
    public final Context c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final ule h;

    public to3(int i, ule uleVar, Context context, boolean z, boolean z2) {
        this.e = z;
        this.c = context;
        this.d = i;
        this.f = z2;
        this.h = uleVar;
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return true;
    }

    @Override
    public final int b() {
        return zz6.e0(this.d).m1.size();
    }

    @Override
    public void t(ci9 ci9Var, int i) {
        bxb bxbVar;
        String str;
        um5 um5Var = (um5) ci9Var.a;
        int i2 = this.d;
        mvc mvcVar = (mvc) zz6.e0(i2).m1.get(i);
        new TLObject();
        ukc ukcVar = mvcVar.peer;
        long j = ukcVar.user_id;
        k2d k2dVar = null;
        if (j != 0) {
            k2dVar = mk7.w1(i2).b2(Long.valueOf(mvcVar.peer.user_id));
            bxbVar = null;
        } else {
            long j2 = ukcVar.channel_id;
            if (j2 != 0) {
                j = -j2;
                bxbVar = mk7.w1(i2).O0(Long.valueOf(mvcVar.peer.channel_id));
            } else {
                long j3 = ukcVar.chat_id;
                if (j3 != 0) {
                    j = -j3;
                    bxbVar = mk7.w1(i2).O0(Long.valueOf(mvcVar.peer.chat_id));
                } else {
                    j = 0;
                    bxbVar = null;
                }
            }
        }
        um5Var.setTag(Long.valueOf(j));
        if (k2dVar != null) {
            str = faf.k(k2dVar, true);
        } else if (bxbVar != null) {
            if (bxbVar.monoforum) {
                str = lt4.i(i2, bxbVar, false);
            } else {
                str = bxbVar.title;
            }
        } else {
            str = "";
        }
        um5Var.a(j, true, str);
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        um5 um5Var = new um5(this.h, this.c, this.e);
        if (this.f && !um5Var.y) {
            um5Var.y = true;
            ex7.f(um5Var.h).h(um5Var, ex7.o3, new fn3(um5Var, (byte) 18));
        }
        um5Var.setLayoutParams(new oh9(nm.M(80.0f), nm.M(86.0f)));
        return new ci9(um5Var);
    }
}
