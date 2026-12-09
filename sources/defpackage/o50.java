package defpackage;

import org.webrtc.MediaStream;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpSender;
import org.webrtc.TimestampAligner;
public final class o50 implements ud6, uv2, NativeLifecycleLock.NativePointerCallable {
    public final byte a;
    public final long b;

    public o50(byte b, long j) {
        this.a = b;
        this.b = j;
    }

    @Override
    public final void accept(Object obj) {
        ((po8) obj).f(this.b);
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
        c50 c50Var;
        qc3 qc3Var = (qc3) obj;
        sc3 sc3Var = qc3Var.a;
        if (qc3Var == sc3Var.j && (c50Var = sc3Var.n) != null) {
            c50Var.m(this.b);
        }
    }
}
