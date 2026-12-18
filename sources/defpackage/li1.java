package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class li1 implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final f6c d;
    public final long e;
    public final Context f;
    public final Object h;
    public final Object n;

    public li1(int i, jz0 jz0Var, f6c f6cVar, LinearLayout linearLayout, long j, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.b = i;
        this.c = jz0Var;
        this.d = f6cVar;
        this.n = linearLayout;
        this.e = j;
        this.f = context;
        this.h = connectedbotstarref;
    }

    @Override
    public final void onClick(View view) {
        long j;
        boolean z;
        jk jkVar;
        byte b = this.a;
        Object obj = this.n;
        Object obj2 = this.c;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj3;
                jz0 jz0Var = (jz0) obj2;
                tl7 tl7Var = (tl7) obj;
                if (connectedbotstarref.revoked) {
                    int i = this.b;
                    TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        ep7.s1(i).f3(X1, 0, true, new hi1(jz0Var, this.f, i, this.e, this.d, (byte) 0));
                        return;
                    }
                    return;
                }
                tl7Var.run();
                return;
            case 1:
                jz0 jz0Var2 = (jz0) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj3;
                int i2 = this.b;
                hv0 g = hv0.g(i2);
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
                arrayList.add(0, ztc.h(i2).f());
                ViewGroup viewGroup = jz0Var2.b;
                f6c f6cVar = this.d;
                y56 y56Var = new y56(viewGroup, f6cVar, linearLayout, false, false, true);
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
                            if (dg2.V(chat)) {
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
                    f6c f6cVar2 = f6cVar;
                    TL_payments.connectedBotStarRef connectedbotstarref3 = connectedbotstarref2;
                    y56Var.f(tLObject, z2, new cf(i2, j, jz0Var2, f6cVar2, this.f, connectedbotstarref3));
                    connectedbotstarref2 = connectedbotstarref3;
                    i3 = i4;
                    f6cVar = f6cVar2;
                }
                y56Var.t = false;
                y56Var.s = (short) 0;
                y56Var.Y(5);
                y56Var.d0(cm.M(24.0f), 0.0f);
                y56Var.c0();
                return;
            default:
                hj7 hj7Var = (hj7) obj3;
                yvc yvcVar = (yvc) obj;
                if (((zw1) obj2) != null && hj7Var.q1.h0) {
                    int i5 = this.b;
                    if (ep7.s1(i5).x2()) {
                        i5.b(i5);
                        return;
                    }
                    afb v = afb.v(i5, false);
                    if (v.e) {
                        jkVar = jk.m(v.m());
                    } else {
                        jkVar = null;
                    }
                    if (!hj7Var.l1 && (jkVar == null || jkVar.b < hj7Var.u1.b)) {
                        long a = hj7Var.u1.a();
                        long j2 = this.e;
                        new ugb(this.f, this.d, a, 13, lw4.h(i5, j2), null, j2).show();
                        return;
                    }
                    yvcVar.a(new ij7(hj7Var.u1, hj7Var.v1));
                    hj7Var.dismiss();
                    return;
                }
                return;
        }
    }

    public li1(hj7 hj7Var, zw1 zw1Var, int i, Context context, f6c f6cVar, long j, yvc yvcVar) {
        this.h = hj7Var;
        this.c = zw1Var;
        this.b = i;
        this.f = context;
        this.d = f6cVar;
        this.e = j;
        this.n = yvcVar;
    }

    public li1(TL_payments.connectedBotStarRef connectedbotstarref, int i, jz0 jz0Var, Context context, long j, f6c f6cVar, tl7 tl7Var) {
        this.h = connectedbotstarref;
        this.b = i;
        this.c = jz0Var;
        this.f = context;
        this.e = j;
        this.d = f6cVar;
        this.n = tl7Var;
    }
}
