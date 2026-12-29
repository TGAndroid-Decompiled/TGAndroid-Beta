package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class s28 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public s28(bh8 bh8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 15;
        this.b = bh8Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s28.run():void");
    }

    public s28(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public s28(PhotoViewer photoViewer, boolean[] zArr, tk8 tk8Var) {
        this.a = (byte) 18;
        this.c = photoViewer;
        this.b = zArr;
        this.d = tk8Var;
    }
}
