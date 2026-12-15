package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class au7 implements cnc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public au7(b4d b4dVar, cnc cncVar, c cVar, s95 s95Var) {
        this.a = (byte) 16;
        this.c = b4dVar;
        this.d = cncVar;
        this.b = s95Var;
    }

    @Override
    public final void a(java.lang.Object r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.au7.a(java.lang.Object):void");
    }

    public au7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public au7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public au7(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 18;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
