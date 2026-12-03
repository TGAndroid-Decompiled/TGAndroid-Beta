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
public final class on0 implements av7, md, oic, ora, pra, j01, qsa, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, nf9, kqa, woc, yb9, km0, oj, hr5 {
    public final byte a;

    public static RenderNode g(Object obj) {
        return (RenderNode) obj;
    }

    public static Shader.TileMode h() {
        return Shader.TileMode.DECAL;
    }

    public static void j(String str) {
        throw new ParseException(str);
    }

    @Override
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof k79) {
            k79 k79Var = (k79) t;
            k79Var.L(0);
            k79Var.stop();
            k79Var.P(false, 0.0f);
        }
    }

    @Override
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override
    public final float b(RecyclerView recyclerView) {
        return mqa.j(recyclerView);
    }

    @Override
    public final String c(int i) {
        return String.format("%02d", Integer.valueOf(i * 5));
    }

    @Override
    public final void mo19call() {
        throw null;
    }

    @Override
    public final void d(Object obj, float f) {
        ux0 ux0Var = (ux0) obj;
        ux0Var.c = f;
        ux0Var.f.invalidate();
        ux0Var.Y.setAlpha(f);
        ux0Var.J();
        ux0Var.H();
    }

    @Override
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override
    public final Boolean e(bec becVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final float get(Object obj) {
        return ((ux0) obj).c;
    }

    @Override
    public final RecyclerView i(View view) {
        return ((dk1) view).a;
    }

    @Override
    public final void k(int i) {
        if (i == 0) {
            lka.z(3);
        } else if (i == 1) {
            lka.z(0);
        } else if (i == 2) {
            lka.z(1);
        } else if (i == 3) {
            lka.z(2);
        }
    }

    @Override
    public final int l(rtb rtbVar, boolean z) {
        return Integer.MIN_VALUE;
    }

    @Override
    public final void n(pd pdVar, int i) {
        switch (this.a) {
            case 1:
                pdVar.dismiss();
                return;
            case 2:
                pdVar.dismiss();
                return;
            case 6:
                pdVar.dismiss();
                return;
            case 7:
                pdVar.dismiss();
                return;
            case 14:
                pdVar.dismiss();
                return;
            default:
                pdVar.dismiss();
                return;
        }
    }

    @Override
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override
    public final void q(RecyclerView recyclerView) {
        cn9.d(recyclerView);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        switch (this.a) {
            case 27:
                MediaController.y().E0(1, i, z, false);
                return;
            default:
                MediaController.y().E0(1, i, z, false);
                return;
        }
    }

    public on0(byte b) {
        this.a = b;
    }

    public on0(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void cancel() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override
    public final void H(int i, Drawable drawable) {
    }
}
