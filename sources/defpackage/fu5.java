package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class fu5 implements rfc {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public fu5(ye7 ye7Var, ie ieVar, zv1 zv1Var, go1 go1Var, long j, mz mzVar) {
        this.a = (byte) 1;
        this.d = ye7Var;
        this.b = ieVar;
        this.e = zv1Var;
        this.f = go1Var;
        this.c = j;
        this.g = mzVar;
    }

    @Override
    public final void a(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu5.a(java.lang.Object):void");
    }

    public fu5(sxa sxaVar, boolean[] zArr, ie ieVar, uy4 uy4Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = sxaVar;
        this.e = zArr;
        this.b = ieVar;
        this.f = uy4Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public fu5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
