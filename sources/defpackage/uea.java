package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uea implements Runnable {
    public final byte a = 0;
    public final qfa b;
    public final boolean c;
    public final TLRPC.TL_error d;
    public final TLRPC.Message e;
    public final TLObject f;
    public final pa7 h;
    public final HashMap n;
    public final String r;
    public final TLObject s;

    public uea(qfa qfaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, pa7 pa7Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = qfaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = pa7Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLObject2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uea.run():void");
    }

    public uea(qfa qfaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, pa7 pa7Var, HashMap hashMap, String str, TLObject tLObject2) {
        this.b = qfaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = pa7Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLObject2;
    }
}
