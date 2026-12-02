package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class gw5 implements qic {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public gw5(zg7 zg7Var, pd pdVar, bw1 bw1Var, ho1 ho1Var, long j, lz lzVar) {
        this.a = (byte) 1;
        this.d = zg7Var;
        this.b = pdVar;
        this.e = bw1Var;
        this.f = ho1Var;
        this.c = j;
        this.g = lzVar;
    }

    @Override
    public final void a(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw5.a(java.lang.Object):void");
    }

    public gw5(q0b q0bVar, boolean[] zArr, pd pdVar, k05 k05Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = q0bVar;
        this.e = zArr;
        this.b = pdVar;
        this.f = k05Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public gw5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
