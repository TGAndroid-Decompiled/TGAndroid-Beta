package defpackage;

import android.net.Uri;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tlgen.TLMethod_payments_assignPlayMarketTransaction;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class gj implements RequestDelegate {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public gj(int i, ti0 ti0Var, e eVar, TLMethod_payments_assignPlayMarketTransaction tLMethod_payments_assignPlayMarketTransaction) {
        this.a = (byte) 7;
        this.b = i;
        this.c = ti0Var;
        this.e = eVar;
        this.d = tLMethod_payments_assignPlayMarketTransaction;
    }

    @Override
    public final void run(org.telegram.tgnet.TLObject r20, org.telegram.tgnet.TLRPC.TL_error r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gj.run(org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_error):void");
    }

    public gj(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public gj(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public gj(LaunchActivity launchActivity, Uri uri, int i, ef efVar) {
        this.a = (byte) 4;
        this.c = launchActivity;
        this.e = uri;
        this.b = i;
        this.d = efVar;
    }
}
