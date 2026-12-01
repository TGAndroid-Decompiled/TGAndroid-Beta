package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class a76 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public a76(int i, TLRPC.TL_error tL_error, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 21;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tL_payments_assignPlayMarketTransaction;
    }

    private final void a() {
        t59 t59Var = (t59) this.c;
        ArrayList arrayList = t59Var.b;
        TLRPC.Message message = (TLRPC.Message) this.d;
        String str = (String) this.e;
        int i = t59Var.a;
        int i2 = message.flags & 1073741824;
        int i3 = this.b;
        if (i2 != 0) {
            s59 c = t59Var.c(message.quick_reply_shortcut_id);
            int i4 = or7.F1;
            if (c == null) {
                s59 s59Var = new s59();
                s59Var.a = message.quick_reply_shortcut_id;
                s59Var.d = message.id;
                z77 z77Var = new z77(i, message, false, true);
                s59Var.e = z77Var;
                z77Var.r0(false);
                if (str != null) {
                    s59Var.b = str;
                    t59Var.a(str);
                }
                s59Var.e.l(i3, str);
                s59Var.f = 1;
                arrayList.add(s59Var);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((s59) arrayList.get(i5)).c = i5;
                }
                vi7 a0 = vi7.a0(i);
                a0.a.c(new b49(a0, s59Var, (byte) 7));
                or7.f(i).k(i4, new Object[0]);
            } else {
                int i6 = c.d;
                int i7 = message.id;
                if (i6 == i7) {
                    c.d = i7;
                    z77 z77Var2 = new z77(i, message, false, true);
                    c.e = z77Var2;
                    z77Var2.r0(false);
                    t59Var.l();
                    or7.f(i).k(i4, new Object[0]);
                } else if ((message.flags & 32768) == 0) {
                    c.f++;
                    t59Var.l();
                    or7.f(i).k(i4, new Object[0]);
                }
            }
        }
        if (str == null && i3 == 0) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(message);
            vi7.a0(i).k1(arrayList2, true, true, false, sr3.q(i).l(), false, 5, message.quick_reply_shortcut_id);
            long e = dgc.h(i).e();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new z77(i, message, true, true));
            fg7.s1(i).z5(5, e, arrayList3);
        }
    }

    private final void b() {
        TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
        ku0 ku0Var = (ku0) this.d;
        TLRPC.User user = (TLRPC.User) this.e;
        if (userFull == null) {
            ku0Var.a(Boolean.FALSE, "cancelled");
        } else {
            mha.b(this.b, user, userFull, ku0Var);
        }
    }

    private final void c() {
        boolean z;
        int i;
        vha vhaVar = (vha) this.c;
        rha rhaVar = (rha) this.e;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = vhaVar.c;
        if (rhaVar != null) {
            z = true;
        } else {
            z = false;
        }
        vhaVar.d = z;
        if (z && (i = this.b) >= 0 && i < arrayList2.size()) {
            vhaVar.a++;
            ((uha) arrayList2.get(i)).c++;
            vhaVar.g.edit().putInt(nm9.j(i, "score"), ((uha) arrayList2.get(i)).c).putInt("scoreall", vhaVar.a).apply();
            vhaVar.i = null;
        } else {
            vhaVar.i = arrayList;
        }
        vhaVar.e.a(rhaVar);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a76.run():void");
    }

    public a76(vha vhaVar, rha rhaVar, int i, ArrayList arrayList) {
        this.a = (byte) 28;
        this.c = vhaVar;
        this.e = rhaVar;
        this.b = i;
        this.d = arrayList;
    }

    public a76(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public a76(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public a76(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
