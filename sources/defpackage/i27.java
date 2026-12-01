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
public final class i27 implements ru2, t27, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, b8c, jk0, uo5, CallAudioDevice.SamplesCallback {
    public final byte a;

    public i27(byte b) {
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
        cl8 cl8Var = (cl8) obj;
        switch (this.a) {
            case 0:
                cl8Var.a0();
                return;
            case 1:
            case 4:
            case 6:
            case 10:
            default:
                cl8Var.stop();
                return;
            case 2:
                cl8Var.E();
                return;
            case 3:
                cl8Var.a();
                return;
            case 5:
                cl8Var.t();
                return;
            case 7:
                cl8Var.b();
                return;
            case 8:
                cl8Var.L0();
                return;
            case 9:
                cl8Var.S();
                return;
            case 11:
                cl8Var.K0();
                return;
            case 12:
                cl8Var.J0();
                return;
        }
    }

    @Override
    public final Object apply(Object obj) {
        aj7 aj7Var = (aj7) obj;
        aj7Var.getClass();
        j19 j19Var = b19.a;
        j19Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            j19Var.b(aj7Var, byteArrayOutputStream);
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
    public final Object n(c17 c17Var, b07 b07Var, int i) {
        switch (this.a) {
            case 1:
                c17Var.getClass();
                throw new ClassCastException();
            case 4:
                c17Var.getClass();
                throw new ClassCastException();
            case 6:
                c17Var.getClass();
                throw new ClassCastException();
            default:
                jpf jpfVar = c17Var.e;
                c17Var.q(b07Var);
                jpfVar.getClass();
                return ete.c(new dfa(-6));
        }
    }

    @Override
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.b(i, i2, bArr);
    }
}
