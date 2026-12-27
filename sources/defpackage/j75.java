package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class j75 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public j75(pl5 pl5Var, df dfVar, TLObject tLObject, zfd zfdVar, TLRPC.TL_error tL_error) {
        this.a = (byte) 6;
        this.c = pl5Var;
        this.e = dfVar;
        this.d = tLObject;
        this.f = zfdVar;
        this.b = tL_error;
    }

    private final void a() {
        kq7 kq7Var = (kq7) this.c;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        qo7 qo7Var = (qo7) this.b;
        kq7Var.q4(tL_messages_messages.users, true);
        kq7Var.j4(tL_messages_messages.chats, true);
        int i = ((vh7) arrayList.get(arrayList.size() - 1)).k.date;
        int i2 = 0;
        int i3 = 0;
        while (i2 < arrayList2.size()) {
            vh7 vh7Var = (vh7) arrayList2.get(i2);
            if (vh7Var.k.date < i) {
                break;
            }
            while (i3 < arrayList.size() && ((vh7) arrayList.get(i3)).k.date > vh7Var.k.date) {
                i3++;
            }
            arrayList.add(i3, vh7Var);
            i2++;
            i3++;
        }
        qo7Var.run();
    }

    private final void b() {
        kq7 kq7Var = (kq7) this.c;
        mmc mmcVar = (mmc) this.d;
        kq7Var.q4(mmcVar.users, false);
        kq7Var.j4(mmcVar.chats, false);
        kq7Var.getNotificationCenter().k(e38.Q0, (fv6) this.e, (fv6) this.f, (fv6) this.b, Boolean.FALSE);
    }

    private final void c() {
        ((nhe) this.c).a((ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f, (ArrayList) this.b);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j75.run():void");
    }

    public j75(h6b h6bVar, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error, TLMethod tLMethod, byte b) {
        this.a = b;
        this.c = h6bVar;
        this.d = tLObject;
        this.e = bundle;
        this.b = tL_error;
        this.f = tLMethod;
    }

    public j75(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = obj5;
    }

    public j75(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
