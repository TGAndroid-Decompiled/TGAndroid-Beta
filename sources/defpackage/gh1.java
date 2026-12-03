package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class gh1 implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final rtb d;
    public final long e;
    public final Context f;
    public final Object h;
    public final Object n;

    public gh1(int i, ky0 ky0Var, rtb rtbVar, LinearLayout linearLayout, long j, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.b = i;
        this.c = ky0Var;
        this.d = rtbVar;
        this.n = linearLayout;
        this.e = j;
        this.f = context;
        this.h = connectedbotstarref;
    }

    @Override
    public final void onClick(View view) {
        long j;
        boolean z;
        vj vjVar;
        byte b = this.a;
        Object obj = this.n;
        Object obj2 = this.c;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj3;
                ky0 ky0Var = (ky0) obj2;
                qd7 qd7Var = (qd7) obj;
                if (connectedbotstarref.revoked) {
                    int i = this.b;
                    TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        yg7.s1(i).e3(X1, 0, true, new ch1(ky0Var, this.f, i, this.e, this.d, (byte) 0));
                        return;
                    }
                    return;
                }
                qd7Var.run();
                return;
            case 1:
                ky0 ky0Var2 = (ky0) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj3;
                int i2 = this.b;
                iu0 g = iu0.g(i2);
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
                arrayList.add(0, xgc.h(i2).f());
                ViewGroup viewGroup = ky0Var2.b;
                rtb rtbVar = this.d;
                by5 by5Var = new by5(viewGroup, rtbVar, linearLayout, false, false, true);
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
                            if (ne2.V(chat)) {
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
                    rtb rtbVar2 = rtbVar;
                    TL_payments.connectedBotStarRef connectedbotstarref3 = connectedbotstarref2;
                    by5Var.f(tLObject, z2, new oe(i2, j, ky0Var2, rtbVar2, this.f, connectedbotstarref3));
                    connectedbotstarref2 = connectedbotstarref3;
                    i3 = i4;
                    rtbVar = rtbVar2;
                }
                by5Var.t = false;
                by5Var.s = (short) 0;
                by5Var.Y(5);
                by5Var.d0(ol.M(24.0f), 0.0f);
                by5Var.c0();
                return;
            default:
                cb7 cb7Var = (cb7) obj3;
                pic picVar = (pic) obj;
                if (((bw1) obj2) != null && cb7Var.n1.e0) {
                    int i5 = this.b;
                    if (yg7.s1(i5).w2()) {
                        i5.b(i5);
                        return;
                    }
                    b3b v = b3b.v(i5, false);
                    if (v.e) {
                        vjVar = vj.m(v.m());
                    } else {
                        vjVar = null;
                    }
                    if (!cb7Var.i1 && (vjVar == null || vjVar.b < cb7Var.r1.b)) {
                        long a = cb7Var.r1.a();
                        long j2 = this.e;
                        new u4b(this.f, this.d, a, 13, jr4.i(i5, j2), null, j2).show();
                        return;
                    }
                    picVar.a(new db7(cb7Var.r1, cb7Var.s1));
                    cb7Var.dismiss();
                    return;
                }
                return;
        }
    }

    public gh1(cb7 cb7Var, bw1 bw1Var, int i, Context context, rtb rtbVar, long j, pic picVar) {
        this.h = cb7Var;
        this.c = bw1Var;
        this.b = i;
        this.f = context;
        this.d = rtbVar;
        this.e = j;
        this.n = picVar;
    }

    public gh1(TL_payments.connectedBotStarRef connectedbotstarref, int i, ky0 ky0Var, Context context, long j, rtb rtbVar, qd7 qd7Var) {
        this.h = connectedbotstarref;
        this.b = i;
        this.c = ky0Var;
        this.f = context;
        this.e = j;
        this.d = rtbVar;
        this.n = qd7Var;
    }
}
