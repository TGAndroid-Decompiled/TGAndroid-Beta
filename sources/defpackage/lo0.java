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
public final class lo0 implements io0, y58, ve, phe, d5b, e5b, e21, d6b, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, or9, i3b, bo9, gpe, bl {
    public final byte a;

    public static RenderNode h(Object obj) {
        return (RenderNode) obj;
    }

    public static void k(String str) {
        throw new ParseException(str);
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        MediaController.x().A0(1, i, z, false);
    }

    @Override
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override
    public final void b(Object obj, float f) {
        nz0 nz0Var = (nz0) obj;
        nz0Var.c = f;
        nz0Var.f.invalidate();
        nz0Var.b0.setAlpha(f);
        nz0Var.J();
        nz0Var.H();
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
    public final void mo10call() {
        throw null;
    }

    @Override
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override
    public final Boolean e(lce lceVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final int f(krd krdVar, boolean z) {
        switch (this.a) {
            case 0:
                return ord.q1(0.7f, ord.u0(ord.X5, krdVar));
            default:
                return Integer.MIN_VALUE;
        }
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return k3b.j(recyclerView);
    }

    @Override
    public final float get(Object obj) {
        return ((nz0) obj).c;
    }

    @Override
    public final RecyclerView i(View view) {
        return ((dm1) view).a;
    }

    @Override
    public final void m(int i) {
        if (i == 0) {
            pxa.B(3);
        } else if (i == 1) {
            pxa.B(0);
        } else if (i == 2) {
            pxa.B(1);
        } else if (i == 3) {
            pxa.B(2);
        }
    }

    @Override
    public final void n(RecyclerView recyclerView) {
        de9.a(recyclerView);
    }

    @Override
    public final void o(df dfVar, int i) {
        switch (this.a) {
            case 3:
                dfVar.dismiss();
                return;
            case 4:
                dfVar.dismiss();
                return;
            case 8:
                dfVar.dismiss();
                return;
            case 9:
                dfVar.dismiss();
                return;
            case 16:
                dfVar.dismiss();
                return;
            default:
                dfVar.dismiss();
                return;
        }
    }

    @Override
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    public lo0(byte b) {
        this.a = b;
    }

    public lo0(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void cancel() {
    }

    @Override
    public final void p() {
    }
}
