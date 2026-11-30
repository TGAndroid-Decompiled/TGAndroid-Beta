package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class hg1 implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final kqb d;
    public final long e;
    public final Context f;
    public final Object h;
    public final Object n;

    public hg1(int i, nx0 nx0Var, kqb kqbVar, LinearLayout linearLayout, long j, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.b = i;
        this.c = nx0Var;
        this.d = kqbVar;
        this.n = linearLayout;
        this.e = j;
        this.f = context;
        this.h = connectedbotstarref;
    }

    @Override
    public final void onClick(View view) {
        long j;
        boolean z;
        nj njVar;
        byte b = this.a;
        Object obj = this.n;
        Object obj2 = this.c;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj3;
                nx0 nx0Var = (nx0) obj2;
                va7 va7Var = (va7) obj;
                if (connectedbotstarref.revoked) {
                    int i = this.b;
                    TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        ce7.s1(i).f3(X1, 0, true, new dg1(nx0Var, this.f, i, this.e, this.d, (byte) 0));
                        return;
                    }
                    return;
                }
                va7Var.run();
                return;
            case 1:
                nx0 nx0Var2 = (nx0) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj3;
                int i2 = this.b;
                kt0 g = kt0.g(i2);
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
                arrayList.add(0, pdc.h(i2).f());
                ViewGroup viewGroup = nx0Var2.b;
                kqb kqbVar = this.d;
                gv5 gv5Var = new gv5(viewGroup, kqbVar, linearLayout, false, false, true);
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
                            if (fd2.V(chat)) {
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
                    kqb kqbVar2 = kqbVar;
                    TL_payments.connectedBotStarRef connectedbotstarref3 = connectedbotstarref2;
                    gv5Var.f(tLObject, z2, new ge(i2, j, nx0Var2, kqbVar2, this.f, connectedbotstarref3));
                    connectedbotstarref2 = connectedbotstarref3;
                    i3 = i4;
                    kqbVar = kqbVar2;
                }
                gv5Var.t = false;
                gv5Var.s = (short) 0;
                gv5Var.Y(5);
                gv5Var.d0(gl.M(24.0f), 0.0f);
                gv5Var.c0();
                return;
            default:
                h87 h87Var = (h87) obj3;
                gfc gfcVar = (gfc) obj;
                if (((cv1) obj2) != null && h87Var.r1.e0) {
                    int i5 = this.b;
                    if (ce7.s1(i5).x2()) {
                        i5.b(i5);
                        return;
                    }
                    wza v = wza.v(i5, false);
                    if (v.e) {
                        njVar = nj.m(v.m());
                    } else {
                        njVar = null;
                    }
                    if (!h87Var.m1 && (njVar == null || njVar.b < h87Var.v1.b)) {
                        long a = h87Var.v1.a();
                        long j2 = this.e;
                        new r1b(this.f, this.d, a, 13, pp4.i(i5, j2), null, j2).show();
                        return;
                    }
                    gfcVar.a(new i87(h87Var.v1, h87Var.w1));
                    h87Var.dismiss();
                    return;
                }
                return;
        }
    }

    public hg1(h87 h87Var, cv1 cv1Var, int i, Context context, kqb kqbVar, long j, gfc gfcVar) {
        this.h = h87Var;
        this.c = cv1Var;
        this.b = i;
        this.f = context;
        this.d = kqbVar;
        this.e = j;
        this.n = gfcVar;
    }

    public hg1(TL_payments.connectedBotStarRef connectedbotstarref, int i, nx0 nx0Var, Context context, long j, kqb kqbVar, va7 va7Var) {
        this.h = connectedbotstarref;
        this.b = i;
        this.c = nx0Var;
        this.f = context;
        this.e = j;
        this.d = kqbVar;
        this.n = va7Var;
    }
}
