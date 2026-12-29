package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class j35 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public j35(og5 og5Var, ze zeVar, TLObject tLObject, uae uaeVar, TLRPC.TL_error tL_error) {
        this.a = (byte) 6;
        this.c = og5Var;
        this.e = zeVar;
        this.d = tLObject;
        this.f = uaeVar;
        this.b = tL_error;
    }

    private final void a() {
        mk7 mk7Var = (mk7) this.c;
        kfd kfdVar = (kfd) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ui7 ui7Var = (ui7) this.b;
        mk7Var.o4(kfdVar.users, true);
        mk7Var.h4(kfdVar.chats, true);
        int i = ((dc7) arrayList.get(arrayList.size() - 1)).k.date;
        int i2 = 0;
        int i3 = 0;
        while (i2 < arrayList2.size()) {
            dc7 dc7Var = (dc7) arrayList2.get(i2);
            if (dc7Var.k.date < i) {
                break;
            }
            while (i3 < arrayList.size() && ((dc7) arrayList.get(i3)).k.date > dc7Var.k.date) {
                i3++;
            }
            arrayList.add(i3, dc7Var);
            i2++;
            i3++;
        }
        ui7Var.run();
    }

    private final void b() {
        mk7 mk7Var = (mk7) this.c;
        hfd hfdVar = (hfd) this.d;
        mk7Var.o4(hfdVar.users, false);
        mk7Var.h4(hfdVar.chats, false);
        mk7Var.getNotificationCenter().k(ex7.Q0, (sp6) this.e, (sp6) this.f, (sp6) this.b, Boolean.FALSE);
    }

    private final void c() {
        ((rbf) this.c).a((ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f, (ArrayList) this.b);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j35.run():void");
    }

    public j35(axa axaVar, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error, TLMethod tLMethod, byte b) {
        this.a = b;
        this.c = axaVar;
        this.d = tLObject;
        this.e = bundle;
        this.b = tL_error;
        this.f = tLMethod;
    }

    public j35(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = obj5;
    }

    public j35(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
