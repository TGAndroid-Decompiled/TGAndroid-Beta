package defpackage;

import java.util.List;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class u27 implements f37, zt2, d37, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer {
    public final byte a;

    @Override
    public final void a(yl8 yl8Var, l07 l07Var, List list) {
        switch (this.a) {
            case 2:
                yl8Var.w0(list);
                return;
            default:
                yl8Var.w0(list);
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        yl8 yl8Var = (yl8) obj;
        switch (this.a) {
            case 1:
                yl8Var.I();
                return;
            case 2:
            case 3:
            case 4:
            case 6:
            case 9:
            case 11:
            case 15:
            default:
                yl8Var.stop();
                return;
            case 5:
                yl8Var.a0();
                return;
            case 7:
                yl8Var.E();
                return;
            case 8:
                yl8Var.a();
                return;
            case 10:
                yl8Var.t();
                return;
            case 12:
                yl8Var.e();
                return;
            case 13:
                yl8Var.L0();
                return;
            case 14:
                yl8Var.S();
                return;
            case 16:
                yl8Var.K0();
                return;
            case 17:
                yl8Var.J0();
                return;
        }
    }

    @Override
    public final Object call(long j) {
        MediaSource.State lambda$state$1;
        Boolean lambda$enabled$2;
        MediaStreamTrack.State lambda$state$4;
        String lambda$kind$1;
        String lambda$id$0;
        switch (this.a) {
            case 20:
                lambda$state$1 = MediaSource.lambda$state$1(j);
                return lambda$state$1;
            case 21:
                return MediaStream.h(j);
            case 22:
                lambda$enabled$2 = MediaStreamTrack.lambda$enabled$2(j);
                return lambda$enabled$2;
            case 23:
                lambda$state$4 = MediaStreamTrack.lambda$state$4(j);
                return lambda$state$4;
            case 24:
                lambda$kind$1 = MediaStreamTrack.lambda$kind$1(j);
                return lambda$kind$1;
            default:
                lambda$id$0 = MediaStreamTrack.lambda$id$0(j);
                return lambda$id$0;
        }
    }

    @Override
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 26:
                return bnc.a(inputSerializedData, i, z);
            case 27:
                return qfd.a(inputSerializedData, i, z);
            case 28:
                return fec.TLdeserialize(inputSerializedData, i, z);
            default:
                return fxb.a(inputSerializedData, i, z);
        }
    }

    @Override
    public final Object m(n17 n17Var, l07 l07Var, int i) {
        switch (this.a) {
            case 0:
                fk7 fk7Var = n17Var.e;
                n17Var.q(l07Var);
                fk7Var.getClass();
                return hyh.c(new yda(-6));
            case 4:
                n17Var.getClass();
                throw new ClassCastException();
            case 6:
                n17Var.getClass();
                throw new ClassCastException();
            case 9:
                n17Var.getClass();
                throw new ClassCastException();
            case 11:
                n17Var.getClass();
                throw new ClassCastException();
            default:
                fk7 fk7Var2 = n17Var.e;
                n17Var.q(l07Var);
                fk7Var2.getClass();
                return hyh.c(new yda(-6));
        }
    }

    public u27(byte b) {
        this.a = b;
    }
}
