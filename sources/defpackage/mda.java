package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class mda implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public mda(rma rmaVar, TLObject tLObject, Context context) {
        this.a = (byte) 9;
        this.b = rmaVar;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mda.run():void");
    }

    public mda(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
