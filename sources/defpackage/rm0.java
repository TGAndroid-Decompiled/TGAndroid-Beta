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
public final class rm0 implements yr7, ed, ffc, loa, moa, mz0, lpa, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, mc9, gna, nlc, y89, nl0, gj, no5 {
    public final byte a;

    public static RenderNode f(Object obj) {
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
    public final void b(Object obj, float f) {
        xw0 xw0Var = (xw0) obj;
        xw0Var.c = f;
        xw0Var.f.invalidate();
        xw0Var.Y.setAlpha(f);
        xw0Var.J();
        xw0Var.H();
    }

    @Override
    public final String c(int i) {
        return String.format("%02d", Integer.valueOf(i * 5));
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
    public final Boolean e(tac tacVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return ina.j(recyclerView);
    }

    @Override
    public final float get(Object obj) {
        return ((xw0) obj).c;
    }

    @Override
    public final RecyclerView j(View view) {
        return ((ej1) view).a;
    }

    @Override
    public final int k(kqb kqbVar, boolean z) {
        return Integer.MIN_VALUE;
    }

    @Override
    public final void l(int i) {
        if (i == 0) {
            kha.z(3);
        } else if (i == 1) {
            kha.z(0);
        } else if (i == 2) {
            kha.z(1);
        } else if (i == 3) {
            kha.z(2);
        }
    }

    @Override
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$1(audioSamples);
    }

    @Override
    public final void p(RecyclerView recyclerView) {
        ck9.d(recyclerView);
    }

    @Override
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof j49) {
            j49 j49Var = (j49) t;
            j49Var.K(0);
            j49Var.stop();
            j49Var.O(false, 0.0f);
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        switch (this.a) {
            case 1:
                hdVar.dismiss();
                return;
            case 2:
                hdVar.dismiss();
                return;
            case 6:
                hdVar.dismiss();
                return;
            case 7:
                hdVar.dismiss();
                return;
            case 14:
                hdVar.dismiss();
                return;
            default:
                hdVar.dismiss();
                return;
        }
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        switch (this.a) {
            case 27:
                MediaController.z().G0(1, i, z, false);
                return;
            default:
                MediaController.z().G0(1, i, z, false);
                return;
        }
    }

    public rm0(byte b) {
        this.a = b;
    }

    public rm0(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void cancel() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void z(int i, Drawable drawable) {
    }
}
