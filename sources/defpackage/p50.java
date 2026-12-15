package defpackage;

import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;
import org.webrtc.TimestampAligner;
public final class p50 implements se6, ew2, NativeLifecycleLock.NativePointerCallable {
    public final byte a;
    public final long b;

    public p50(byte b, long j) {
        this.a = b;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        ((jp8) obj).g(this.b);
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
        d50 d50Var;
        cd3 cd3Var = (cd3) obj;
        ed3 ed3Var = cd3Var.a;
        if (cd3Var == ed3Var.j && (d50Var = ed3Var.n) != null) {
            d50Var.p(this.b);
        }
    }
}
