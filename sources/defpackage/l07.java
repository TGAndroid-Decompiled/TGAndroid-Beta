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
public final class l07 implements xt2, t07, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, p5c, yj0, sm5, CallAudioDevice.SamplesCallback, ed, zd3, loa, moa {
    public final byte a;

    public static NotificationChannel c(Object obj) {
        return (NotificationChannel) obj;
    }

    public static void e(Object obj) {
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
        qi8 qi8Var = (qi8) obj;
        switch (this.a) {
            case 1:
                qi8Var.K0();
                return;
            case 2:
                qi8Var.J0();
                return;
            default:
                qi8Var.stop();
                return;
        }
    }

    @Override
    public final Object apply(Object obj) {
        wg7 wg7Var = (wg7) obj;
        wg7Var.getClass();
        xy8 xy8Var = py8.a;
        xy8Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            xy8Var.b(wg7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override
    public final void b(Object obj, float f) {
        hw7 hw7Var = (hw7) obj;
        switch (this.a) {
            case 26:
                hw7Var.f = f;
                if (!hw7Var.E || hw7Var.G) {
                    hw7Var.c.setStrokeWidth(gl.S1(hw7Var.w, hw7Var.x, f));
                    hw7Var.f();
                }
                hw7Var.invalidate();
                return;
            default:
                hw7Var.n = f;
                if (!hw7Var.E || hw7Var.G) {
                    hw7Var.f();
                }
                hw7Var.invalidate();
                return;
        }
    }

    @Override
    public final Object call(long j) {
        switch (this.a) {
            case 5:
                return MediaSource.c(j);
            case 6:
                return MediaStream.h(j);
            case 7:
                return MediaStreamTrack.c(j);
            case 8:
                return MediaStreamTrack.d(j);
            case 9:
                return MediaStreamTrack.b(j);
            default:
                return MediaStreamTrack.a(j);
        }
    }

    @Override
    public final boolean d(int i, int i2, int i3, int i4, int i5) {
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
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 11:
                return TLRPC.Peer.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TL_account.WebBrowserSettings.TLdeserialize(inputSerializedData, i, z);
            case 13:
                return TLRPC.MessageEntity.TLdeserialize(inputSerializedData, i, z);
            default:
                return TL_ephemeral.EphemeralMessage.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final float get(Object obj) {
        hw7 hw7Var = (hw7) obj;
        switch (this.a) {
            case 25:
                return hw7Var.f;
            case 26:
            default:
                return hw7Var.s;
            case 27:
                return hw7Var.n;
        }
    }

    @Override
    public final Object m(cz6 cz6Var, by6 by6Var, int i) {
        pmf pmfVar = cz6Var.e;
        cz6Var.q(by6Var);
        pmfVar.getClass();
        return cqe.c(new tca(-6));
    }

    @Override
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.b(i, i2, bArr);
    }

    @Override
    public final void w(hd hdVar, int i) {
        switch (this.a) {
            case 22:
                hdVar.dismiss();
                return;
            default:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new otc());
                    return;
                }
                return;
        }
    }

    public l07(byte b) {
        this.a = b;
    }

    @Override
    public final void g(bz8 bz8Var) {
    }
}
