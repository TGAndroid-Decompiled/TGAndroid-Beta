package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gca implements Runnable {
    public final byte a = 0;
    public final dda b;
    public final boolean c;
    public final TLRPC.TL_error d;
    public final TLRPC.Message e;
    public final TLObject f;
    public final t87 h;
    public final HashMap n;
    public final String r;
    public final TLObject s;

    public gca(dda ddaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, t87 t87Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = ddaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = t87Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLObject2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gca.run():void");
    }

    public gca(dda ddaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, t87 t87Var, HashMap hashMap, String str, TLObject tLObject2) {
        this.b = ddaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = t87Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLObject2;
    }
}
