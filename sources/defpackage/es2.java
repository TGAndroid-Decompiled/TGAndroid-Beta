package defpackage;

import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.TLObject;
public final class es2 implements Runnable {
    public final byte a;
    public final ConferenceCall b;
    public final long c;
    public final TLObject d;
    public final jxb e;

    public es2(ConferenceCall conferenceCall, long j, TLObject tLObject, jxb jxbVar, byte b) {
        this.a = b;
        this.b = conferenceCall;
        this.c = j;
        this.d = tLObject;
        this.e = jxbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jxb jxbVar = this.e;
        TLObject tLObject = this.d;
        long j = this.c;
        ConferenceCall conferenceCall = this.b;
        switch (b) {
            case 0:
                conferenceCall.lambda$pull_outbound$5(j, tLObject, jxbVar);
                return;
            case 1:
                conferenceCall.lambda$updateParticipants$10(j, tLObject, jxbVar);
                return;
            default:
                conferenceCall.lambda$kick$12(j, tLObject, jxbVar);
                return;
        }
    }
}
