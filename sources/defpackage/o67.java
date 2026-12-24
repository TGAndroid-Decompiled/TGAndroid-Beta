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
public final class o67 implements z67, cw2, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, xfc, rs5, CallAudioDevice.SamplesCallback {
    public final byte a;

    public static void b(Object obj) {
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
        br8 br8Var = (br8) obj;
        switch (this.a) {
            case 1:
                br8Var.a0();
                return;
            case 2:
            case 5:
            case 7:
            case 11:
            default:
                br8Var.stop();
                return;
            case 3:
                br8Var.E();
                return;
            case 4:
                br8Var.a();
                return;
            case 6:
                br8Var.t();
                return;
            case 8:
                br8Var.c();
                return;
            case 9:
                br8Var.L0();
                return;
            case 10:
                br8Var.S();
                return;
            case 12:
                br8Var.K0();
                return;
            case 13:
                br8Var.J0();
                return;
        }
    }

    @Override
    public final Object apply(Object obj) {
        jn7 jn7Var = (jn7) obj;
        jn7Var.getClass();
        t79 t79Var = l79.a;
        t79Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            t79Var.b(jn7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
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
    public final Object m(i57 i57Var, g47 g47Var, int i) {
        switch (this.a) {
            case 0:
                i57Var.getClass();
                throw new ClassCastException();
            case 2:
                i57Var.getClass();
                throw new ClassCastException();
            case 5:
                i57Var.getClass();
                throw new ClassCastException();
            case 7:
                i57Var.getClass();
                throw new ClassCastException();
            default:
                eyf eyfVar = i57Var.e;
                i57Var.q(g47Var);
                eyfVar.getClass();
                return v1f.c(new mla(-6));
        }
    }

    @Override
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.b(i, i2, bArr);
    }

    public o67(byte b) {
        this.a = b;
    }
}
