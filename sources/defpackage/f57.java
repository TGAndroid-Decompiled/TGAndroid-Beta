package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class f57 implements q57, ew2, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, xcc, bs5, CallAudioDevice.SamplesCallback {
    public final byte a;

    public static void a(Object obj) {
        throw new AssertionError(obj);
    }

    @Override
    public final void accept(Object obj) {
        fp8 fp8Var = (fp8) obj;
        switch (this.a) {
            case 1:
                fp8Var.a0();
                return;
            case 2:
            case 5:
            case 7:
            case 11:
            default:
                fp8Var.stop();
                return;
            case 3:
                fp8Var.E();
                return;
            case 4:
                fp8Var.a();
                return;
            case 6:
                fp8Var.t();
                return;
            case 8:
                fp8Var.f();
                return;
            case 9:
                fp8Var.L0();
                return;
            case 10:
                fp8Var.S();
                return;
            case 12:
                fp8Var.K0();
                return;
            case 13:
                fp8Var.J0();
                return;
        }
    }

    @Override
    public final Object apply(Object obj) {
        bm7 bm7Var = (bm7) obj;
        bm7Var.getClass();
        t59 t59Var = l59.a;
        t59Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            t59Var.b(bm7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override
    public final boolean b(int i, int i2, int i3, int i4, int i5) {
        if (i2 != 67 || i3 != 79 || i4 != 77 || (i5 != 77 && i != 2)) {
            if (i2 == 77 && i3 == 76 && i4 == 76) {
                if (i5 == 84 || i == 2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override
    public final Object call(long j) {
        switch (this.a) {
            case 16:
                return MediaSource.c(j);
            case 17:
                return MediaStream.h(j);
            case 18:
                return MediaStreamTrack.c(j);
            case 19:
                return MediaStreamTrack.d(j);
            case 20:
                return MediaStreamTrack.b(j);
            default:
                return MediaStreamTrack.a(j);
        }
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 22:
                return TLRPC.Peer.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TL_account.WebBrowserSettings.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.MessageEntity.TLdeserialize(inputSerializedData, i, z);
            default:
                return TL_ephemeral.EphemeralMessage.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final Object k(a47 a47Var, x27 x27Var, int i) {
        switch (this.a) {
            case 0:
                a47Var.getClass();
                throw new ClassCastException();
            case 2:
                a47Var.getClass();
                throw new ClassCastException();
            case 5:
                a47Var.getClass();
                throw new ClassCastException();
            case 7:
                a47Var.getClass();
                throw new ClassCastException();
            default:
                iuf iufVar = a47Var.e;
                a47Var.q(x27Var);
                iufVar.getClass();
                return dye.c(new jja(-6));
        }
    }

    @Override
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.b(i, i2, bArr);
    }

    public f57(byte b) {
        this.a = b;
    }
}
