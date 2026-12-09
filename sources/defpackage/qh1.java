package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class qh1 implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final iwb d;
    public final long e;
    public final Context f;
    public final Object h;
    public final Object n;

    public qh1(int i, vy0 vy0Var, iwb iwbVar, LinearLayout linearLayout, long j, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.b = i;
        this.c = vy0Var;
        this.d = iwbVar;
        this.n = linearLayout;
        this.e = j;
        this.f = context;
        this.h = connectedbotstarref;
    }

    @Override
    public final void onClick(View view) {
        long j;
        boolean z;
        ik ikVar;
        byte b = this.a;
        Object obj = this.n;
        Object obj2 = this.c;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj3;
                vy0 vy0Var = (vy0) obj2;
                nf7 nf7Var = (nf7) obj;
                if (connectedbotstarref.revoked) {
                    int i = this.b;
                    TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        xi7.s1(i).f3(X1, 0, true, new mh1(vy0Var, this.f, i, this.e, this.d, (byte) 0));
                        return;
                    }
                    return;
                }
                nf7Var.run();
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
                arrayList.add(0, njc.h(i2).f());
                ViewGroup viewGroup = vy0Var2.b;
                iwb iwbVar = this.d;
                wz5 wz5Var = new wz5(viewGroup, iwbVar, linearLayout, false, false, true);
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
                            if (we2.V(chat)) {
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
                    iwb iwbVar2 = iwbVar;
                    TL_payments.connectedBotStarRef connectedbotstarref3 = connectedbotstarref2;
                    wz5Var.f(tLObject, z2, new bf(i2, j, vy0Var2, iwbVar2, this.f, connectedbotstarref3));
                    connectedbotstarref2 = connectedbotstarref3;
                    i3 = i4;
                    iwbVar = iwbVar2;
                }
                wz5Var.t = false;
                wz5Var.s = (short) 0;
                wz5Var.Y(5);
                wz5Var.d0(bm.M(24.0f), 0.0f);
                wz5Var.c0();
                return;
            default:
                ad7 ad7Var = (ad7) obj3;
                glc glcVar = (glc) obj;
                if (((kw1) obj2) != null && ad7Var.n1.e0) {
                    int i5 = this.b;
                    if (xi7.s1(i5).x2()) {
                        i5.b(i5);
                        return;
                    }
                    s5b v = s5b.v(i5, false);
                    if (v.e) {
                        ikVar = ik.m(v.m());
                    } else {
                        ikVar = null;
                    }
                    if (!ad7Var.i1 && (ikVar == null || ikVar.b < ad7Var.r1.b)) {
                        long a = ad7Var.r1.a();
                        long j2 = this.e;
                        new m7b(this.f, this.d, a, 13, bs4.i(i5, j2), null, j2).show();
                        return;
                    }
                    glcVar.a(new bd7(ad7Var.r1, ad7Var.s1));
                    ad7Var.dismiss();
                    return;
                }
                return;
        }
    }

    public qh1(ad7 ad7Var, kw1 kw1Var, int i, Context context, iwb iwbVar, long j, glc glcVar) {
        this.h = ad7Var;
        this.c = kw1Var;
        this.b = i;
        this.f = context;
        this.d = iwbVar;
        this.e = j;
        this.n = glcVar;
    }

    public qh1(TL_payments.connectedBotStarRef connectedbotstarref, int i, vy0 vy0Var, Context context, long j, iwb iwbVar, nf7 nf7Var) {
        this.h = connectedbotstarref;
        this.b = i;
        this.c = vy0Var;
        this.f = context;
        this.e = j;
        this.d = iwbVar;
        this.n = nf7Var;
    }
}
