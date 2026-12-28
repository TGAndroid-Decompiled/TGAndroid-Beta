package defpackage;

import java.util.List;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class j57 implements u57, nv2, s57, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer {
    public final byte a;

    @Override
    public final void a(ap8 ap8Var, c37 c37Var, List list) {
        switch (this.a) {
            case 2:
                ap8Var.w0(list);
                return;
            default:
                ap8Var.w0(list);
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        ap8 ap8Var = (ap8) obj;
        switch (this.a) {
            case 1:
                ap8Var.I();
                return;
            case 2:
            case 3:
            case 4:
            case 6:
            case 9:
            case 11:
            case 15:
            default:
                ap8Var.stop();
                return;
            case 5:
                ap8Var.a0();
                return;
            case 7:
                ap8Var.E();
                return;
            case 8:
                ap8Var.a();
                return;
            case 10:
                ap8Var.t();
                return;
            case 12:
                ap8Var.b();
                return;
            case 13:
                ap8Var.L0();
                return;
            case 14:
                ap8Var.S();
                return;
            case 16:
                ap8Var.K0();
                return;
            case 17:
                ap8Var.J0();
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
                return cic.a(inputSerializedData, i, z);
            case 27:
                return u4d.a(inputSerializedData, i, z);
            case 28:
                return TLRPC.MessageEntity.TLdeserialize(inputSerializedData, i, z);
            default:
                return tzb.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final Object h(d47 d47Var, c37 c37Var, int i) {
        switch (this.a) {
            case 0:
                dm5 dm5Var = d47Var.e;
                d47Var.q(c37Var);
                dm5Var.getClass();
                return bmh.c(new mia(-6));
            case 4:
                d47Var.getClass();
                throw new ClassCastException();
            case 6:
                d47Var.getClass();
                throw new ClassCastException();
            case 9:
                d47Var.getClass();
                throw new ClassCastException();
            case 11:
                d47Var.getClass();
                throw new ClassCastException();
            default:
                dm5 dm5Var2 = d47Var.e;
                d47Var.q(c37Var);
                dm5Var2.getClass();
                return bmh.c(new mia(-6));
        }
    }

    public j57(byte b) {
        this.a = b;
    }
}
