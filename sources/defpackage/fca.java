package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fca implements Runnable {
    public final byte a = 0;
    public final cda b;
    public final boolean c;
    public final TLRPC.TL_error d;
    public final TLRPC.Message e;
    public final TLObject f;
    public final s87 h;
    public final HashMap n;
    public final String r;
    public final TLObject s;

    public fca(cda cdaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, s87 s87Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = cdaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = s87Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLObject2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fca.run():void");
    }

    public fca(cda cdaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, s87 s87Var, HashMap hashMap, String str, TLObject tLObject2) {
        this.b = cdaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = s87Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLObject2;
    }
}
