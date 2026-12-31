package defpackage;

import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ds2 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ds2(wu1 wu1Var, TLRPC.FileLocation[] fileLocationArr, String str, TLRPC.FileLocation[] fileLocationArr2, long j) {
        this.a = (byte) 2;
        this.c = wu1Var;
        this.d = fileLocationArr;
        this.e = str;
        this.f = fileLocationArr2;
        this.b = j;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((ConferenceCall) obj4).lambda$poll$8((xje) obj3, this.b, (AtomicBoolean) obj2, (AtomicInteger) obj, tLObject, jxbVar);
                return;
            case 1:
                gg7 gg7Var = (gg7) obj4;
                efe efeVar = (efe) obj3;
                x82 x82Var = (x82) obj2;
                y82 y82Var = (y82) obj;
                gg7Var.getClass();
                if (tLObject != null) {
                    gg7Var.d4((g8d) tLObject, false);
                    long j = this.b;
                    lqb P0 = gg7Var.P0(j);
                    if (P0 != null) {
                        if (P0 instanceof lrb) {
                            P0.flags |= 262144;
                        }
                        if (P0 instanceof mqb) {
                            P0.flags |= 1073741824;
                        }
                        P0.available_reactions = efeVar.available_reactions;
                        gg7Var.getMessagesStorage().U1(P0, false);
                    }
                    pm.h3(new ag6(gg7Var, x82Var, j, (byte) 7));
                    return;
                }
                pm.h3(new a27(y82Var, jxbVar, (byte) 27));
                return;
            case 2:
                pm.h3(new gt6(jxbVar, (wu1) obj4, tLObject, (TLRPC.FileLocation[]) obj3, (String) obj2, (TLRPC.FileLocation[]) obj, this.b));
                return;
            default:
                pm.h3(new xn1((pe) obj4, tLObject, this.b, (View) obj3, (f9b) obj2, (gg7) obj, (byte) 6));
                return;
        }
    }

    public ds2(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public ds2(ConferenceCall conferenceCall, xje xjeVar, long j, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger) {
        this.a = (byte) 0;
        this.c = conferenceCall;
        this.d = xjeVar;
        this.b = j;
        this.e = atomicBoolean;
        this.f = atomicInteger;
    }
}
