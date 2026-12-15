package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vfa implements Runnable {
    public final byte a = 0;
    public final rga b;
    public final boolean c;
    public final TLRPC.TL_error d;
    public final TLRPC.Message e;
    public final TLObject f;
    public final bb7 h;
    public final HashMap n;
    public final String r;
    public final TLObject s;

    public vfa(rga rgaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, bb7 bb7Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = rgaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = bb7Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLObject2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vfa.run():void");
    }

    public vfa(rga rgaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, bb7 bb7Var, HashMap hashMap, String str, TLObject tLObject2) {
        this.b = rgaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = bb7Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLObject2;
    }
}
