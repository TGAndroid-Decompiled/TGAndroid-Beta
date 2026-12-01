package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rba implements Runnable {
    public final byte a = 0;
    public final oca b;
    public final boolean c;
    public final TLRPC.TL_error d;
    public final TLRPC.Message e;
    public final TLObject f;
    public final z77 h;
    public final HashMap n;
    public final String r;
    public final TLObject s;

    public rba(oca ocaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, z77 z77Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = ocaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = z77Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLObject2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rba.run():void");
    }

    public rba(oca ocaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, z77 z77Var, HashMap hashMap, String str, TLObject tLObject2) {
        this.b = ocaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = z77Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLObject2;
    }
}
