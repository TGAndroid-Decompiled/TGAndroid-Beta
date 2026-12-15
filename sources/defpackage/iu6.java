package defpackage;

import android.graphics.SurfaceTexture;
import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.PhotoViewer;
public final class iu6 implements tpc {
    public final int a;
    public final bb7 b;
    public final int[] c;
    public final boolean d;
    public final MediaController e;

    public iu6(MediaController mediaController, int i, bb7 bb7Var, int[] iArr, boolean z) {
        this.e = mediaController;
        this.a = i;
        this.b = bb7Var;
        this.c = iArr;
        this.d = z;
    }

    @Override
    public final void onError(vpc vpcVar, Exception exc) {
        cg4.g(exc, true);
    }

    @Override
    public final void onRenderedFirstFrame() {
        ConcurrentHashMap concurrentHashMap = MediaController.K1;
        MediaController mediaController = this.e;
        mediaController.E();
        gy gyVar = mediaController.M0;
        if (gyVar != null && !gyVar.d) {
            mediaController.N0 = true;
            gyVar.setDrawingReady(true);
            mediaController.O0.setTag(1);
        }
        if (mediaController.F0 != null && gp.w()) {
            mediaController.F0.s0(true);
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        MediaController mediaController = this.e;
        if (this.a != mediaController.n0) {
            return;
        }
        mediaController.F0(this.b, this.c, this.d, z, i);
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        if (this.e.F0 == null || !PhotoViewer.C0() || PhotoViewer.r0().S2 == null) {
            return false;
        }
        PhotoViewer.r0().T2 = surfaceTexture;
        return true;
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2;
        if (i2 == 0) {
            f2 = 1.0f;
        } else {
            f2 = (i * f) / i2;
        }
        MediaController mediaController = this.e;
        mediaController.P0 = f2;
        gy gyVar = mediaController.M0;
        if (gyVar != null) {
            gyVar.a(f2, 0);
        }
    }

    @Override
    public final void onSeekFinished(ok okVar) {
    }

    @Override
    public final void onSeekStarted(ok okVar) {
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override
    public final void onRenderedFirstFrame(ok okVar) {
    }
}
