package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class pg implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public pg(w61 w61Var, TLObject tLObject, dz0[] dz0VarArr, ule uleVar, int i, lyd lydVar) {
        this.a = (byte) 12;
        this.c = w61Var;
        this.d = tLObject;
        this.e = dz0VarArr;
        this.h = uleVar;
        this.b = i;
        this.f = lydVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg.run():void");
    }

    public pg(xhb xhbVar, TLObject tLObject, Object obj, ArrayList arrayList, boolean[] zArr, int i) {
        this.a = (byte) 13;
        this.c = xhbVar;
        this.d = tLObject;
        this.e = obj;
        this.f = arrayList;
        this.h = zArr;
        this.b = i;
    }

    public pg(Object obj, int i, TLObject tLObject, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = tLObject;
        this.e = obj2;
        this.f = obj3;
        this.h = obj4;
    }

    public pg(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
    }

    public pg(Object obj, Object obj2, Object obj3, int i, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
        this.h = obj5;
    }

    public pg(Object obj, Object obj2, Object obj3, Object obj4, int i, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
        this.h = obj5;
    }

    public pg(TLObject tLObject, int i, ze zeVar, Context context, ule uleVar, bj5 bj5Var) {
        this.a = (byte) 4;
        this.c = tLObject;
        this.b = i;
        this.d = zeVar;
        this.e = context;
        this.h = uleVar;
        this.f = bj5Var;
    }
}
