package defpackage;

import android.graphics.SurfaceTexture;
public interface klc {
    void onError(mlc mlcVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(ck ckVar);

    void onSeekFinished(ck ckVar);

    void onSeekStarted(ck ckVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
