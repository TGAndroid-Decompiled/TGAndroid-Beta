package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
public final class b56 implements qhe {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public b56(kq7 kq7Var, df dfVar, rx1 rx1Var, ro1 ro1Var, long j, b10 b10Var) {
        this.a = (byte) 1;
        this.d = kq7Var;
        this.b = dfVar;
        this.e = rx1Var;
        this.f = ro1Var;
        this.c = j;
        this.g = b10Var;
    }

    @Override
    public final void a(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b56.a(java.lang.Object):void");
    }

    public b56(geb gebVar, boolean[] zArr, df dfVar, b85 b85Var, long j, qoc qocVar) {
        this.a = (byte) 2;
        this.d = gebVar;
        this.e = zArr;
        this.b = dfVar;
        this.f = b85Var;
        this.c = j;
        this.g = qocVar;
    }

    public b56(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
