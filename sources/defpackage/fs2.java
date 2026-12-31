package defpackage;

import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class fs2 implements RequestDelegate {
    public final byte a;
    public final ConferenceCall b;
    public final long c;

    public fs2(ConferenceCall conferenceCall, long j, byte b) {
        this.a = b;
        this.b = conferenceCall;
        this.c = j;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        long j = this.c;
        ConferenceCall conferenceCall = this.b;
        switch (b) {
            case 0:
                conferenceCall.lambda$updateParticipants$11(j, tLObject, jxbVar);
                return;
            case 1:
                conferenceCall.lambda$pull_outbound$6(j, tLObject, jxbVar);
                return;
            default:
                conferenceCall.lambda$kick$13(j, tLObject, jxbVar);
                return;
        }
    }
}
