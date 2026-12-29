package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qga implements Runnable {
    public final byte a = 0;
    public final oha b;
    public final boolean c;
    public final TLRPC.TL_error d;
    public final TLRPC.Message e;
    public final TLObject f;
    public final dc7 h;
    public final HashMap n;
    public final String r;
    public final TLMethod s;

    public qga(oha ohaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, dc7 dc7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = ohaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = dc7Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLMethod;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qga.run():void");
    }

    public qga(oha ohaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, dc7 dc7Var, HashMap hashMap, String str, TLMethod tLMethod) {
        this.b = ohaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = dc7Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLMethod;
    }
}
