package defpackage;

import java.util.List;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class gc7 implements rc7, fy2, pc7, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer {
    public final byte a;

    @Override
    public final void a(kx8 kx8Var, z97 z97Var, List list) {
        switch (this.a) {
            case 2:
                kx8Var.w0(list);
                return;
            default:
                kx8Var.w0(list);
                return;
        }
    }

    @Override
    public final void accept(Object obj) {
        kx8 kx8Var = (kx8) obj;
        switch (this.a) {
            case 1:
                kx8Var.I();
                return;
            case 2:
            case 3:
            case 4:
            case 6:
            case 9:
            case 11:
            case 15:
            default:
                kx8Var.stop();
                return;
            case 5:
                kx8Var.a0();
                return;
            case 7:
                kx8Var.E();
                return;
            case 8:
                kx8Var.d();
                return;
            case 10:
                kx8Var.t();
                return;
            case 12:
                kx8Var.b();
                return;
            case 13:
                kx8Var.L0();
                return;
            case 14:
                kx8Var.S();
                return;
            case 16:
                kx8Var.K0();
                return;
            case 17:
                kx8Var.J0();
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
                return TLRPC.Peer.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TL_account.WebBrowserSettings.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.MessageEntity.TLdeserialize(inputSerializedData, i, z);
            default:
                return TL_ephemeral.EphemeralMessage.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final Object l(ab7 ab7Var, z97 z97Var, int i) {
        switch (this.a) {
            case 0:
                wph wphVar = ab7Var.e;
                ab7Var.q(z97Var);
                wphVar.getClass();
                return kvg.c(new usa(-6));
            case 4:
                ab7Var.getClass();
                throw new ClassCastException();
            case 6:
                ab7Var.getClass();
                throw new ClassCastException();
            case 9:
                ab7Var.getClass();
                throw new ClassCastException();
            case 11:
                ab7Var.getClass();
                throw new ClassCastException();
            default:
                wph wphVar2 = ab7Var.e;
                ab7Var.q(z97Var);
                wphVar2.getClass();
                return kvg.c(new usa(-6));
        }
    }

    public gc7(byte b) {
        this.a = b;
    }
}
