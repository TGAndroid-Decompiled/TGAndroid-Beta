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
public final class rn0 implements js7, fe, qfc, toa, uoa, l01, tpa, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, wc9, pna, ylc, h99, nm0, hk, jp5 {
    public final byte a;

    public static RenderNode h(Object obj) {
        return (RenderNode) obj;
    }

    public static void j(String str) {
        throw new ParseException(str);
    }

    @Override
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override
    public final void b(Object obj, float f) {
        wx0 wx0Var = (wx0) obj;
        wx0Var.c = f;
        wx0Var.f.invalidate();
        wx0Var.Y.setAlpha(f);
        wx0Var.J();
        wx0Var.H();
    }

    @Override
    public final String c(int i) {
        return String.format("%02d", Integer.valueOf(i * 5));
    }

    @Override
    public final void mo24call() {
        throw null;
    }

    @Override
    public final Boolean d(ebc ebcVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override
    public final int e(wqb wqbVar, boolean z) {
        return Integer.MIN_VALUE;
    }

    @Override
    public final float g(RecyclerView recyclerView) {
        return rna.j(recyclerView);
    }

    @Override
    public final float get(Object obj) {
        return ((wx0) obj).c;
    }

    @Override
    public final RecyclerView k(View view) {
        return ((dk1) view).a;
    }

    @Override
    public final void l(int i) {
        if (i == 0) {
            rha.z(3);
        } else if (i == 1) {
            rha.z(0);
        } else if (i == 2) {
            rha.z(1);
        } else if (i == 3) {
            rha.z(2);
        }
    }

    @Override
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$1(audioSamples);
    }

    @Override
    public final void q(RecyclerView recyclerView) {
        mk9.d(recyclerView);
    }

    @Override
    public final void v(ie ieVar, int i) {
        switch (this.a) {
            case 1:
                ieVar.dismiss();
                return;
            case 2:
                ieVar.dismiss();
                return;
            case 6:
                ieVar.dismiss();
                return;
            case 7:
                ieVar.dismiss();
                return;
            case 14:
                ieVar.dismiss();
                return;
            default:
                ieVar.dismiss();
                return;
        }
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof q49) {
            q49 q49Var = (q49) t;
            q49Var.K(0);
            q49Var.stop();
            q49Var.O(false, 0.0f);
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

    public rn0(byte b) {
        this.a = b;
    }

    public rn0(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void cancel() {
    }

    @Override
    public final void n() {
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }
}
