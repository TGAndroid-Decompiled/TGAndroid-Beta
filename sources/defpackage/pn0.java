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
public final class pn0 implements lw7, nd, ekc, bta, cta, k01, dua, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, tg9, rra, gd9, nqc, lm0, pj, qr5 {
    public final byte a;

    public static RenderNode g(Object obj) {
        return (RenderNode) obj;
    }

    public static Shader.TileMode i() {
        return Shader.TileMode.DECAL;
    }

    public static void j(String str) {
        throw new ParseException(str);
    }

    @Override
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override
    public final float b(RecyclerView recyclerView) {
        return tra.j(recyclerView);
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof u89) {
            u89 u89Var = (u89) t;
            u89Var.L(0);
            u89Var.stop();
            u89Var.P(false, 0.0f);
        }
    }

    @Override
    public final String c(int i) {
        return String.format("%02d", Integer.valueOf(i * 5));
    }

    @Override
    public final void mo25call() {
        throw null;
    }

    @Override
    public final void d(Object obj, float f) {
        vx0 vx0Var = (vx0) obj;
        vx0Var.c = f;
        vx0Var.f.invalidate();
        vx0Var.Y.setAlpha(f);
        vx0Var.J();
        vx0Var.H();
    }

    @Override
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override
    public final Boolean e(rfc rfcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final float get(Object obj) {
        return ((vx0) obj).c;
    }

    @Override
    public final RecyclerView h(View view) {
        return ((dk1) view).a;
    }

    @Override
    public final int k(hvb hvbVar, boolean z) {
        return Integer.MIN_VALUE;
    }

    @Override
    public final void l(int i) {
        if (i == 0) {
            tla.z(3);
        } else if (i == 1) {
            tla.z(0);
        } else if (i == 2) {
            tla.z(1);
        } else if (i == 3) {
            tla.z(2);
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        switch (this.a) {
            case 1:
                qdVar.dismiss();
                return;
            case 2:
                qdVar.dismiss();
                return;
            case 6:
                qdVar.dismiss();
                return;
            case 7:
                qdVar.dismiss();
                return;
            case 14:
                qdVar.dismiss();
                return;
            default:
                qdVar.dismiss();
                return;
        }
    }

    @Override
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override
    public final void q(RecyclerView recyclerView) {
        io9.d(recyclerView);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        switch (this.a) {
            case 27:
                MediaController.z().F0(1, i, z, false);
                return;
            default:
                MediaController.z().F0(1, i, z, false);
                return;
        }
    }

    public pn0(byte b) {
        this.a = b;
    }

    public pn0(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void cancel() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void z0(int i, Drawable drawable) {
    }
}
