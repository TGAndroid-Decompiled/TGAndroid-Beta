package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oda implements Runnable {
    public final byte a = 0;
    public final kea b;
    public final boolean c;
    public final TLRPC.TL_error d;
    public final TLRPC.Message e;
    public final TLObject f;
    public final e97 h;
    public final HashMap n;
    public final String r;
    public final TLObject s;

    public oda(kea keaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, e97 e97Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = keaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = e97Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLObject2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oda.run():void");
    }

    public oda(kea keaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, e97 e97Var, HashMap hashMap, String str, TLObject tLObject2) {
        this.b = keaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = e97Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLObject2;
    }
}
