package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class t05 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public t05(rd5 rd5Var, bf bfVar, TLObject tLObject, vje vjeVar, jxb jxbVar) {
        this.a = (byte) 6;
        this.c = rd5Var;
        this.e = bfVar;
        this.d = tLObject;
        this.f = vjeVar;
        this.b = jxbVar;
    }

    private final void a() {
        gg7 gg7Var = (gg7) this.c;
        rnd rndVar = (rnd) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        ne7 ne7Var = (ne7) this.b;
        gg7Var.o4(rndVar.users, true);
        gg7Var.h4(rndVar.chats, true);
        int i = ((z77) arrayList.get(arrayList.size() - 1)).k.date;
        int i2 = 0;
        int i3 = 0;
        while (i2 < arrayList2.size()) {
            z77 z77Var = (z77) arrayList2.get(i2);
            if (z77Var.k.date < i) {
                break;
            }
            while (i3 < arrayList.size() && ((z77) arrayList.get(i3)).k.date > z77Var.k.date) {
                i3++;
            }
            arrayList.add(i3, z77Var);
            i2++;
            i3++;
        }
        ne7Var.run();
    }

    private final void b() {
        gg7 gg7Var = (gg7) this.c;
        ond ondVar = (ond) this.d;
        gg7Var.o4(ondVar.users, false);
        gg7Var.h4(ondVar.chats, false);
        gg7Var.getNotificationCenter().k(ws7.Q0, (bm6) this.e, (bm6) this.f, (bm6) this.b, Boolean.FALSE);
    }

    private final void c() {
        ((vjf) this.c).a((ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f, (ArrayList) this.b);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t05.run():void");
    }

    public t05(iqa iqaVar, TLObject tLObject, Bundle bundle, jxb jxbVar, TLMethod tLMethod, byte b) {
        this.a = b;
        this.c = iqaVar;
        this.d = tLObject;
        this.e = bundle;
        this.b = jxbVar;
        this.f = tLMethod;
    }

    public t05(Object obj, jxb jxbVar, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = jxbVar;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public t05(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = obj5;
    }
}
