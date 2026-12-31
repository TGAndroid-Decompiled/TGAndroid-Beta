package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
public final class ew5 implements yjf {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public ew5(gg7 gg7Var, bf bfVar, wu1 wu1Var, om1 om1Var, long j, i00 i00Var) {
        this.a = (byte) 1;
        this.d = gg7Var;
        this.b = bfVar;
        this.e = wu1Var;
        this.f = om1Var;
        this.c = j;
        this.g = i00Var;
    }

    @Override
    public final void a(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew5.a(java.lang.Object):void");
    }

    public ew5(zxa zxaVar, boolean[] zArr, bf bfVar, i15 i15Var, long j, drd drdVar) {
        this.a = (byte) 2;
        this.d = zxaVar;
        this.e = zArr;
        this.b = bfVar;
        this.f = i15Var;
        this.c = j;
        this.g = drdVar;
    }

    public ew5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
