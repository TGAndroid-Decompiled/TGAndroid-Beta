package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_payments_assignPlayMarketTransaction;
import org.telegram.ui.ActionBar.e;
public final class dh6 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public dh6(int i, TLRPC.TL_error tL_error, e eVar, TLMethod_payments_assignPlayMarketTransaction tLMethod_payments_assignPlayMarketTransaction) {
        this.a = (byte) 21;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tLMethod_payments_assignPlayMarketTransaction;
    }

    private final void a() {
        TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
        uw0 uw0Var = (uw0) this.d;
        TLRPC.User user = (TLRPC.User) this.e;
        if (userFull == null) {
            uw0Var.a(Boolean.FALSE, "cancelled");
        } else {
            mva.b(this.b, user, userFull, uw0Var);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dh6.run():void");
    }

    public dh6(wva wvaVar, sva svaVar, int i, ArrayList arrayList) {
        this.a = (byte) 29;
        this.c = wvaVar;
        this.e = svaVar;
        this.b = i;
        this.d = arrayList;
    }

    public dh6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public dh6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public dh6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}
