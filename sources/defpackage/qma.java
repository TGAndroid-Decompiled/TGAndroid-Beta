package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLObject;
public final class qma implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public qma(tpa tpaVar, TLObject tLObject, Context context) {
        this.a = (byte) 1;
        this.b = tpaVar;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qma.run():void");
    }

    public qma(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
