package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class u76 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public u76(int i, TLRPC.TL_error tL_error, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 21;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tL_payments_assignPlayMarketTransaction;
    }

    private final void a() {
        k69 k69Var = (k69) this.c;
        ArrayList arrayList = k69Var.b;
        TLRPC.Message message = (TLRPC.Message) this.d;
        String str = (String) this.e;
        int i = k69Var.a;
        int i2 = message.flags & 1073741824;
        int i3 = this.b;
        if (i2 != 0) {
            j69 c = k69Var.c(message.quick_reply_shortcut_id);
            int i4 = ds7.F1;
            if (c == null) {
                j69 j69Var = new j69();
                j69Var.a = message.quick_reply_shortcut_id;
                j69Var.d = message.id;
                s87 s87Var = new s87(i, message, false, true);
                j69Var.e = s87Var;
                s87Var.r0(false);
                if (str != null) {
                    j69Var.b = str;
                    k69Var.a(str);
                }
                j69Var.e.l(i3, str);
                j69Var.f = 1;
                arrayList.add(j69Var);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((j69) arrayList.get(i5)).c = i5;
                }
                oj7 a0 = oj7.a0(i);
                a0.a.c(new r49(a0, j69Var, (byte) 7));
                ds7.f(i).k(i4, new Object[0]);
            } else {
                int i6 = c.d;
                int i7 = message.id;
                if (i6 == i7) {
                    c.d = i7;
                    s87 s87Var2 = new s87(i, message, false, true);
                    c.e = s87Var2;
                    s87Var2.r0(false);
                    k69Var.l();
                    ds7.f(i).k(i4, new Object[0]);
                } else if ((message.flags & 32768) == 0) {
                    c.f++;
                    k69Var.l();
                    ds7.f(i).k(i4, new Object[0]);
                }
            }
        }
        if (str == null && i3 == 0) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(message);
            oj7.a0(i).k1(arrayList2, true, true, false, ms3.q(i).l(), false, 5, message.quick_reply_shortcut_id);
            long e = xgc.h(i).e();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new s87(i, message, true, true));
            yg7.s1(i).y5(5, e, arrayList3);
        }
    }

    private final void b() {
        TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
        wu0 wu0Var = (wu0) this.d;
        TLRPC.User user = (TLRPC.User) this.e;
        if (userFull == null) {
            wu0Var.a(Boolean.FALSE, "cancelled");
        } else {
            aia.b(this.b, user, userFull, wu0Var);
        }
    }

    private final void c() {
        boolean z;
        int i;
        kia kiaVar = (kia) this.c;
        gia giaVar = (gia) this.e;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = kiaVar.c;
        if (giaVar != null) {
            z = true;
        } else {
            z = false;
        }
        kiaVar.d = z;
        if (z && (i = this.b) >= 0 && i < arrayList2.size()) {
            kiaVar.a++;
            ((jia) arrayList2.get(i)).c++;
            kiaVar.g.edit().putInt(cn9.k(i, "score"), ((jia) arrayList2.get(i)).c).putInt("scoreall", kiaVar.a).apply();
            kiaVar.i = null;
        } else {
            kiaVar.i = arrayList;
        }
        kiaVar.e.a(giaVar);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u76.run():void");
    }

    public u76(kia kiaVar, gia giaVar, int i, ArrayList arrayList) {
        this.a = (byte) 28;
        this.c = kiaVar;
        this.e = giaVar;
        this.b = i;
        this.d = arrayList;
    }

    public u76(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public u76(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public u76(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
