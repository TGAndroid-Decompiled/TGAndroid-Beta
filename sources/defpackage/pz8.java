package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pz8 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public pz8(iha ihaVar, TLRPC.TL_error tL_error, qce qceVar, TLObject tLObject) {
        this.a = (byte) 19;
        this.b = ihaVar;
        this.e = tL_error;
        this.d = qceVar;
        this.c = tLObject;
    }

    private final void a() {
        yua yuaVar = (yua) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        jac jacVar = (jac) this.d;
        boolean z = false;
        yuaVar.y = false;
        int currentTime = yuaVar.getConnectionsManager().getCurrentTime();
        boolean z2 = true;
        if (tLObject instanceof y1d) {
            yuaVar.w = 0;
            yuaVar.h = currentTime;
            yuaVar.S = "ok";
            yuaVar.b((y1d) tLObject, "report");
            if (yuaVar.c != null && yuaVar.c.restricted) {
                yuaVar.S = "restricted";
            }
            z = true;
        } else {
            if (tL_error != null) {
                yuaVar.v("report error " + tL_error.text);
                String h = ava.h(tL_error);
                if (h != null) {
                    yuaVar.S = h;
                }
                String str = tL_error.text;
                if (str != null && str.startsWith("FLOOD_WAIT_")) {
                    yuaVar.s = Math.max(60, Utilities.A(tL_error.text).intValue()) + currentTime;
                } else {
                    int i = tL_error.code;
                    if (i != 400 && i != 403 && !"SIM_BIND_NOT_IN_SCOPE".equals(tL_error.text) && !"SIM_BIND_MOBILE_REQUIRED".equals(tL_error.text)) {
                        yuaVar.w = currentTime + 60;
                    } else {
                        z2 = false;
                        z = true;
                    }
                }
            }
            z2 = false;
        }
        if (z) {
            yuaVar.f.remove(jacVar);
        }
        yuaVar.D();
        ubf ubfVar = yuaVar.L;
        if (ubfVar != null && yuaVar.K == jacVar.seq) {
            yuaVar.L = null;
            yuaVar.K = 0L;
            ubfVar.a(Boolean.valueOf(z2));
        }
        if (z) {
            yuaVar.m();
        }
    }

    private final void b() {
        yua yuaVar = (yua) this.b;
        String str = (String) this.c;
        jac jacVar = (jac) this.d;
        fq9 fq9Var = (fq9) this.e;
        ?? tLMethod = new TLMethod();
        tLMethod.nonce = str;
        tLMethod.status = jacVar;
        yuaVar.getConnectionsManager().sendRequest(tLMethod, new ci2((Object) yuaVar, (Object) jacVar, (Object) fq9Var, false, (Object) str, (byte) 5), 2);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pz8.run():void");
    }

    public pz8(ula ulaVar, TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        this.a = (byte) 23;
        this.b = ulaVar;
        this.e = tL_error;
        this.c = tLObject;
        this.d = str;
    }

    public pz8(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public pz8(Object obj, Object obj2, TLRPC.TL_error tL_error, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = tL_error;
        this.d = obj3;
    }

    public pz8(TLObject tLObject, boolean[] zArr, pv0 pv0Var, l2d l2dVar) {
        this.a = (byte) 24;
        this.c = tLObject;
        this.b = zArr;
        this.d = pv0Var;
        this.e = l2dVar;
    }
}
