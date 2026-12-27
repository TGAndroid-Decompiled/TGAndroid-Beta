package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class tja implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public tja(bxa bxaVar, TLObject tLObject, Context context) {
        this.a = (byte) 12;
        this.b = bxaVar;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tja.run():void");
    }

    public tja(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
