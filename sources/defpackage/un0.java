package defpackage;

import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.Shader;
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
public final class un0 implements sw7, td, lkc, ota, pta, p01, mua, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, eh9, esa, pd9, uqc, qm0, vj, xr5 {
    public final byte a;

    public static RenderNode f(Object obj) {
        return (RenderNode) obj;
    }

    public static Shader.TileMode i() {
        return Shader.TileMode.DECAL;
    }

    public static void k(String str) {
        throw new ParseException(str);
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        switch (this.a) {
            case 27:
                MediaController.z().F0(1, i, z, false);
                return;
            default:
                MediaController.z().F0(1, i, z, false);
                return;
        }
    }

    @Override
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override
    public final float b(RecyclerView recyclerView) {
        return gsa.j(recyclerView);
    }

    @Override
    public final void c(Object obj, float f) {
        ay0 ay0Var = (ay0) obj;
        ay0Var.c = f;
        ay0Var.f.invalidate();
        ay0Var.Y.setAlpha(f);
        ay0Var.J();
        ay0Var.H();
    }

    @Override
    public final void mo11call() {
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
    public final RecyclerView g(View view) {
        return ((jk1) view).a;
    }

    @Override
    public final float get(Object obj) {
        return ((ay0) obj).c;
    }

    @Override
    public final Boolean h(yfc yfcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final void j(int i) {
        if (i == 0) {
            fma.z(3);
        } else if (i == 1) {
            fma.z(0);
        } else if (i == 2) {
            fma.z(1);
        } else if (i == 3) {
            fma.z(2);
        }
    }

    @Override
    public final int l(nvb nvbVar, boolean z) {
        return Integer.MIN_VALUE;
    }

    @Override
    public final void o(RecyclerView recyclerView) {
        to9.d(recyclerView);
    }

    @Override
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override
    public final void r(wd wdVar, int i) {
        switch (this.a) {
            case 1:
                wdVar.dismiss();
                return;
            case 2:
                wdVar.dismiss();
                return;
            case 6:
                wdVar.dismiss();
                return;
            case 7:
                wdVar.dismiss();
                return;
            case 14:
                wdVar.dismiss();
                return;
            default:
                wdVar.dismiss();
                return;
        }
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof d99) {
            d99 d99Var = (d99) t;
            d99Var.L(0);
            d99Var.stop();
            d99Var.P(false, 0.0f);
        }
    }

    public un0(byte b) {
        this.a = b;
    }

    public un0(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void cancel() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void D(int i, Drawable drawable) {
    }
}
