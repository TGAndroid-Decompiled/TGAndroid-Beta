package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class nu5 implements ngc {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public nu5(ef7 ef7Var, id idVar, cv1 cv1Var, in1 in1Var, long j, my myVar) {
        this.a = (byte) 1;
        this.d = ef7Var;
        this.b = idVar;
        this.e = cv1Var;
        this.f = in1Var;
        this.c = j;
        this.g = myVar;
    }

    @Override
    public final void a(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nu5.a(java.lang.Object):void");
    }

    public nu5(sya syaVar, boolean[] zArr, id idVar, ty4 ty4Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = syaVar;
        this.e = zArr;
        this.b = idVar;
        this.f = ty4Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public nu5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
