package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class hw5 implements qic {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public hw5(ah7 ah7Var, qd qdVar, cw1 cw1Var, no1 no1Var, long j, mz mzVar) {
        this.a = (byte) 1;
        this.d = ah7Var;
        this.b = qdVar;
        this.e = cw1Var;
        this.f = no1Var;
        this.c = j;
        this.g = mzVar;
    }

    @Override
    public final void a(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw5.a(java.lang.Object):void");
    }

    public hw5(q0b q0bVar, boolean[] zArr, qd qdVar, l05 l05Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = q0bVar;
        this.e = zArr;
        this.b = qdVar;
        this.f = l05Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public hw5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
