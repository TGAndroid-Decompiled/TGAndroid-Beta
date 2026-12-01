package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
public final class tg1 implements View.OnClickListener {
    public final byte a = 1;
    public final int b;
    public final Object c;
    public final ysb d;
    public final long e;
    public final Context f;
    public final Object h;
    public final Object n;

    public tg1(int i, yx0 yx0Var, ysb ysbVar, LinearLayout linearLayout, long j, Context context, TL_payments.connectedBotStarRef connectedbotstarref) {
        this.b = i;
        this.c = yx0Var;
        this.d = ysbVar;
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
                yx0 yx0Var = (yx0) obj2;
                yc7 yc7Var = (yc7) obj;
                if (connectedbotstarref.revoked) {
                    int i = this.b;
                    TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(connectedbotstarref.bot_id));
                    if (X1 != null) {
                        fg7.s1(i).f3(X1, 0, true, new pg1(yx0Var, this.f, i, this.e, this.d, (byte) 0));
                        return;
                    }
                    return;
                }
                yc7Var.run();
                return;
            case 1:
                yx0 yx0Var2 = (yx0) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                TL_payments.connectedBotStarRef connectedbotstarref2 = (TL_payments.connectedBotStarRef) obj3;
                int i2 = this.b;
                wt0 g = wt0.g(i2);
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
                arrayList.add(0, bgc.h(i2).f());
                ViewGroup viewGroup = yx0Var2.b;
                ysb ysbVar = this.d;
                ix5 ix5Var = new ix5(viewGroup, ysbVar, linearLayout, false, false, true);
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
                            if (ae2.V(chat)) {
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
                    ysb ysbVar2 = ysbVar;
                    TL_payments.connectedBotStarRef connectedbotstarref3 = connectedbotstarref2;
                    ix5Var.f(tLObject, z2, new ge(i2, j, yx0Var2, ysbVar2, this.f, connectedbotstarref3));
                    connectedbotstarref2 = connectedbotstarref3;
                    i3 = i4;
                    ysbVar = ysbVar2;
                }
                ix5Var.t = false;
                ix5Var.s = (short) 0;
                ix5Var.Y(5);
                ix5Var.d0(gl.M(24.0f), 0.0f);
                ix5Var.c0();
                return;
            default:
                ka7 ka7Var = (ka7) obj3;
                shc shcVar = (shc) obj;
                if (((ov1) obj2) != null && ka7Var.n1.e0) {
                    int i5 = this.b;
                    if (fg7.s1(i5).x2()) {
                        i5.b(i5);
                        return;
                    }
                    i2b v = i2b.v(i5, false);
                    if (v.e) {
                        njVar = nj.m(v.m());
                    } else {
                        njVar = null;
                    }
                    if (!ka7Var.i1 && (njVar == null || njVar.b < ka7Var.r1.b)) {
                        long a = ka7Var.r1.a();
                        long j2 = this.e;
                        new b4b(this.f, this.d, a, 13, rq4.i(i5, j2), null, j2).show();
                        return;
                    }
                    shcVar.a(new la7(ka7Var.r1, ka7Var.s1));
                    ka7Var.dismiss();
                    return;
                }
                return;
        }
    }

    public tg1(ka7 ka7Var, ov1 ov1Var, int i, Context context, ysb ysbVar, long j, shc shcVar) {
        this.h = ka7Var;
        this.c = ov1Var;
        this.b = i;
        this.f = context;
        this.d = ysbVar;
        this.e = j;
        this.n = shcVar;
    }

    public tg1(TL_payments.connectedBotStarRef connectedbotstarref, int i, yx0 yx0Var, Context context, long j, ysb ysbVar, yc7 yc7Var) {
        this.h = connectedbotstarref;
        this.b = i;
        this.c = yx0Var;
        this.f = context;
        this.e = j;
        this.d = ysbVar;
        this.n = yc7Var;
    }
}
