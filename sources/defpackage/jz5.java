package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class jz5 implements cqc {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public jz5(pk7 pk7Var, de deVar, zv1 zv1Var, an1 an1Var, long j, yz yzVar) {
        this.a = (byte) 1;
        this.d = pk7Var;
        this.b = deVar;
        this.e = zv1Var;
        this.f = an1Var;
        this.c = j;
        this.g = yzVar;
    }

    @Override
    public final void a(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jz5.a(java.lang.Object):void");
    }

    public jz5(o6b o6bVar, boolean[] zArr, de deVar, e35 e35Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = o6bVar;
        this.e = zArr;
        this.b = deVar;
        this.f = e35Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public jz5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
