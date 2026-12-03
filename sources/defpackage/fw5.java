package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class fw5 implements pic {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public fw5(yg7 yg7Var, pd pdVar, bw1 bw1Var, ho1 ho1Var, long j, lz lzVar) {
        this.a = (byte) 1;
        this.d = yg7Var;
        this.b = pdVar;
        this.e = bw1Var;
        this.f = ho1Var;
        this.c = j;
        this.g = lzVar;
    }

    @Override
    public final void a(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw5.a(java.lang.Object):void");
    }

    public fw5(p0b p0bVar, boolean[] zArr, pd pdVar, j05 j05Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = p0bVar;
        this.e = zArr;
        this.b = pdVar;
        this.f = j05Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public fw5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
