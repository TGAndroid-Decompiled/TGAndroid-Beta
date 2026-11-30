package defpackage;

import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;
import org.webrtc.TimestampAligner;
public final class g40 implements ha6, xt2, NativeLifecycleLock.NativePointerCallable {
    public final byte a;
    public final long b;

    public g40(byte b, long j) {
        this.a = b;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        ((yj8) obj).g(this.b);
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$setTrack$0;
        Long lambda$translateTimestamp$0;
        switch (this.a) {
            case 2:
                return MediaStream.m(this.b, j);
            case 3:
                return MediaStream.f(this.b, j);
            case 4:
                return MediaStream.k(this.b, j);
            case 5:
                lambda$setTrack$0 = RtpSender.lambda$setTrack$0(this.b, j);
                return lambda$setTrack$0;
            default:
                lambda$translateTimestamp$0 = TimestampAligner.lambda$translateTimestamp$0(this.b, j);
                return lambda$translateTimestamp$0;
        }
    }

    @Override
    public final void invoke(Object obj) {
        u30 u30Var;
        ta3 ta3Var = (ta3) obj;
        va3 va3Var = ta3Var.a;
        if (ta3Var == va3Var.j && (u30Var = va3Var.n) != null) {
            u30Var.n(this.b);
        }
    }
}
