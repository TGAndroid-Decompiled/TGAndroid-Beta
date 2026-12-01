package defpackage;

import android.graphics.Bitmap;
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
public final class h27 implements ru2, s27, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, d8c, jk0, to5, CallAudioDevice.SamplesCallback {
    public final byte a;

    public h27(byte b) {
        this.a = b;
    }

    public static void c(Object obj) {
        throw new AssertionError(obj);
    }

    @Override
    public final Object a(Bitmap bitmap) {
        if (bitmap.getConfig() == Bitmap.Config.ALPHA_8) {
            return bitmap;
        }
        return bitmap.extractAlpha();
    }

    @Override
    public final void accept(Object obj) {
        el8 el8Var = (el8) obj;
        switch (this.a) {
            case 0:
                el8Var.a0();
                return;
            case 1:
            case 4:
            case 6:
            case 10:
            default:
                el8Var.stop();
                return;
            case 2:
                el8Var.E();
                return;
            case 3:
                el8Var.a();
                return;
            case 5:
                el8Var.t();
                return;
            case 7:
                el8Var.b();
                return;
            case 8:
                el8Var.L0();
                return;
            case 9:
                el8Var.S();
                return;
            case 11:
                el8Var.K0();
                return;
            case 12:
                el8Var.J0();
                return;
        }
    }

    @Override
    public final Object apply(Object obj) {
        aj7 aj7Var = (aj7) obj;
        aj7Var.getClass();
        k19 k19Var = c19.a;
        k19Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            k19Var.b(aj7Var, byteArrayOutputStream);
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
            case 15:
                return MediaSource.c(j);
            case 16:
                return MediaStream.h(j);
            case 17:
                return MediaStreamTrack.c(j);
            case 18:
                return MediaStreamTrack.d(j);
            case 19:
                return MediaStreamTrack.b(j);
            default:
                return MediaStreamTrack.a(j);
        }
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 21:
                return TLRPC.Peer.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return TL_account.WebBrowserSettings.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TLRPC.MessageEntity.TLdeserialize(inputSerializedData, i, z);
            default:
                return TL_ephemeral.EphemeralMessage.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final Object m(b17 b17Var, a07 a07Var, int i) {
        switch (this.a) {
            case 1:
                b17Var.getClass();
                throw new ClassCastException();
            case 4:
                b17Var.getClass();
                throw new ClassCastException();
            case 6:
                b17Var.getClass();
                throw new ClassCastException();
            default:
                kpf kpfVar = b17Var.e;
                b17Var.q(a07Var);
                kpfVar.getClass();
                return fte.c(new efa(-6));
        }
    }

    @Override
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.b(i, i2, bArr);
    }
}
