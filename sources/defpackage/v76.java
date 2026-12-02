package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class v76 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public v76(int i, TLRPC.TL_error tL_error, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 21;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tL_payments_assignPlayMarketTransaction;
    }

    private final void a() {
        l69 l69Var = (l69) this.c;
        ArrayList arrayList = l69Var.b;
        TLRPC.Message message = (TLRPC.Message) this.d;
        String str = (String) this.e;
        int i = l69Var.a;
        int i2 = message.flags & 1073741824;
        int i3 = this.b;
        if (i2 != 0) {
            k69 c = l69Var.c(message.quick_reply_shortcut_id);
            int i4 = es7.F1;
            if (c == null) {
                k69 k69Var = new k69();
                k69Var.a = message.quick_reply_shortcut_id;
                k69Var.d = message.id;
                t87 t87Var = new t87(i, message, false, true);
                k69Var.e = t87Var;
                t87Var.r0(false);
                if (str != null) {
                    k69Var.b = str;
                    l69Var.a(str);
                }
                k69Var.e.l(i3, str);
                k69Var.f = 1;
                arrayList.add(k69Var);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((k69) arrayList.get(i5)).c = i5;
                }
                pj7 a0 = pj7.a0(i);
                a0.a.c(new s49(a0, k69Var, (byte) 7));
                es7.f(i).k(i4, new Object[0]);
            } else {
                int i6 = c.d;
                int i7 = message.id;
                if (i6 == i7) {
                    c.d = i7;
                    t87 t87Var2 = new t87(i, message, false, true);
                    c.e = t87Var2;
                    t87Var2.r0(false);
                    l69Var.l();
                    es7.f(i).k(i4, new Object[0]);
                } else if ((message.flags & 32768) == 0) {
                    c.f++;
                    l69Var.l();
                    es7.f(i).k(i4, new Object[0]);
                }
            }
        }
        if (str == null && i3 == 0) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(message);
            pj7.a0(i).k1(arrayList2, true, true, false, ms3.q(i).l(), false, 5, message.quick_reply_shortcut_id);
            long e = ygc.h(i).e();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new t87(i, message, true, true));
            zg7.s1(i).y5(5, e, arrayList3);
        }
    }

    private final void b() {
        TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
        wu0 wu0Var = (wu0) this.d;
        TLRPC.User user = (TLRPC.User) this.e;
        if (userFull == null) {
            wu0Var.a(Boolean.FALSE, "cancelled");
        } else {
            bia.b(this.b, user, userFull, wu0Var);
        }
    }

    private final void c() {
        boolean z;
        int i;
        lia liaVar = (lia) this.c;
        hia hiaVar = (hia) this.e;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = liaVar.c;
        if (hiaVar != null) {
            z = true;
        } else {
            z = false;
        }
        liaVar.d = z;
        if (z && (i = this.b) >= 0 && i < arrayList2.size()) {
            liaVar.a++;
            ((kia) arrayList2.get(i)).c++;
            liaVar.g.edit().putInt(dn9.k(i, "score"), ((kia) arrayList2.get(i)).c).putInt("scoreall", liaVar.a).apply();
            liaVar.i = null;
        } else {
            liaVar.i = arrayList;
        }
        liaVar.e.a(hiaVar);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v76.run():void");
    }

    public v76(lia liaVar, hia hiaVar, int i, ArrayList arrayList) {
        this.a = (byte) 28;
        this.c = liaVar;
        this.e = hiaVar;
        this.b = i;
        this.d = arrayList;
    }

    public v76(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public v76(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public v76(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
