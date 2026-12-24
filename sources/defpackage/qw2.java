package defpackage;

import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_setChatAvailableReactions;
import org.telegram.tlgen.TLMethod_phone_getGroupCallChainBlocks;
public final class qw2 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public qw2(yx1 yx1Var, TLRPC.FileLocation[] fileLocationArr, String str, TLRPC.FileLocation[] fileLocationArr2, long j) {
        this.a = (byte) 2;
        this.c = yx1Var;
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
                ((ConferenceCall) obj4).lambda$poll$8((TLMethod_phone_getGroupCallChainBlocks) obj3, this.b, (AtomicBoolean) obj2, (AtomicInteger) obj, tLObject, tL_error);
                return;
            case 1:
                pq7 pq7Var = (pq7) obj4;
                TLMethod_messages_setChatAvailableReactions tLMethod_messages_setChatAvailableReactions = (TLMethod_messages_setChatAvailableReactions) obj3;
                nc2 nc2Var = (nc2) obj2;
                oc2 oc2Var = (oc2) obj;
                pq7Var.getClass();
                if (tLObject != null) {
                    pq7Var.d4((TLRPC.Updates) tLObject, false);
                    long j = this.b;
                    TLRPC.ChatFull O0 = pq7Var.O0(j);
                    if (O0 != null) {
                        if (O0 instanceof TLRPC.TL_chatFull) {
                            O0.flags |= 262144;
                        }
                        if (O0 instanceof TLRPC.TL_channelFull) {
                            O0.flags |= 1073741824;
                        }
                        O0.available_reactions = tLMethod_messages_setChatAvailableReactions.available_reactions;
                        pq7Var.getMessagesStorage().S1(O0, false);
                    }
                    cn.g3(new gp6(pq7Var, nc2Var, j, (byte) 7));
                    return;
                }
                cn.g3(new fe7(oc2Var, tL_error, (byte) 23));
                return;
            case 2:
                cn.g3(new d37(tL_error, (yx1) obj4, tLObject, (TLRPC.FileLocation[]) obj3, (String) obj2, (TLRPC.FileLocation[]) obj, this.b));
                return;
            default:
                cn.g3(new op1((jqb) obj4, tLObject, this.b, (View) obj3, (hqb) obj2, (pq7) obj, (byte) 6));
                return;
        }
    }

    public qw2(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public qw2(ConferenceCall conferenceCall, TLMethod_phone_getGroupCallChainBlocks tLMethod_phone_getGroupCallChainBlocks, long j, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger) {
        this.a = (byte) 0;
        this.c = conferenceCall;
        this.d = tLMethod_phone_getGroupCallChainBlocks;
        this.b = j;
        this.e = atomicBoolean;
        this.f = atomicInteger;
    }
}
