package defpackage;

import android.app.NotificationChannel;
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
public final class b37 implements kv2, m37, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, w8c, op5, CallAudioDevice.SamplesCallback {
    public final byte a;

    public b37(byte b) {
        this.a = b;
    }

    public static NotificationChannel b(Object obj) {
        return (NotificationChannel) obj;
    }

    public static void c(Object obj) {
        throw new AssertionError(obj);
    }

    @Override
    public final boolean a(int i, int i2, int i3, int i4, int i5) {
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
    public final void accept(Object obj) {
        ul8 ul8Var = (ul8) obj;
        switch (this.a) {
            case 0:
                ul8Var.a0();
                return;
            case 1:
            case 4:
            case 6:
            case 10:
            default:
                ul8Var.stop();
                return;
            case 2:
                ul8Var.E();
                return;
            case 3:
                ul8Var.a();
                return;
            case 5:
                ul8Var.t();
                return;
            case 7:
                ul8Var.b();
                return;
            case 8:
                ul8Var.L0();
                return;
            case 9:
                ul8Var.S();
                return;
            case 11:
                ul8Var.K0();
                return;
            case 12:
                ul8Var.J0();
                return;
        }
    }

    @Override
    public final Object apply(Object obj) {
        uj7 uj7Var = (uj7) obj;
        uj7Var.getClass();
        b29 b29Var = t19.a;
        b29Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            b29Var.b(uj7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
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
    public final Object l(v17 v17Var, u07 u07Var, int i) {
        switch (this.a) {
            case 1:
                v17Var.getClass();
                throw new ClassCastException();
            case 4:
                v17Var.getClass();
                throw new ClassCastException();
            case 6:
                v17Var.getClass();
                throw new ClassCastException();
            default:
                kqf kqfVar = v17Var.e;
                v17Var.q(u07Var);
                kqfVar.getClass();
                return eue.c(new tfa(-6));
        }
    }

    @Override
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.b(i, i2, bArr);
    }
}
