package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class lh1 implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final ule d;
    public final long e;
    public final Context f;
    public final Object h;
    public final Object n;

    public lh1(int i, dz0 dz0Var, ule uleVar, LinearLayout linearLayout, long j, Context context, yzb yzbVar) {
        this.b = i;
        this.c = dz0Var;
        this.d = uleVar;
        this.n = linearLayout;
        this.e = j;
        this.f = context;
        this.h = yzbVar;
    }

    @Override
    public final void onClick(View view) {
        long j;
        boolean z;
        uk ukVar;
        byte b = this.a;
        Object obj = this.n;
        Object obj2 = this.c;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                yzb yzbVar = (yzb) obj3;
                dz0 dz0Var = (dz0) obj2;
                jg7 jg7Var = (jg7) obj;
                if (yzbVar.revoked) {
                    int i = this.b;
                    k2d b2 = mk7.w1(i).b2(Long.valueOf(yzbVar.bot_id));
                    if (b2 != null) {
                        mk7.w1(i).i3(b2, 0, true, new mh1(dz0Var, this.f, i, this.e, this.d, (byte) 0));
                        return;
                    }
                    return;
                }
                jg7Var.run();
                return;
            case 1:
                dz0 dz0Var2 = (dz0) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                yzb yzbVar2 = (yzb) obj3;
                int i2 = this.b;
                bv0 g = bv0.g(i2);
                g.n();
                g.o();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = g.j;
                if (arrayList2 != null) {
                    arrayList.addAll(arrayList2);
                }
                ArrayList arrayList3 = g.l;
                if (arrayList3 != null) {
                    arrayList.addAll(arrayList3);
                }
                arrayList.add(0, t9f.h(i2).f());
                ViewGroup viewGroup = dz0Var2.b;
                ule uleVar = this.d;
                h16 h16Var = new h16(viewGroup, uleVar, linearLayout, false, false, true);
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    TLObject tLObject = (TLObject) arrayList.get(i3);
                    if (tLObject instanceof k2d) {
                        j = ((k2d) tLObject).id;
                    } else {
                        if (tLObject instanceof bxb) {
                            bxb bxbVar = (bxb) tLObject;
                            if (qe2.V(bxbVar)) {
                                j = -bxbVar.id;
                            }
                        }
                        i3 = i4;
                    }
                    if (j == this.e) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ule uleVar2 = uleVar;
                    boolean z2 = z;
                    yzb yzbVar3 = yzbVar2;
                    uleVar = uleVar2;
                    h16Var.f(tLObject, z2, new tf(i2, j, dz0Var2, yzbVar3, uleVar2, this.f));
                    yzbVar2 = yzbVar3;
                    i3 = i4;
                }
                h16Var.t = false;
                h16Var.s = (short) 0;
                h16Var.Y(5);
                h16Var.d0(nm.M(24.0f), 0.0f);
                h16Var.c0();
                return;
            default:
                me7 me7Var = (me7) obj3;
                ubf ubfVar = (ubf) obj;
                if (((yv1) obj2) != null && me7Var.q1.h0) {
                    int i5 = this.b;
                    if (mk7.w1(i5).B2()) {
                        csg.b(i5);
                        return;
                    }
                    h7b v = h7b.v(i5, false);
                    if (v.e) {
                        ukVar = uk.m(v.m());
                    } else {
                        ukVar = null;
                    }
                    if (!me7Var.l1 && (ukVar == null || ukVar.b < me7Var.u1.b)) {
                        long a = me7Var.u1.a();
                        long j2 = this.e;
                        new a9b(this.f, this.d, a, 13, lt4.h(i5, j2), null, j2).show();
                        return;
                    }
                    ubfVar.a(new ne7(me7Var.u1, me7Var.v1));
                    me7Var.dismiss();
                    return;
                }
                return;
        }
    }

    public lh1(me7 me7Var, yv1 yv1Var, int i, Context context, ule uleVar, long j, ubf ubfVar) {
        this.h = me7Var;
        this.c = yv1Var;
        this.b = i;
        this.f = context;
        this.d = uleVar;
        this.e = j;
        this.n = ubfVar;
    }

    public lh1(yzb yzbVar, int i, dz0 dz0Var, Context context, long j, ule uleVar, jg7 jg7Var) {
        this.h = yzbVar;
        this.b = i;
        this.c = dz0Var;
        this.f = context;
        this.e = j;
        this.d = uleVar;
        this.n = jg7Var;
    }
}
