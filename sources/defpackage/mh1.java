package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class mh1 implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final nvb d;
    public final long e;
    public final Context f;
    public final Object h;
    public final Object n;

    public mh1(int i, qy0 qy0Var, nvb nvbVar, LinearLayout linearLayout, long j, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.b = i;
        this.c = qy0Var;
        this.d = nvbVar;
        this.n = linearLayout;
        this.e = j;
        this.f = context;
        this.h = connectedbotstarref;
    }

    @Override
    public final void onClick(View view) {
        long j;
        boolean z;
        ck ckVar;
        byte b = this.a;
        Object obj = this.n;
        Object obj2 = this.c;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj3;
                qy0 qy0Var = (qy0) obj2;
                ie7 ie7Var = (ie7) obj;
                if (connectedbotstarref.revoked) {
                    int i = this.b;
                    TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        qh7.s1(i).f3(X1, 0, true, new ih1(qy0Var, this.f, i, this.e, this.d, (byte) 0));
                        return;
                    }
                    return;
                }
                ie7Var.run();
                return;
            case 1:
                qy0 qy0Var2 = (qy0) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj3;
                int i2 = this.b;
                ou0 g = ou0.g(i2);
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
                arrayList.add(0, uic.h(i2).f());
                ViewGroup viewGroup = qy0Var2.b;
                nvb nvbVar = this.d;
                sy5 sy5Var = new sy5(viewGroup, nvbVar, linearLayout, false, false, true);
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
                            if (se2.V(chat)) {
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
                    nvb nvbVar2 = nvbVar;
                    TL_payments.connectedBotStarRef connectedbotstarref3 = connectedbotstarref2;
                    sy5Var.f(tLObject, z2, new ve(i2, j, qy0Var2, nvbVar2, this.f, connectedbotstarref3));
                    connectedbotstarref2 = connectedbotstarref3;
                    i3 = i4;
                    nvbVar = nvbVar2;
                }
                sy5Var.t = false;
                sy5Var.s = (short) 0;
                sy5Var.Y(5);
                sy5Var.d0(ul.M(24.0f), 0.0f);
                sy5Var.c0();
                return;
            default:
                vb7 vb7Var = (vb7) obj3;
                mkc mkcVar = (mkc) obj;
                if (((gw1) obj2) != null && vb7Var.n1.e0) {
                    int i5 = this.b;
                    if (qh7.s1(i5).x2()) {
                        i5.b(i5);
                        return;
                    }
                    x4b v = x4b.v(i5, false);
                    if (v.e) {
                        ckVar = ck.m(v.m());
                    } else {
                        ckVar = null;
                    }
                    if (!vb7Var.i1 && (ckVar == null || ckVar.b < vb7Var.r1.b)) {
                        long a = vb7Var.r1.a();
                        long j2 = this.e;
                        new q6b(this.f, this.d, a, 13, vr4.i(i5, j2), null, j2).show();
                        return;
                    }
                    mkcVar.a(new wb7(vb7Var.r1, vb7Var.s1));
                    vb7Var.dismiss();
                    return;
                }
                return;
        }
    }

    public mh1(vb7 vb7Var, gw1 gw1Var, int i, Context context, nvb nvbVar, long j, mkc mkcVar) {
        this.h = vb7Var;
        this.c = gw1Var;
        this.b = i;
        this.f = context;
        this.d = nvbVar;
        this.e = j;
        this.n = mkcVar;
    }

    public mh1(TL_payments.connectedBotStarRef connectedbotstarref, int i, qy0 qy0Var, Context context, long j, nvb nvbVar, ie7 ie7Var) {
        this.h = connectedbotstarref;
        this.b = i;
        this.c = qy0Var;
        this.f = context;
        this.e = j;
        this.d = nvbVar;
        this.n = ie7Var;
    }
}
