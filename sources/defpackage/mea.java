package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mea implements Runnable {
    public final byte a = 0;
    public final ifa b;
    public final boolean c;
    public final TLRPC.TL_error d;
    public final TLRPC.Message e;
    public final TLObject f;
    public final ca7 h;
    public final HashMap n;
    public final String r;
    public final TLObject s;

    public mea(ifa ifaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, ca7 ca7Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = ifaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = ca7Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLObject2;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mea.run():void");
    }

    public mea(ifa ifaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, ca7 ca7Var, HashMap hashMap, String str, TLObject tLObject2) {
        this.b = ifaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = ca7Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLObject2;
    }
}
