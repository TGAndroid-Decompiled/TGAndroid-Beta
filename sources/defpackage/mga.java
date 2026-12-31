package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
public final class mga implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public mga(l8b l8bVar, ArrayList arrayList, itd itdVar, int i) {
        this.a = (byte) 9;
        this.c = l8bVar;
        this.e = arrayList;
        this.d = itdVar;
        this.b = i;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mga.run():void");
    }

    public mga(qb9 qb9Var, int i, ArrayList arrayList, Serializable serializable, byte b) {
        this.a = b;
        this.c = qb9Var;
        this.b = i;
        this.e = arrayList;
        this.d = serializable;
    }

    public mga(int i, Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public mga(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public mga(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public mga(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
