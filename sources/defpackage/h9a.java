package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class h9a implements Runnable {
    public final byte a = 0;
    public final eaa b;
    public final boolean c;
    public final TLRPC.TL_error d;
    public final TLRPC.Message e;
    public final TLObject f;
    public final y57 h;
    public final HashMap n;
    public final String r;
    public final TLObject s;

    public h9a(eaa eaaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, y57 y57Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = eaaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = y57Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLObject2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h9a.run():void");
    }

    public h9a(eaa eaaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, y57 y57Var, HashMap hashMap, String str, TLObject tLObject2) {
        this.b = eaaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = y57Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLObject2;
    }
}
