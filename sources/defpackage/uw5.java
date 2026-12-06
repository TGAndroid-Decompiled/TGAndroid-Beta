package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class uw5 implements mkc {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public uw5(qh7 qh7Var, wd wdVar, gw1 gw1Var, nn1 nn1Var, long j, rz rzVar) {
        this.a = (byte) 1;
        this.d = qh7Var;
        this.b = wdVar;
        this.e = gw1Var;
        this.f = nn1Var;
        this.c = j;
        this.g = rzVar;
    }

    @Override
    public final void a(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uw5.a(java.lang.Object):void");
    }

    public uw5(m2b m2bVar, boolean[] zArr, wd wdVar, z05 z05Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = m2bVar;
        this.e = zArr;
        this.b = wdVar;
        this.f = z05Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public uw5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
