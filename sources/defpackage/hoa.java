package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hoa implements Runnable {
    public final byte a = 0;
    public final epa b;
    public final boolean c;
    public final TLRPC.TL_error d;
    public final TLRPC.Message e;
    public final TLObject f;
    public final qh7 h;
    public final HashMap n;
    public final String r;
    public final TLMethod s;

    public hoa(epa epaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, qh7 qh7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = epaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = qh7Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLMethod;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hoa.run():void");
    }

    public hoa(epa epaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, qh7 qh7Var, HashMap hashMap, String str, TLMethod tLMethod) {
        this.b = epaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = qh7Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLMethod;
    }
}
