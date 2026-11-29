package defpackage;

import android.app.NotificationChannel;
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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;
public final class c17 implements tu2, m17, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, z5c, yk0, nn5, CallAudioDevice.SamplesCallback, fe, af3 {
    public final byte a;

    public static NotificationChannel b(Object obj) {
        return (NotificationChannel) obj;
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
        zi8 zi8Var = (zi8) obj;
        switch (this.a) {
            case 0:
                zi8Var.t();
                return;
            case 1:
            case 5:
            default:
                zi8Var.stop();
                return;
            case 2:
                zi8Var.b();
                return;
            case 3:
                zi8Var.L0();
                return;
            case 4:
                zi8Var.S();
                return;
            case 6:
                zi8Var.K0();
                return;
            case 7:
                zi8Var.J0();
                return;
        }
    }

    @Override
    public final Object apply(Object obj) {
        sh7 sh7Var = (sh7) obj;
        sh7Var.getClass();
        gz8 gz8Var = yy8.a;
        gz8Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            gz8Var.b(sh7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override
    public final Object call(long j) {
        switch (this.a) {
            case 10:
                return MediaSource.c(j);
            case 11:
                return MediaStream.h(j);
            case 12:
                return MediaStreamTrack.c(j);
            case 13:
                return MediaStreamTrack.d(j);
            case 14:
                return MediaStreamTrack.b(j);
            default:
                return MediaStreamTrack.a(j);
        }
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 16:
                return TLRPC.Peer.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return TL_account.WebBrowserSettings.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TLRPC.MessageEntity.TLdeserialize(inputSerializedData, i, z);
            default:
                return TL_ephemeral.EphemeralMessage.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final boolean e(int i, int i2, int i3, int i4, int i5) {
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
    public final Object k(vz6 vz6Var, uy6 uy6Var, int i) {
        switch (this.a) {
            case 1:
                vz6Var.getClass();
                throw new ClassCastException();
            default:
                bnf bnfVar = vz6Var.e;
                vz6Var.q(uy6Var);
                bnfVar.getClass();
                return pqe.c(new zca(-6));
        }
    }

    @Override
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.b(i, i2, bArr);
    }

    @Override
    public final void v(ie ieVar, int i) {
        switch (this.a) {
            case 27:
                ieVar.dismiss();
                return;
            default:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new ytc());
                    return;
                }
                return;
        }
    }

    public c17(byte b) {
        this.a = b;
    }

    @Override
    public final void g(kz8 kz8Var) {
    }
}
