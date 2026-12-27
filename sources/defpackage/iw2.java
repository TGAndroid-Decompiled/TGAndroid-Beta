package defpackage;

import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class iw2 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public iw2(rx1 rx1Var, TLRPC.FileLocation[] fileLocationArr, String str, TLRPC.FileLocation[] fileLocationArr2, long j) {
        this.a = (byte) 2;
        this.c = rx1Var;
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
                ((ConferenceCall) obj4).lambda$poll$8((bgd) obj3, this.b, (AtomicBoolean) obj2, (AtomicInteger) obj, tLObject, tL_error);
                return;
            case 1:
                kq7 kq7Var = (kq7) obj4;
                ibd ibdVar = (ibd) obj3;
                fc2 fc2Var = (fc2) obj2;
                gc2 gc2Var = (gc2) obj;
                kq7Var.getClass();
                if (tLObject != null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    long j = this.b;
                    TLRPC.ChatFull P0 = kq7Var.P0(j);
                    if (P0 != null) {
                        if (P0 instanceof TLRPC.TL_chatFull) {
                            P0.flags |= 262144;
                        }
                        if (P0 instanceof TLRPC.TL_channelFull) {
                            P0.flags |= 1073741824;
                        }
                        P0.available_reactions = ibdVar.available_reactions;
                        kq7Var.getMessagesStorage().T1(P0, false);
                    }
                    an.h3(new zo6(kq7Var, fc2Var, j, (byte) 6));
                    return;
                }
                an.h3(new xd7(gc2Var, tL_error, (byte) 23));
                return;
            case 2:
                an.h3(new w27(tL_error, (rx1) obj4, tLObject, (TLRPC.FileLocation[]) obj3, (String) obj2, (TLRPC.FileLocation[]) obj, this.b));
                return;
            default:
                an.h3(new ip1((cqb) obj4, tLObject, this.b, (View) obj3, (aqb) obj2, (kq7) obj, (byte) 6));
                return;
        }
    }

    public iw2(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public iw2(ConferenceCall conferenceCall, bgd bgdVar, long j, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger) {
        this.a = (byte) 0;
        this.c = conferenceCall;
        this.d = bgdVar;
        this.b = j;
        this.e = atomicBoolean;
        this.f = atomicInteger;
    }
}
