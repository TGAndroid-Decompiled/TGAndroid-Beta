package defpackage;

import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ut2 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ut2(yv1 yv1Var, TLRPC.FileLocation[] fileLocationArr, String str, TLRPC.FileLocation[] fileLocationArr2, long j) {
        this.a = (byte) 2;
        this.c = yv1Var;
        this.d = fileLocationArr;
        this.e = str;
        this.f = fileLocationArr2;
        this.b = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((ConferenceCall) obj4).lambda$poll$8((wae) obj3, this.b, (AtomicBoolean) obj2, (AtomicInteger) obj, tLObject, tL_error);
                return;
            case 1:
                mk7 mk7Var = (mk7) obj4;
                d6e d6eVar = (d6e) obj3;
                ea2 ea2Var = (ea2) obj2;
                fa2 fa2Var = (fa2) obj;
                mk7Var.getClass();
                if (tLObject != null) {
                    mk7Var.d4((y1d) tLObject, false);
                    long j = this.b;
                    dxb P0 = mk7Var.P0(j);
                    if (P0 != null) {
                        if (P0 instanceof yxb) {
                            P0.flags |= 262144;
                        }
                        if (P0 instanceof exb) {
                            P0.flags |= 1073741824;
                        }
                        P0.available_reactions = d6eVar.available_reactions;
                        mk7Var.getMessagesStorage().U1(P0, false);
                    }
                    nm.h3(new oj6(mk7Var, ea2Var, j, (byte) 6));
                    return;
                }
                nm.h3(new y57(fa2Var, tL_error, (byte) 26));
                return;
            case 2:
                nm.h3(new gx6(tL_error, (yv1) obj4, tLObject, (TLRPC.FileLocation[]) obj3, (String) obj2, (TLRPC.FileLocation[]) obj, this.b));
                return;
            default:
                nm.h3(new yn1((lgb) obj4, tLObject, this.b, (View) obj3, (jgb) obj2, (mk7) obj, (byte) 6));
                return;
        }
    }

    public ut2(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public ut2(ConferenceCall conferenceCall, wae waeVar, long j, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger) {
        this.a = (byte) 0;
        this.c = conferenceCall;
        this.d = waeVar;
        this.b = j;
        this.e = atomicBoolean;
        this.f = atomicInteger;
    }
}
