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
public final class ao0 implements ky7, vd, wmc, qva, rva, u01, owa, JavaAudioDeviceModule.SamplesReadyCallback, NativeLifecycleLock.NativeDisposer, dj9, fua, qf9, etc, wm0, bk, xt5 {
    public final byte a;

    public static RenderNode f(Object obj) {
        return (RenderNode) obj;
    }

    public static void j(String str) {
        throw new ParseException(str);
    }

    @Override
    public final void H(int i, int i2, boolean z) {
        switch (this.a) {
            case 27:
                MediaController.y().A0(1, i, z, false);
                return;
            default:
                MediaController.y().A0(1, i, z, false);
                return;
        }
    }

    @Override
    public final void a(View view, RectF rectF) {
        view.invalidate();
    }

    @Override
    public final void b(Object obj, float f) {
        fy0 fy0Var = (fy0) obj;
        fy0Var.c = f;
        fy0Var.f.invalidate();
        fy0Var.Y.setAlpha(f);
        fy0Var.J();
        fy0Var.H();
    }

    @Override
    public final String c(int i) {
        return String.format("%02d", Integer.valueOf(i * 5));
    }

    @Override
    public final void mo10call() {
        throw null;
    }

    @Override
    public final float d(RecyclerView recyclerView) {
        return hua.j(recyclerView);
    }

    @Override
    public final void dispose(long j) {
        CallSessionFileRotatingLogSink.lambda$dispose$0(j);
    }

    @Override
    public final float get(Object obj) {
        return ((fy0) obj).c;
    }

    @Override
    public final RecyclerView h(View view) {
        return ((pk1) view).a;
    }

    @Override
    public final Boolean i(gic gicVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override
    public final void k(int i) {
        if (i == 0) {
            goa.z(3);
        } else if (i == 1) {
            goa.z(0);
        } else if (i == 2) {
            goa.z(1);
        } else if (i == 3) {
            goa.z(2);
        }
    }

    @Override
    public final int m(yxb yxbVar, boolean z) {
        return Integer.MIN_VALUE;
    }

    @Override
    public final void o(de deVar, int i) {
        switch (this.a) {
            case 1:
                deVar.dismiss();
                return;
            case 2:
                deVar.dismiss();
                return;
            case 6:
                deVar.dismiss();
                return;
            case 7:
                deVar.dismiss();
                return;
            case 14:
                deVar.dismiss();
                return;
            default:
                deVar.dismiss();
                return;
        }
    }

    @Override
    public final void onWebRtcAudioRecordSamplesReady(JavaAudioDeviceModule.AudioSamples audioSamples) {
        CallAudioDevice.lambda$createJavaModule$0(audioSamples);
    }

    @Override
    public final void r(RecyclerView recyclerView) {
        ps9.d(recyclerView);
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        Drawable t = imageReceiver.t();
        if (t instanceof db9) {
            db9 db9Var = (db9) t;
            db9Var.L(0);
            db9Var.stop();
            db9Var.P(false, 0.0f);
        }
    }

    public ao0(byte b) {
        this.a = b;
    }

    public ao0(Object obj, byte b) {
        this.a = b;
    }

    @Override
    public final void cancel() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override
    public final void x(int i, Drawable drawable) {
    }
}
