package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class naa implements Runnable {
    public final byte a = 0;
    public final kba b;
    public final boolean c;
    public final TLRPC.TL_error d;
    public final TLRPC.Message e;
    public final TLObject f;
    public final a77 h;
    public final HashMap n;
    public final String r;
    public final TLObject s;

    public naa(kba kbaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, a77 a77Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = kbaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = a77Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLObject2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.naa.run():void");
    }

    public naa(kba kbaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, a77 a77Var, HashMap hashMap, String str, TLObject tLObject2) {
        this.b = kbaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = a77Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLObject2;
    }
}
