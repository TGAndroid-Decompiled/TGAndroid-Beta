package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
public final class nz5 implements d8f {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public nz5(gj7 gj7Var, ze zeVar, yv1 yv1Var, gn1 gn1Var, long j, m00 m00Var) {
        this.a = (byte) 1;
        this.d = gj7Var;
        this.b = zeVar;
        this.e = yv1Var;
        this.f = gn1Var;
        this.c = j;
        this.g = m00Var;
    }

    @Override
    public final void a(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz5.a(java.lang.Object):void");
    }

    public nz5(c3b c3bVar, boolean[] zArr, ze zeVar, z35 z35Var, long j, rfd rfdVar) {
        this.a = (byte) 2;
        this.d = c3bVar;
        this.e = zArr;
        this.b = zeVar;
        this.f = z35Var;
        this.c = j;
        this.g = rfdVar;
    }

    public nz5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
