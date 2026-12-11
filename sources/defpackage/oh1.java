package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class oh1 implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final ewb d;
    public final long e;
    public final Context f;
    public final Object h;
    public final Object n;

    public oh1(int i, vy0 vy0Var, ewb ewbVar, LinearLayout linearLayout, long j, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.b = i;
        this.c = vy0Var;
        this.d = ewbVar;
        this.n = linearLayout;
        this.e = j;
        this.f = context;
        this.h = connectedbotstarref;
    }

    @Override
    public final void onClick(View view) {
        long j;
        boolean z;
        hk hkVar;
        byte b = this.a;
        Object obj = this.n;
        Object obj2 = this.c;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj3;
                vy0 vy0Var = (vy0) obj2;
                bf7 bf7Var = (bf7) obj;
                if (connectedbotstarref.revoked) {
                    int i = this.b;
                    TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        li7.s1(i).f3(X1, 0, true, new kh1(vy0Var, this.f, i, this.e, this.d, (byte) 0));
                        return;
                    }
                    return;
                }
                bf7Var.run();
                return;
            case 1:
                vy0 vy0Var2 = (vy0) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj3;
                int i2 = this.b;
                tu0 g = tu0.g(i2);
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
                arrayList.add(0, djc.h(i2).f());
                ViewGroup viewGroup = vy0Var2.b;
                ewb ewbVar = this.d;
                uz5 uz5Var = new uz5(viewGroup, ewbVar, linearLayout, false, false, true);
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
                            if (ve2.V(chat)) {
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
                    ewb ewbVar2 = ewbVar;
                    TL_payments.connectedBotStarRef connectedbotstarref3 = connectedbotstarref2;
                    uz5Var.f(tLObject, z2, new af(i2, j, vy0Var2, ewbVar2, this.f, connectedbotstarref3));
                    connectedbotstarref2 = connectedbotstarref3;
                    i3 = i4;
                    ewbVar = ewbVar2;
                }
                uz5Var.t = false;
                uz5Var.s = (short) 0;
                uz5Var.Y(5);
                uz5Var.d0(am.M(24.0f), 0.0f);
                uz5Var.c0();
                return;
            default:
                oc7 oc7Var = (oc7) obj3;
                xkc xkcVar = (xkc) obj;
                if (((hw1) obj2) != null && oc7Var.n1.e0) {
                    int i5 = this.b;
                    if (li7.s1(i5).x2()) {
                        i5.b(i5);
                        return;
                    }
                    o5b v = o5b.v(i5, false);
                    if (v.e) {
                        hkVar = hk.m(v.m());
                    } else {
                        hkVar = null;
                    }
                    if (!oc7Var.i1 && (hkVar == null || hkVar.b < oc7Var.r1.b)) {
                        long a = oc7Var.r1.a();
                        long j2 = this.e;
                        new i7b(this.f, this.d, a, 13, zr4.i(i5, j2), null, j2).show();
                        return;
                    }
                    xkcVar.a(new pc7(oc7Var.r1, oc7Var.s1));
                    oc7Var.dismiss();
                    return;
                }
                return;
        }
    }

    public oh1(oc7 oc7Var, hw1 hw1Var, int i, Context context, ewb ewbVar, long j, xkc xkcVar) {
        this.h = oc7Var;
        this.c = hw1Var;
        this.b = i;
        this.f = context;
        this.d = ewbVar;
        this.e = j;
        this.n = xkcVar;
    }

    public oh1(TL_payments.connectedBotStarRef connectedbotstarref, int i, vy0 vy0Var, Context context, long j, ewb ewbVar, bf7 bf7Var) {
        this.h = connectedbotstarref;
        this.b = i;
        this.c = vy0Var;
        this.f = context;
        this.e = j;
        this.d = ewbVar;
        this.n = bf7Var;
    }
}
