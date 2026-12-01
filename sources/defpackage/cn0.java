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
public final class cn0 implements ku7, ed, rhc, yqa, zqa, xz0, xra, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, xe9, upa, ync, gb9, yl0, gj, oq5 {
    public final byte a;

    public static RenderNode h(Object obj) {
        return (RenderNode) obj;
    }

    public static void k(String str) {
        throw new ParseException(str);
    }

    @Override
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override
    public final void b(Object obj, float f) {
        ix0 ix0Var = (ix0) obj;
        ix0Var.c = f;
        ix0Var.f.invalidate();
        ix0Var.Y.setAlpha(f);
        ix0Var.J();
        ix0Var.H();
    }

    @Override
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof r69) {
            r69 r69Var = (r69) t;
            r69Var.K(0);
            r69Var.stop();
            r69Var.O(false, 0.0f);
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
    public final float d(RecyclerView recyclerView) {
        return wpa.j(recyclerView);
    }

    @Override
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override
    public final Boolean e(fdc fdcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final RecyclerView f(View view) {
        return ((qj1) view).a;
    }

    @Override
    public final float get(Object obj) {
        return ((ix0) obj).c;
    }

    @Override
    public final void j(int i) {
        if (i == 0) {
            vja.z(3);
        } else if (i == 1) {
            vja.z(0);
        } else if (i == 2) {
            vja.z(1);
        } else if (i == 3) {
            vja.z(2);
        }
    }

    @Override
    public final int l(ysb ysbVar, boolean z) {
        return Integer.MIN_VALUE;
    }

    @Override
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override
    public final void p(RecyclerView recyclerView) {
        mm9.d(recyclerView);
    }

    @Override
    public final void r(hd hdVar, int i) {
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
                MediaController.z().F0(1, i, z, false);
                return;
            default:
                MediaController.z().F0(1, i, z, false);
                return;
        }
    }

    public cn0(byte b) {
        this.a = b;
    }

    public cn0(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override
    public final void cancel() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void B0(int i, Drawable drawable) {
    }
}
