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
public final class pn0 implements mn0, sy7, re, c8f, cua, dua, c11, bva, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, ji9, ksa, xe9, uff, ok {
    public final byte a;

    public static RenderNode h(Object obj) {
        return (RenderNode) obj;
    }

    public static Shader.TileMode j() {
        return Shader.TileMode.DECAL;
    }

    public static void k(String str) {
        throw new ParseException(str);
    }

    @Override
    public final void C(int i, int i2, boolean z) {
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
        ny0 ny0Var = (ny0) obj;
        ny0Var.c = f;
        ny0Var.f.invalidate();
        ny0Var.b0.setAlpha(f);
        ny0Var.J();
        ny0Var.H();
    }

    @Override
    public final void mo5call() {
        throw null;
    }

    @Override
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override
    public final int e(wie wieVar, boolean z) {
        switch (this.a) {
            case 0:
                return aje.q1(0.7f, aje.u0(aje.X5, wieVar));
            default:
                return Integer.MIN_VALUE;
        }
    }

    @Override
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return msa.j(recyclerView);
    }

    @Override
    public final float get(Object obj) {
        return ((ny0) obj).c;
    }

    @Override
    public final RecyclerView i(View view) {
        return ((sk1) view).a;
    }

    @Override
    public final void m(int i) {
        if (i == 0) {
            fna.B(3);
        } else if (i == 1) {
            fna.B(0);
        } else if (i == 2) {
            fna.B(1);
        } else if (i == 3) {
            fna.B(2);
        }
    }

    @Override
    public final void n(RecyclerView recyclerView) {
        g59.a(recyclerView);
    }

    @Override
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 3:
                zeVar.dismiss();
                return;
            case 4:
                zeVar.dismiss();
                return;
            case 8:
                zeVar.dismiss();
                return;
            case 9:
                zeVar.dismiss();
                return;
            case 16:
                zeVar.dismiss();
                return;
            default:
                zeVar.dismiss();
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
    public final void cancel() {
    }

    @Override
    public final void o() {
    }
}
