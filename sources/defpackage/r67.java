package defpackage;

import java.util.List;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class r67 implements c77, ov2, a77, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer {
    public final byte a;

    @Override
    public final void a(sq8 sq8Var, j47 j47Var, List list) {
        switch (this.a) {
            case 2:
                sq8Var.w0(list);
                return;
            default:
                sq8Var.w0(list);
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        sq8 sq8Var = (sq8) obj;
        switch (this.a) {
            case 1:
                sq8Var.I();
                return;
            case 2:
            case 3:
            case 4:
            case 6:
            case 9:
            case 11:
            case 15:
            default:
                sq8Var.stop();
                return;
            case 5:
                sq8Var.a0();
                return;
            case 7:
                sq8Var.E();
                return;
            case 8:
                sq8Var.a();
                return;
            case 10:
                sq8Var.t();
                return;
            case 12:
                sq8Var.b();
                return;
            case 13:
                sq8Var.L0();
                return;
            case 14:
                sq8Var.S();
                return;
            case 16:
                sq8Var.K0();
                return;
            case 17:
                sq8Var.J0();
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
                return ukc.a(inputSerializedData, i, z);
            case 27:
                return o7d.a(inputSerializedData, i, z);
            case 28:
                return TLRPC.MessageEntity.TLdeserialize(inputSerializedData, i, z);
            default:
                return k2c.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final Object o(l57 l57Var, j47 j47Var, int i) {
        switch (this.a) {
            case 0:
                fm5 fm5Var = l57Var.e;
                l57Var.q(j47Var);
                fm5Var.getClass();
                return uph.c(new gka(-6));
            case 4:
                l57Var.getClass();
                throw new ClassCastException();
            case 6:
                l57Var.getClass();
                throw new ClassCastException();
            case 9:
                l57Var.getClass();
                throw new ClassCastException();
            case 11:
                l57Var.getClass();
                throw new ClassCastException();
            default:
                fm5 fm5Var2 = l57Var.e;
                l57Var.q(j47Var);
                fm5Var2.getClass();
                return uph.c(new gka(-6));
        }
    }

    public r67(byte b) {
        this.a = b;
    }
}
