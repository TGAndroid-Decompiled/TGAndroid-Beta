package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class i35 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public i35(mg5 mg5Var, ze zeVar, TLObject tLObject, x7e x7eVar, TLRPC.TL_error tL_error) {
        this.a = (byte) 6;
        this.c = mg5Var;
        this.e = zeVar;
        this.d = tLObject;
        this.f = x7eVar;
        this.b = tL_error;
    }

    private final void a() {
        gj7 gj7Var = (gj7) this.c;
        rcd rcdVar = (rcd) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ph7 ph7Var = (ph7) this.b;
        gj7Var.q4(rcdVar.users, true);
        gj7Var.j4(rcdVar.chats, true);
        int i = ((xa7) arrayList.get(arrayList.size() - 1)).k.date;
        int i2 = 0;
        int i3 = 0;
        while (i2 < arrayList2.size()) {
            xa7 xa7Var = (xa7) arrayList2.get(i2);
            if (xa7Var.k.date < i) {
                break;
            }
            while (i3 < arrayList.size() && ((xa7) arrayList.get(i3)).k.date > xa7Var.k.date) {
                i3++;
            }
            arrayList.add(i3, xa7Var);
            i2++;
            i3++;
        }
        ph7Var.run();
    }

    private final void b() {
        gj7 gj7Var = (gj7) this.c;
        ocd ocdVar = (ocd) this.d;
        gj7Var.q4(ocdVar.users, false);
        gj7Var.j4(ocdVar.chats, false);
        gj7Var.getNotificationCenter().k(yv7.Q0, (xo6) this.e, (xo6) this.f, (xo6) this.b, Boolean.FALSE);
    }

    private final void c() {
        ((a8f) this.c).a((ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f, (ArrayList) this.b);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i35.run():void");
    }

    public i35(fva fvaVar, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error, TLMethod tLMethod, byte b) {
        this.a = b;
        this.c = fvaVar;
        this.d = tLObject;
        this.e = bundle;
        this.b = tL_error;
        this.f = tLMethod;
    }

    public i35(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = obj5;
    }

    public i35(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
