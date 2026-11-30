package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class kt5 implements gfc {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public kt5(ce7 ce7Var, hd hdVar, cv1 cv1Var, in1 in1Var, long j, my myVar) {
        this.a = (byte) 1;
        this.d = ce7Var;
        this.b = hdVar;
        this.e = cv1Var;
        this.f = in1Var;
        this.c = j;
        this.g = myVar;
    }

    @Override
    public final void a(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kt5.a(java.lang.Object):void");
    }

    public kt5(kxa kxaVar, boolean[] zArr, hd hdVar, yx4 yx4Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = kxaVar;
        this.e = zArr;
        this.b = hdVar;
        this.f = yx4Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public kt5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
