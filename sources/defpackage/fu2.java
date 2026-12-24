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
public final class fu2 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public fu2(zv1 zv1Var, TLRPC.FileLocation[] fileLocationArr, String str, TLRPC.FileLocation[] fileLocationArr2, long j) {
        this.a = (byte) 2;
        this.c = zv1Var;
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
                pk7 pk7Var = (pk7) obj4;
                TLMethod_messages_setChatAvailableReactions tLMethod_messages_setChatAvailableReactions = (TLMethod_messages_setChatAvailableReactions) obj3;
                ia2 ia2Var = (ia2) obj2;
                ja2 ja2Var = (ja2) obj;
                pk7Var.getClass();
                if (tLObject != null) {
                    pk7Var.b4((TLRPC.Updates) tLObject, false);
                    long j = this.b;
                    TLRPC.ChatFull N0 = pk7Var.N0(j);
                    if (N0 != null) {
                        if (N0 instanceof TLRPC.TL_chatFull) {
                            N0.flags |= 262144;
                        }
                        if (N0 instanceof TLRPC.TL_channelFull) {
                            N0.flags |= 1073741824;
                        }
                        N0.available_reactions = tLMethod_messages_setChatAvailableReactions.available_reactions;
                        pk7Var.getMessagesStorage().S1(N0, false);
                    }
                    bm.g3(new kx6(pk7Var, ia2Var, j, (byte) 5));
                    return;
                }
                bm.g3(new uf7(ja2Var, tL_error, (byte) 14));
                return;
            case 2:
                bm.g3(new ax6(tL_error, (zv1) obj4, tLObject, (TLRPC.FileLocation[]) obj3, (String) obj2, (TLRPC.FileLocation[]) obj, this.b));
                return;
            default:
                bm.g3(new rn1((nib) obj4, tLObject, this.b, (View) obj3, (lib) obj2, (pk7) obj, (byte) 6));
                return;
        }
    }

    public fu2(Object obj, long j, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public fu2(ConferenceCall conferenceCall, TLMethod_phone_getGroupCallChainBlocks tLMethod_phone_getGroupCallChainBlocks, long j, AtomicBoolean atomicBoolean, AtomicInteger atomicInteger) {
        this.a = (byte) 0;
        this.c = conferenceCall;
        this.d = tLMethod_phone_getGroupCallChainBlocks;
        this.b = j;
        this.e = atomicBoolean;
        this.f = atomicInteger;
    }
}
