package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class b46 implements yvc {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public b46(ep7 ep7Var, ee eeVar, zw1 zw1Var, ko1 ko1Var, long j, d00 d00Var) {
        this.a = (byte) 1;
        this.d = ep7Var;
        this.b = eeVar;
        this.e = zw1Var;
        this.f = ko1Var;
        this.c = j;
        this.g = d00Var;
    }

    @Override
    public final void a(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b46.a(java.lang.Object):void");
    }

    public b46(pcb pcbVar, boolean[] zArr, ee eeVar, y65 y65Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = pcbVar;
        this.e = zArr;
        this.b = eeVar;
        this.f = y65Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public b46(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
