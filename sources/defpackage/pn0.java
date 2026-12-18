package defpackage;

import android.graphics.RectF;
import android.graphics.RenderNode;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.scilab.forge.jlatexmath.ParseException;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.voip.CallAudioDevice;
import org.webrtc.CallSessionFileRotatingLogSink;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.audio.JavaAudioDeviceModule;
public final class pn0 implements mn0, o48, wd, xvc, o3b, p3b, k11, n4b, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, cq9, c2b, om9, q3d, ck {
    public final byte a;

    public static RenderNode f(Object obj) {
        return (RenderNode) obj;
    }

    public static void i(String str) {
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
        ty0 ty0Var = (ty0) obj;
        ty0Var.c = f;
        ty0Var.f.invalidate();
        ty0Var.b0.setAlpha(f);
        ty0Var.J();
        ty0Var.H();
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
    public final void mo24call() {
        throw null;
    }

    @Override
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override
    public final Boolean e(zqc zqcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return e2b.j(recyclerView);
    }

    @Override
    public final float get(Object obj) {
        return ((ty0) obj).c;
    }

    @Override
    public final RecyclerView j(View view) {
        return ((ll1) view).a;
    }

    @Override
    public final void n(int i) {
        if (i == 0) {
            hwa.z(3);
        } else if (i == 1) {
            hwa.z(0);
        } else if (i == 2) {
            hwa.z(1);
        } else if (i == 3) {
            hwa.z(2);
        }
    }

    @Override
    public final int o(f6c f6cVar, boolean z) {
        switch (this.a) {
            case 0:
                return j6c.p1(0.7f, j6c.u0(j6c.X5, f6cVar));
            default:
                return Integer.MIN_VALUE;
        }
    }

    @Override
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override
    public final void p(ee eeVar, int i) {
        switch (this.a) {
            case 3:
                eeVar.dismiss();
                return;
            case 4:
                eeVar.dismiss();
                return;
            case 8:
                eeVar.dismiss();
                return;
            case 9:
                eeVar.dismiss();
                return;
            case 16:
                eeVar.dismiss();
                return;
            default:
                eeVar.dismiss();
                return;
        }
    }

    @Override
    public final void s(RecyclerView recyclerView) {
        le9.b(recyclerView);
    }

    public pn0(byte b) {
        this.a = b;
    }

    public pn0(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void cancel() {
    }

    @Override
    public final void q() {
    }
}
