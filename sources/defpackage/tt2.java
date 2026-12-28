package defpackage;

import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tt2 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public tt2(yv1 yv1Var, TLRPC.FileLocation[] fileLocationArr, String str, TLRPC.FileLocation[] fileLocationArr2, long j) {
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
                ((ConferenceCall) obj4).lambda$poll$8((z7e) obj3, this.b, (AtomicBoolean) obj2, (AtomicInteger) obj, tLObject, tL_error);
                return;
            case 1:
                gj7 gj7Var = (gj7) obj4;
                g3e g3eVar = (g3e) obj3;
                da2 da2Var = (da2) obj2;
                ea2 ea2Var = (ea2) obj;
                gj7Var.getClass();
                if (tLObject != null) {
                    gj7Var.f4((ezc) tLObject, false);
                    long j = this.b;
                    vub P0 = gj7Var.P0(j);
                    if (P0 != null) {
                        if (P0 instanceof qvb) {
                            P0.flags |= 262144;
                        }
                        if (P0 instanceof wub) {
                            P0.flags |= 1073741824;
                        }
                        P0.available_reactions = g3eVar.available_reactions;
                        gj7Var.getMessagesStorage().T1(P0, false);
                    }
                    nm.h3(new ti6(gj7Var, da2Var, j, (byte) 6));
                    return;
                }
                nm.h3(new d77(ea2Var, tL_error, (byte) 23));
                return;
            case 2:
                nm.h3(new aw6(tL_error, (yv1) obj4, tLObject, (TLRPC.FileLocation[]) obj3, (String) obj2, (TLRPC.FileLocation[]) obj, this.b));
                return;
            default:
                nm.h3(new xn1((seb) obj4, tLObject, this.b, (View) obj3, (qeb) obj2, (gj7) obj, (byte) 6));
                return;
        }
    }

    public tt2(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public tt2(ConferenceCall conferenceCall, z7e z7eVar, long j, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger) {
        this.a = (byte) 0;
        this.c = conferenceCall;
        this.d = z7eVar;
        this.b = j;
        this.e = atomicBoolean;
        this.f = atomicInteger;
    }
}
