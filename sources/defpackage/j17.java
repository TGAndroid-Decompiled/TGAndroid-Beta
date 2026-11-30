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
public final class j17 implements xt2, u17, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, w6c, yj0, wn5, CallAudioDevice.SamplesCallback {
    public final byte a;

    public j17(byte b) {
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
        yj8 yj8Var = (yj8) obj;
        switch (this.a) {
            case 0:
                yj8Var.a0();
                return;
            case 1:
            case 4:
            case 6:
            case 10:
            default:
                yj8Var.stop();
                return;
            case 2:
                yj8Var.E();
                return;
            case 3:
                yj8Var.a();
                return;
            case 5:
                yj8Var.t();
                return;
            case 7:
                yj8Var.b();
                return;
            case 8:
                yj8Var.L0();
                return;
            case 9:
                yj8Var.S();
                return;
            case 11:
                yj8Var.K0();
                return;
            case 12:
                yj8Var.J0();
                return;
        }
    }

    @Override
    public final Object apply(Object obj) {
        zh7 zh7Var = (zh7) obj;
        zh7Var.getClass();
        g09 g09Var = yz8.a;
        g09Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            g09Var.b(zh7Var, byteArrayOutputStream);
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
    public final Object l(d07 d07Var, cz6 cz6Var, int i) {
        switch (this.a) {
            case 1:
                d07Var.getClass();
                throw new ClassCastException();
            case 4:
                d07Var.getClass();
                throw new ClassCastException();
            case 6:
                d07Var.getClass();
                throw new ClassCastException();
            default:
                hof hofVar = d07Var.e;
                d07Var.q(cz6Var);
                hofVar.getClass();
                return zre.c(new zda(-6));
        }
    }

    @Override
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.b(i, i2, bArr);
    }
}
