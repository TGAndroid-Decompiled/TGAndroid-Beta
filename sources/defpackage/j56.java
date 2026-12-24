package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class j56 implements kyc {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public j56(pq7 pq7Var, ef efVar, yx1 yx1Var, xo1 xo1Var, long j, d10 d10Var) {
        this.a = (byte) 1;
        this.d = pq7Var;
        this.b = efVar;
        this.e = yx1Var;
        this.f = xo1Var;
        this.c = j;
        this.g = d10Var;
    }

    @Override
    public final void a(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j56.a(java.lang.Object):void");
    }

    public j56(meb mebVar, boolean[] zArr, ef efVar, g85 g85Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = mebVar;
        this.e = zArr;
        this.b = efVar;
        this.f = g85Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public j56(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
