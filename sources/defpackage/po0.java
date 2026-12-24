package defpackage;

import android.graphics.RectF;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.scilab.forge.jlatexmath.ParseException;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.voip.CallAudioDevice;
import org.webrtc.CallSessionFileRotatingLogSink;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.audio.JavaAudioDeviceModule;
public final class po0 implements mo0, d68, we, jyc, k5b, l5b, k21, k6b, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, ur9, q3b, ho9, a6d, cl {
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
        MediaController.x().A0(1, i, z, false);
    }

    @Override
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override
    public final void b(Object obj, float f) {
        sz0 sz0Var = (sz0) obj;
        sz0Var.c = f;
        sz0Var.f.invalidate();
        sz0Var.b0.setAlpha(f);
        sz0Var.J();
        sz0Var.H();
    }

    @Override
    public final String c(int i) {
        switch (this.a) {
            case 1:
                return String.valueOf(i);
            default:
                return String.format("%02d", Integer.valueOf(i * 5));
        }
    }

    @Override
    public final void mo15call() {
        throw null;
    }

    @Override
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override
    public final Boolean e(htc htcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return s3b.j(recyclerView);
    }

    @Override
    public final float get(Object obj) {
        return ((sz0) obj).c;
    }

    @Override
    public final RecyclerView h(View view) {
        return ((jm1) view).a;
    }

    @Override
    public final void j(int i) {
        if (i == 0) {
            yxa.B(3);
        } else if (i == 1) {
            yxa.B(0);
        } else if (i == 2) {
            yxa.B(1);
        } else if (i == 3) {
            yxa.B(2);
        }
    }

    @Override
    public final int n(h8c h8cVar, boolean z) {
        switch (this.a) {
            case 0:
                return l8c.q1(0.7f, l8c.u0(l8c.X5, h8cVar));
            default:
                return Integer.MIN_VALUE;
        }
    }

    @Override
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override
    public final void p(RecyclerView recyclerView) {
        dg9.a(recyclerView);
    }

    @Override
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 3:
                efVar.dismiss();
                return;
            case 4:
                efVar.dismiss();
                return;
            case 8:
                efVar.dismiss();
                return;
            case 9:
                efVar.dismiss();
                return;
            case 16:
                efVar.dismiss();
                return;
            default:
                efVar.dismiss();
                return;
        }
    }

    public po0(byte b) {
        this.a = b;
    }

    public po0(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void cancel() {
    }

    @Override
    public final void o() {
    }
}
