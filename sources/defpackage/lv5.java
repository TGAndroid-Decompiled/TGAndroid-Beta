package defpackage;

import android.view.KeyEvent;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
public final class lv5 implements phc {
    public final byte a;
    public final Object b;
    public final long c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public lv5(fg7 fg7Var, hd hdVar, ov1 ov1Var, un1 un1Var, long j, yy yyVar) {
        this.a = (byte) 1;
        this.d = fg7Var;
        this.b = hdVar;
        this.e = ov1Var;
        this.f = un1Var;
        this.c = j;
        this.g = yyVar;
    }

    @Override
    public final void a(java.lang.Object r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lv5.a(java.lang.Object):void");
    }

    public lv5(tza tzaVar, boolean[] zArr, hd hdVar, pz4 pz4Var, long j, TL_stars.starGiftDepositPayload stargiftdepositpayload) {
        this.a = (byte) 2;
        this.d = tzaVar;
        this.e = zArr;
        this.b = hdVar;
        this.f = pz4Var;
        this.c = j;
        this.g = stargiftdepositpayload;
    }

    public lv5(KeyEvent.Callback callback, Object obj, Object obj2, long j, TLObject tLObject, TLObject tLObject2, byte b) {
        this.a = b;
        this.d = callback;
        this.b = obj;
        this.e = obj2;
        this.c = j;
        this.f = tLObject;
        this.g = tLObject2;
    }
}
