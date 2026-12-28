package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class kh1 implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final wie d;
    public final long e;
    public final Context f;
    public final Object h;
    public final Object n;

    public kh1(int i, dz0 dz0Var, wie wieVar, LinearLayout linearLayout, long j, Context context, qxb qxbVar) {
        this.b = i;
        this.c = dz0Var;
        this.d = wieVar;
        this.n = linearLayout;
        this.e = j;
        this.f = context;
        this.h = qxbVar;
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
                qxb qxbVar = (qxb) obj3;
                dz0 dz0Var = (dz0) obj2;
                cf7 cf7Var = (cf7) obj;
                if (qxbVar.revoked) {
                    int i = this.b;
                    qzc b2 = gj7.w1(i).b2(Long.valueOf(qxbVar.bot_id));
                    if (b2 != null) {
                        gj7.w1(i).k3(b2, 0, true, new lh1(dz0Var, this.f, i, this.e, this.d, (byte) 0));
                        return;
                    }
                    return;
                }
                cf7Var.run();
                return;
            case 1:
                dz0 dz0Var2 = (dz0) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                qxb qxbVar2 = (qxb) obj3;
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
                arrayList.add(0, b6f.h(i2).f());
                ViewGroup viewGroup = dz0Var2.b;
                wie wieVar = this.d;
                g16 g16Var = new g16(viewGroup, wieVar, linearLayout, false, false, true);
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    TLObject tLObject = (TLObject) arrayList.get(i3);
                    if (tLObject instanceof qzc) {
                        j = ((qzc) tLObject).id;
                    } else {
                        if (tLObject instanceof tub) {
                            tub tubVar = (tub) tLObject;
                            if (pe2.V(tubVar)) {
                                j = -tubVar.id;
                            }
                        }
                        i3 = i4;
                    }
                    if (j == this.e) {
                        z = true;
                    } else {
                        z = false;
                    }
                    wie wieVar2 = wieVar;
                    boolean z2 = z;
                    qxb qxbVar3 = qxbVar2;
                    wieVar = wieVar2;
                    g16Var.f(tLObject, z2, new tf(i2, j, dz0Var2, qxbVar3, wieVar2, this.f));
                    qxbVar2 = qxbVar3;
                    i3 = i4;
                }
                g16Var.t = false;
                g16Var.s = (short) 0;
                g16Var.Y(5);
                g16Var.d0(nm.M(24.0f), 0.0f);
                g16Var.c0();
                return;
            default:
                gd7 gd7Var = (gd7) obj3;
                d8f d8fVar = (d8f) obj;
                if (((yv1) obj2) != null && gd7Var.q1.h0) {
                    int i5 = this.b;
                    if (gj7.w1(i5).B2()) {
                        jog.b(i5);
                        return;
                    }
                    o5b v = o5b.v(i5, false);
                    if (v.e) {
                        ukVar = uk.m(v.m());
                    } else {
                        ukVar = null;
                    }
                    if (!gd7Var.l1 && (ukVar == null || ukVar.b < gd7Var.u1.b)) {
                        long a = gd7Var.u1.a();
                        long j2 = this.e;
                        new h7b(this.f, this.d, a, 13, kt4.h(i5, j2), null, j2).show();
                        return;
                    }
                    d8fVar.a(new hd7(gd7Var.u1, gd7Var.v1));
                    gd7Var.dismiss();
                    return;
                }
                return;
        }
    }

    public kh1(gd7 gd7Var, yv1 yv1Var, int i, Context context, wie wieVar, long j, d8f d8fVar) {
        this.h = gd7Var;
        this.c = yv1Var;
        this.b = i;
        this.f = context;
        this.d = wieVar;
        this.e = j;
        this.n = d8fVar;
    }

    public kh1(qxb qxbVar, int i, dz0 dz0Var, Context context, long j, wie wieVar, cf7 cf7Var) {
        this.h = qxbVar;
        this.b = i;
        this.c = dz0Var;
        this.f = context;
        this.e = j;
        this.d = wieVar;
        this.n = cf7Var;
    }
}
