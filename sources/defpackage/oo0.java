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
public final class oo0 implements lo0, p58, we, bxc, l4b, m4b, i21, l5b, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, uq9, q2b, hn9, p4d, cl {
    public final byte a;

    public static RenderNode f(Object obj) {
        return (RenderNode) obj;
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
        rz0 rz0Var = (rz0) obj;
        rz0Var.c = f;
        rz0Var.f.invalidate();
        rz0Var.b0.setAlpha(f);
        rz0Var.J();
        rz0Var.H();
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
    public final void mo17call() {
        throw null;
    }

    @Override
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override
    public final Boolean e(yrc yrcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return s2b.j(recyclerView);
    }

    @Override
    public final float get(Object obj) {
        return ((rz0) obj).c;
    }

    @Override
    public final RecyclerView h(View view) {
        return ((hm1) view).a;
    }

    @Override
    public final void j(int i) {
        if (i == 0) {
            xwa.B(3);
        } else if (i == 1) {
            xwa.B(0);
        } else if (i == 2) {
            xwa.B(1);
        } else if (i == 3) {
            xwa.B(2);
        }
    }

    @Override
    public final int n(z6c z6cVar, boolean z) {
        switch (this.a) {
            case 0:
                return d7c.q1(0.7f, d7c.u0(d7c.X5, z6cVar));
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
        hd9.a(recyclerView);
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

    public oo0(byte b) {
        this.a = b;
    }

    public oo0(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void cancel() {
    }

    @Override
    public final void o() {
    }
}
