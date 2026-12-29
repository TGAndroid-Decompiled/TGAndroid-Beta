package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
public final class pz5 implements ubf {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public pz5(mk7 mk7Var, ze zeVar, yv1 yv1Var, hn1 hn1Var, long j, m00 m00Var) {
        this.a = (byte) 1;
        this.d = mk7Var;
        this.b = zeVar;
        this.e = yv1Var;
        this.f = hn1Var;
        this.c = j;
        this.g = m00Var;
    }

    @Override
    public final void a(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pz5.a(java.lang.Object):void");
    }

    public pz5(v4b v4bVar, boolean[] zArr, ze zeVar, a45 a45Var, long j, lid lidVar) {
        this.a = (byte) 2;
        this.d = v4bVar;
        this.e = zArr;
        this.b = zeVar;
        this.f = a45Var;
        this.c = j;
        this.g = lidVar;
    }

    public pz5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
