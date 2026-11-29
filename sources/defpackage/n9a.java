package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class n9a implements Runnable {
    public final byte a = 0;
    public final jaa b;
    public final boolean c;
    public final TLRPC.TL_error d;
    public final TLRPC.Message e;
    public final TLObject f;
    public final s67 h;
    public final HashMap n;
    public final String r;
    public final TLObject s;

    public n9a(jaa jaaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, s67 s67Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = jaaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = s67Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLObject2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n9a.run():void");
    }

    public n9a(jaa jaaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, s67 s67Var, HashMap hashMap, String str, TLObject tLObject2) {
        this.b = jaaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = s67Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLObject2;
    }
}
