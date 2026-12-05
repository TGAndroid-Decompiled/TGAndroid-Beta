package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class pw5 implements fkc {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public pw5(kh7 kh7Var, qd qdVar, bw1 bw1Var, hn1 hn1Var, long j, mz mzVar) {
        this.a = (byte) 1;
        this.d = kh7Var;
        this.b = qdVar;
        this.e = bw1Var;
        this.f = hn1Var;
        this.c = j;
        this.g = mzVar;
    }

    @Override
    public final void a(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pw5.a(java.lang.Object):void");
    }

    public pw5(d2b d2bVar, boolean[] zArr, qd qdVar, t05 t05Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = d2bVar;
        this.e = zArr;
        this.b = qdVar;
        this.f = t05Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public pw5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
