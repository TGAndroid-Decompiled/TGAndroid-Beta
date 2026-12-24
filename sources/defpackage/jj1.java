package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class jj1 implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final h8c d;
    public final long e;
    public final Context f;
    public final Object h;
    public final Object n;

    public jj1(int i, i01 i01Var, h8c h8cVar, LinearLayout linearLayout, long j, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.b = i;
        this.c = i01Var;
        this.d = h8cVar;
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
                i01 i01Var = (i01) obj2;
                om7 om7Var = (om7) obj;
                if (connectedbotstarref.revoked) {
                    int i = this.b;
                    TLRPC.User a2 = pq7.v1(i).a2(Long.valueOf(connectedbotstarref.bot_id));
                    if (a2 != null) {
                        pq7.v1(i).j3(a2, 0, true, new fj1(i01Var, this.f, i, this.e, this.d, (byte) 0));
                        return;
                    }
                    return;
                }
                om7Var.run();
                return;
            case 1:
                i01 i01Var2 = (i01) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj3;
                int i2 = this.b;
                gw0 g = gw0.g(i2);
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
                arrayList.add(0, hwc.h(i2).f());
                ViewGroup viewGroup = i01Var2.b;
                h8c h8cVar = this.d;
                g76 g76Var = new g76(viewGroup, h8cVar, linearLayout, false, false, true);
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
                            if (hh2.V(chat)) {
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
                    h8c h8cVar2 = h8cVar;
                    TL_payments.connectedBotStarRef connectedbotstarref3 = connectedbotstarref2;
                    g76Var.f(tLObject, z2, new dg(i2, j, i01Var2, h8cVar2, this.f, connectedbotstarref3));
                    connectedbotstarref2 = connectedbotstarref3;
                    i3 = i4;
                    h8cVar = h8cVar2;
                }
                g76Var.t = false;
                g76Var.s = (short) 0;
                g76Var.Y(5);
                g76Var.d0(cn.M(24.0f), 0.0f);
                g76Var.c0();
                return;
            default:
                tk7 tk7Var = (tk7) obj3;
                kyc kycVar = (kyc) obj;
                if (((yx1) obj2) != null && tk7Var.q1.h0) {
                    int i5 = this.b;
                    if (pq7.v1(i5).A2()) {
                        i5.b(i5);
                        return;
                    }
                    ygb v = ygb.v(i5, false);
                    if (v.e) {
                        jlVar = jl.m(v.m());
                    } else {
                        jlVar = null;
                    }
                    if (!tk7Var.l1 && (jlVar == null || jlVar.b < tk7Var.u1.b)) {
                        long a = tk7Var.u1.a();
                        long j2 = this.e;
                        new sib(this.f, this.d, a, 13, px4.h(i5, j2), null, j2).show();
                        return;
                    }
                    kycVar.a(new uk7(tk7Var.u1, tk7Var.v1));
                    tk7Var.dismiss();
                    return;
                }
                return;
        }
    }

    public jj1(tk7 tk7Var, yx1 yx1Var, int i, Context context, h8c h8cVar, long j, kyc kycVar) {
        this.h = tk7Var;
        this.c = yx1Var;
        this.b = i;
        this.f = context;
        this.d = h8cVar;
        this.e = j;
        this.n = kycVar;
    }

    public jj1(TL_payments.connectedBotStarRef connectedbotstarref, int i, i01 i01Var, Context context, long j, h8c h8cVar, om7 om7Var) {
        this.h = connectedbotstarref;
        this.b = i;
        this.c = i01Var;
        this.f = context;
        this.e = j;
        this.d = h8cVar;
        this.n = om7Var;
    }
}
