package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class hj1 implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final z6c d;
    public final long e;
    public final Context f;
    public final Object h;
    public final Object n;

    public hj1(int i, h01 h01Var, z6c z6cVar, LinearLayout linearLayout, long j, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.b = i;
        this.c = h01Var;
        this.d = z6cVar;
        this.n = linearLayout;
        this.e = j;
        this.f = context;
        this.h = connectedbotstarref;
    }

    @Override
    public final void onClick(View view) {
        long j;
        boolean z;
        jl jlVar;
        byte b = this.a;
        Object obj = this.n;
        Object obj2 = this.c;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj3;
                h01 h01Var = (h01) obj2;
                xl7 xl7Var = (xl7) obj;
                if (connectedbotstarref.revoked) {
                    int i = this.b;
                    TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(connectedbotstarref.bot_id));
                    if (b2 != null) {
                        cq7.w1(i).k3(b2, 0, true, new dj1(h01Var, this.f, i, this.e, this.d, (byte) 0));
                        return;
                    }
                    return;
                }
                xl7Var.run();
                return;
            case 1:
                h01 h01Var2 = (h01) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj3;
                int i2 = this.b;
                fw0 g = fw0.g(i2);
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
                arrayList.add(0, yuc.h(i2).f());
                ViewGroup viewGroup = h01Var2.b;
                z6c z6cVar = this.d;
                d76 d76Var = new d76(viewGroup, z6cVar, linearLayout, false, false, true);
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    TLObject tLObject = (TLObject) arrayList.get(i3);
                    if (tLObject instanceof TLRPC.User) {
                        j = ((TLRPC.User) tLObject).id;
                    } else {
                        if (tLObject instanceof TLRPC.Chat) {
                            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
                            if (fh2.V(chat)) {
                                j = -chat.id;
                            }
                        }
                        i3 = i4;
                    }
                    if (j == this.e) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean z2 = z;
                    z6c z6cVar2 = z6cVar;
                    TL_payments.connectedBotStarRef connectedbotstarref3 = connectedbotstarref2;
                    d76Var.f(tLObject, z2, new dg(i2, j, h01Var2, z6cVar2, this.f, connectedbotstarref3));
                    connectedbotstarref2 = connectedbotstarref3;
                    i3 = i4;
                    z6cVar = z6cVar2;
                }
                d76Var.t = false;
                d76Var.s = (short) 0;
                d76Var.Y(5);
                d76Var.d0(cn.M(24.0f), 0.0f);
                d76Var.c0();
                return;
            default:
                ek7 ek7Var = (ek7) obj3;
                cxc cxcVar = (cxc) obj;
                if (((wx1) obj2) != null && ek7Var.q1.h0) {
                    int i5 = this.b;
                    if (cq7.w1(i5).B2()) {
                        i5.b(i5);
                        return;
                    }
                    zfb v = zfb.v(i5, false);
                    if (v.e) {
                        jlVar = jl.m(v.m());
                    } else {
                        jlVar = null;
                    }
                    if (!ek7Var.l1 && (jlVar == null || jlVar.b < ek7Var.u1.b)) {
                        long a = ek7Var.u1.a();
                        long j2 = this.e;
                        new thb(this.f, this.d, a, 13, nx4.h(i5, j2), null, j2).show();
                        return;
                    }
                    cxcVar.a(new fk7(ek7Var.u1, ek7Var.v1));
                    ek7Var.dismiss();
                    return;
                }
                return;
        }
    }

    public hj1(ek7 ek7Var, wx1 wx1Var, int i, Context context, z6c z6cVar, long j, cxc cxcVar) {
        this.h = ek7Var;
        this.c = wx1Var;
        this.b = i;
        this.f = context;
        this.d = z6cVar;
        this.e = j;
        this.n = cxcVar;
    }

    public hj1(TL_payments.connectedBotStarRef connectedbotstarref, int i, h01 h01Var, Context context, long j, z6c z6cVar, xl7 xl7Var) {
        this.h = connectedbotstarref;
        this.b = i;
        this.c = h01Var;
        this.f = context;
        this.e = j;
        this.d = z6cVar;
        this.n = xl7Var;
    }
}
