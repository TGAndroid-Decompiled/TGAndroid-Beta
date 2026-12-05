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
    public final hvb d;
    public final long e;
    public final Context f;
    public final Object h;
    public final Object n;

    public gh1(int i, ly0 ly0Var, hvb hvbVar, LinearLayout linearLayout, long j, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.b = i;
        this.c = ly0Var;
        this.d = hvbVar;
        this.n = linearLayout;
        this.e = j;
        this.f = context;
        this.h = connectedbotstarref;
    }

    @Override
    public final void onClick(View view) {
        long j;
        boolean z;
        wj wjVar;
        byte b = this.a;
        Object obj = this.n;
        Object obj2 = this.c;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj3;
                ly0 ly0Var = (ly0) obj2;
                ed7 ed7Var = (ed7) obj;
                if (connectedbotstarref.revoked) {
                    int i = this.b;
                    TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        kh7.s1(i).f3(X1, 0, true, new ch1(ly0Var, this.f, i, this.e, this.d, (byte) 0));
                        return;
                    }
                    return;
                }
                ed7Var.run();
                return;
            case 1:
                ly0 ly0Var2 = (ly0) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj3;
                int i2 = this.b;
                ju0 g = ju0.g(i2);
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
                arrayList.add(0, nic.h(i2).f());
                ViewGroup viewGroup = ly0Var2.b;
                hvb hvbVar = this.d;
                ny5 ny5Var = new ny5(viewGroup, hvbVar, linearLayout, false, false, true);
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
                    hvb hvbVar2 = hvbVar;
                    TL_payments.connectedBotStarRef connectedbotstarref3 = connectedbotstarref2;
                    ny5Var.f(tLObject, z2, new pe(i2, j, ly0Var2, hvbVar2, this.f, connectedbotstarref3));
                    connectedbotstarref2 = connectedbotstarref3;
                    i3 = i4;
                    hvbVar = hvbVar2;
                }
                ny5Var.t = false;
                ny5Var.s = (short) 0;
                ny5Var.Y(5);
                ny5Var.d0(pl.M(24.0f), 0.0f);
                ny5Var.c0();
                return;
            default:
                pb7 pb7Var = (pb7) obj3;
                fkc fkcVar = (fkc) obj;
                if (((bw1) obj2) != null && pb7Var.n1.e0) {
                    int i5 = this.b;
                    if (kh7.s1(i5).x2()) {
                        i5.b(i5);
                        return;
                    }
                    o4b v = o4b.v(i5, false);
                    if (v.e) {
                        wjVar = wj.m(v.m());
                    } else {
                        wjVar = null;
                    }
                    if (!pb7Var.i1 && (wjVar == null || wjVar.b < pb7Var.r1.b)) {
                        long a = pb7Var.r1.a();
                        long j2 = this.e;
                        new h6b(this.f, this.d, a, 13, tr4.i(i5, j2), null, j2).show();
                        return;
                    }
                    fkcVar.a(new qb7(pb7Var.r1, pb7Var.s1));
                    pb7Var.dismiss();
                    return;
                }
                return;
        }
    }

    public gh1(pb7 pb7Var, bw1 bw1Var, int i, Context context, hvb hvbVar, long j, fkc fkcVar) {
        this.h = pb7Var;
        this.c = bw1Var;
        this.b = i;
        this.f = context;
        this.d = hvbVar;
        this.e = j;
        this.n = fkcVar;
    }

    public gh1(TL_payments.connectedBotStarRef connectedbotstarref, int i, ly0 ly0Var, Context context, long j, hvb hvbVar, ed7 ed7Var) {
        this.h = connectedbotstarref;
        this.b = i;
        this.c = ly0Var;
        this.f = context;
        this.e = j;
        this.d = hvbVar;
        this.n = ed7Var;
    }
}
