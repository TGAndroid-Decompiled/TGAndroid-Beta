package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hpa implements Runnable {
    public final byte a = 0;
    public final eqa b;
    public final boolean c;
    public final TLRPC.TL_error d;
    public final TLRPC.Message e;
    public final TLObject f;
    public final fi7 h;
    public final HashMap n;
    public final String r;
    public final TLMethod s;

    public hpa(eqa eqaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, fi7 fi7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = eqaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = fi7Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLMethod;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hpa.run():void");
    }

    public hpa(eqa eqaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, fi7 fi7Var, HashMap hashMap, String str, TLMethod tLMethod) {
        this.b = eqaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = fi7Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLMethod;
    }
}
