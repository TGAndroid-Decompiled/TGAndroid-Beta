package defpackage;

import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.scilab.forge.jlatexmath.ParseException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.voip.CallAudioDevice;
import org.webrtc.CallSessionFileRotatingLogSink;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.audio.JavaAudioDeviceModule;
public final class ao0 implements kx7, ud, wkc, fua, gua, u01, dva, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, yh9, tsa, le9, drc, wm0, ak, at5 {
    public final byte a;

    public static RenderNode e(Object obj) {
        return (RenderNode) obj;
    }

    public static void i(String str) {
        throw new ParseException(str);
    }

    @Override
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof z99) {
            z99 z99Var = (z99) t;
            z99Var.L(0);
            z99Var.stop();
            z99Var.P(false, 0.0f);
        }
    }

    @Override
    public final void b(Object obj, float f) {
        fy0 fy0Var = (fy0) obj;
        fy0Var.c = f;
        fy0Var.f.invalidate();
        fy0Var.Y.setAlpha(f);
        fy0Var.J();
        fy0Var.H();
    }

    @Override
    public final void mo24call() {
        throw null;
    }

    @Override
    public final String d(int i) {
        return String.format("%02d", Integer.valueOf(i * 5));
    }

    @Override
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override
    public final float f(RecyclerView recyclerView) {
        return vsa.j(recyclerView);
    }

    @Override
    public final float get(Object obj) {
        return ((fy0) obj).c;
    }

    @Override
    public final Boolean h(ggc ggcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final RecyclerView j(View view) {
        return ((mk1) view).a;
    }

    @Override
    public final void k(int i) {
        if (i == 0) {
            uma.z(3);
        } else if (i == 1) {
            uma.z(0);
        } else if (i == 2) {
            uma.z(1);
        } else if (i == 3) {
            uma.z(2);
        }
    }

    @Override
    public final int m(ewb ewbVar, boolean z) {
        return Integer.MIN_VALUE;
    }

    @Override
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override
    public final void p(ce ceVar, int i) {
        switch (this.a) {
            case 1:
                ceVar.dismiss();
                return;
            case 2:
                ceVar.dismiss();
                return;
            case 6:
                ceVar.dismiss();
                return;
            case 7:
                ceVar.dismiss();
                return;
            case 14:
                ceVar.dismiss();
                return;
            default:
                ceVar.dismiss();
                return;
        }
    }

    @Override
    public final void r(RecyclerView recyclerView) {
        gp9.d(recyclerView);
    }

    @Override
    public final void s(int i, int i2, boolean z) {
        switch (this.a) {
            case 27:
                MediaController.y().B0(1, i, z, false);
                return;
            default:
                MediaController.y().B0(1, i, z, false);
                return;
        }
    }

    public ao0(byte b) {
        this.a = b;
    }

    public ao0(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override
    public final void cancel() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void y0(int i, Drawable drawable) {
    }
}
