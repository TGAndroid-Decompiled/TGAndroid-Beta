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
public final class m37 implements kv2, x37, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, kac, wp5, CallAudioDevice.SamplesCallback, lm0 {
    public final byte a;

    public m37(byte b) {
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
        bn8 bn8Var = (bn8) obj;
        switch (this.a) {
            case 0:
                bn8Var.a0();
                return;
            case 1:
            case 4:
            case 6:
            case 10:
            default:
                bn8Var.stop();
                return;
            case 2:
                bn8Var.E();
                return;
            case 3:
                bn8Var.a();
                return;
            case 5:
                bn8Var.t();
                return;
            case 7:
                bn8Var.b();
                return;
            case 8:
                bn8Var.L0();
                return;
            case 9:
                bn8Var.S();
                return;
            case 11:
                bn8Var.K0();
                return;
            case 12:
                bn8Var.J0();
                return;
        }
    }

    @Override
    public final Object apply(Object obj) {
        fk7 fk7Var = (fk7) obj;
        fk7Var.getClass();
        i39 i39Var = a39.a;
        i39Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            i39Var.b(fk7Var, byteArrayOutputStream);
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
    public final int k(hvb hvbVar, boolean z) {
        boolean e = rc6.e(262144);
        float f = 0.85f;
        if (z) {
            if (!e) {
                f = 0.76f;
            }
        } else if (e) {
            f = 0.9f;
        }
        return x1e.m(f, lvb.v0(lvb.d6, hvbVar), lvb.v0(lvb.Ql, hvbVar));
    }

    @Override
    public final Object l(g27 g27Var, f17 f17Var, int i) {
        switch (this.a) {
            case 1:
                g27Var.getClass();
                throw new ClassCastException();
            case 4:
                g27Var.getClass();
                throw new ClassCastException();
            case 6:
                g27Var.getClass();
                throw new ClassCastException();
            default:
                yrf yrfVar = g27Var.e;
                g27Var.q(f17Var);
                yrfVar.getClass();
                return tve.c(new aha(-6));
        }
    }

    @Override
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.b(i, i2, bArr);
    }
}
