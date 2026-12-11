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
public final class k47 implements sv2, v47, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, ebc, gr5, CallAudioDevice.SamplesCallback, wm0 {
    public final byte a;

    public k47(byte b) {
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
        fo8 fo8Var = (fo8) obj;
        switch (this.a) {
            case 0:
                fo8Var.a0();
                return;
            case 1:
            case 4:
            case 6:
            case 10:
            default:
                fo8Var.stop();
                return;
            case 2:
                fo8Var.E();
                return;
            case 3:
                fo8Var.a();
                return;
            case 5:
                fo8Var.t();
                return;
            case 7:
                fo8Var.b();
                return;
            case 8:
                fo8Var.L0();
                return;
            case 9:
                fo8Var.S();
                return;
            case 11:
                fo8Var.K0();
                return;
            case 12:
                fo8Var.J0();
                return;
        }
    }

    @Override
    public final Object apply(Object obj) {
        el7 el7Var = (el7) obj;
        el7Var.getClass();
        r49 r49Var = j49.a;
        r49Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            r49Var.b(el7Var, byteArrayOutputStream);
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
    public final int m(ewb ewbVar, boolean z) {
        boolean e = ae6.e(262144);
        float f = 0.85f;
        if (z) {
            if (!e) {
                f = 0.76f;
            }
        } else if (e) {
            f = 0.9f;
        }
        return o2e.m(f, jwb.w0(jwb.d6, ewbVar), jwb.w0(jwb.Ol, ewbVar));
    }

    @Override
    public final Object n(e37 e37Var, d27 d27Var, int i) {
        switch (this.a) {
            case 1:
                e37Var.getClass();
                throw new ClassCastException();
            case 4:
                e37Var.getClass();
                throw new ClassCastException();
            case 6:
                e37Var.getClass();
                throw new ClassCastException();
            default:
                psf psfVar = e37Var.e;
                e37Var.q(d27Var);
                psfVar.getClass();
                return jwe.c(new yha(-6));
        }
    }

    @Override
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.b(i, i2, bArr);
    }
}
