package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qba implements Runnable {
    public final byte a = 0;
    public final nca b;
    public final boolean c;
    public final TLRPC.TL_error d;
    public final TLRPC.Message e;
    public final TLObject f;
    public final a87 h;
    public final HashMap n;
    public final String r;
    public final TLObject s;

    public qba(nca ncaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, a87 a87Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = ncaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = a87Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLObject2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qba.run():void");
    }

    public qba(nca ncaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, a87 a87Var, HashMap hashMap, String str, TLObject tLObject2) {
        this.b = ncaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = a87Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLObject2;
    }
}
