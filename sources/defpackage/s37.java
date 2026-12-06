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
public final class s37 implements ov2, d47, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, qac, dq5, CallAudioDevice.SamplesCallback, qm0 {
    public final byte a;

    public s37(byte b) {
        this.a = b;
    }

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
        in8 in8Var = (in8) obj;
        switch (this.a) {
            case 0:
                in8Var.a0();
                return;
            case 1:
            case 4:
            case 6:
            case 10:
            default:
                in8Var.stop();
                return;
            case 2:
                in8Var.E();
                return;
            case 3:
                in8Var.a();
                return;
            case 5:
                in8Var.t();
                return;
            case 7:
                in8Var.b();
                return;
            case 8:
                in8Var.L0();
                return;
            case 9:
                in8Var.S();
                return;
            case 11:
                in8Var.K0();
                return;
            case 12:
                in8Var.J0();
                return;
        }
    }

    @Override
    public final Object apply(Object obj) {
        lk7 lk7Var = (lk7) obj;
        lk7Var.getClass();
        r39 r39Var = j39.a;
        r39Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            r39Var.b(lk7Var, byteArrayOutputStream);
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
    public final int l(nvb nvbVar, boolean z) {
        boolean e = wc6.e(262144);
        float f = 0.85f;
        if (z) {
            if (!e) {
                f = 0.76f;
            }
        } else if (e) {
            f = 0.9f;
        }
        return c2e.m(f, svb.w0(svb.d6, nvbVar), svb.w0(svb.Ol, nvbVar));
    }

    @Override
    public final Object m(m27 m27Var, l17 l17Var, int i) {
        switch (this.a) {
            case 1:
                m27Var.getClass();
                throw new ClassCastException();
            case 4:
                m27Var.getClass();
                throw new ClassCastException();
            case 6:
                m27Var.getClass();
                throw new ClassCastException();
            default:
                esf esfVar = m27Var.e;
                m27Var.q(l17Var);
                esfVar.getClass();
                return yve.c(new lha(-6));
        }
    }

    @Override
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.b(i, i2, bArr);
    }
}
