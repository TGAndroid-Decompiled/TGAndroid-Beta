package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class iw8 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public iw8(String str, nkc nkcVar, e eVar, mkc mkcVar) {
        this.a = (byte) 7;
        this.d = str;
        this.b = nkcVar;
        this.c = eVar;
        this.e = mkcVar;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iw8.run():void");
    }

    public iw8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public iw8(ut7 ut7Var, TLObject tLObject, Object obj, String str, byte b) {
        this.a = b;
        this.b = ut7Var;
        this.c = tLObject;
        this.e = obj;
        this.d = str;
    }
}
