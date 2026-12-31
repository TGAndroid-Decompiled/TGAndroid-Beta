package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.ui.PhotoViewer;
public final class ky7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ky7(fc8 fc8Var, jxb jxbVar, TLObject tLObject, boolean z) {
        this.a = (byte) 15;
        this.b = fc8Var;
        this.c = jxbVar;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky7.run():void");
    }

    public ky7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public ky7(PhotoViewer photoViewer, boolean[] zArr, yf8 yf8Var) {
        this.a = (byte) 18;
        this.c = photoViewer;
        this.b = zArr;
        this.d = yf8Var;
    }
}
