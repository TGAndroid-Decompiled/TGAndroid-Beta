package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class ut7 implements qmc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ut7(n3d n3dVar, qmc qmcVar, c cVar, n95 n95Var) {
        this.a = (byte) 16;
        this.c = n3dVar;
        this.d = qmcVar;
        this.b = n95Var;
    }

    @Override
    public final void a(java.lang.Object r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ut7.a(java.lang.Object):void");
    }

    public ut7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = obj3;
    }

    public ut7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public ut7(TLRPC.User user, CharSequence charSequence, CharSequence charSequence2) {
        this.a = (byte) 18;
        this.d = user;
        this.c = charSequence;
        this.b = charSequence2;
    }
}
