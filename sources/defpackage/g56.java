package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class g56 implements cxc {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public g56(cq7 cq7Var, ef efVar, wx1 wx1Var, vo1 vo1Var, long j, d10 d10Var) {
        this.a = (byte) 1;
        this.d = cq7Var;
        this.b = efVar;
        this.e = wx1Var;
        this.f = vo1Var;
        this.c = j;
        this.g = d10Var;
    }

    @Override
    public final void a(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g56.a(java.lang.Object):void");
    }

    public g56(ndb ndbVar, boolean[] zArr, ef efVar, e85 e85Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = ndbVar;
        this.e = zArr;
        this.b = efVar;
        this.f = e85Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public g56(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
