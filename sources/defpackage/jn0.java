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
public final class jn0 implements gn0, rv7, te, xjf, fpa, gpa, s01, eqa, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, re9, mna, eb9, vrf, qk {
    public final byte a;

    public static RenderNode h(Object obj) {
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
    public final String b(int i) {
        switch (this.a) {
            case 1:
                return String.valueOf(i);
            default:
                return String.format("%02d", Integer.valueOf(i * 5));
        }
    }

    @Override
    public final void c(Object obj, float f) {
        cy0 cy0Var = (cy0) obj;
        cy0Var.c = f;
        cy0Var.f.invalidate();
        cy0Var.b0.setAlpha(f);
        cy0Var.J();
        cy0Var.H();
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
    public final int e(wue wueVar, boolean z) {
        switch (this.a) {
            case 0:
                return ave.q1(0.7f, ave.u0(ave.X5, wueVar));
            default:
                return Integer.MIN_VALUE;
        }
    }

    @Override
    public final Boolean f(aff affVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return ona.j(recyclerView);
    }

    @Override
    public final float get(Object obj) {
        return ((cy0) obj).c;
    }

    @Override
    public final RecyclerView i(View view) {
        return ((bk1) view).a;
    }

    @Override
    public final void m(int i) {
        if (i == 0) {
            oia.B(3);
        } else if (i == 1) {
            oia.B(0);
        } else if (i == 2) {
            oia.B(1);
        } else if (i == 3) {
            oia.B(2);
        }
    }

    @Override
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override
    public final void q(bf bfVar, int i) {
        switch (this.a) {
            case 3:
                bfVar.dismiss();
                return;
            case 4:
                bfVar.dismiss();
                return;
            case 8:
                bfVar.dismiss();
                return;
            case 9:
                bfVar.dismiss();
                return;
            case 16:
                bfVar.dismiss();
                return;
            default:
                bfVar.dismiss();
                return;
        }
    }

    @Override
    public final void t(RecyclerView recyclerView) {
        dd8.a(recyclerView);
    }

    public jn0(byte b) {
        this.a = b;
    }

    public jn0(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void cancel() {
    }

    @Override
    public final void p() {
    }
}
