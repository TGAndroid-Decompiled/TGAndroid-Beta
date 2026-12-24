package defpackage;

import android.graphics.SurfaceTexture;
public interface k2d {
    void onError(m2d m2dVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(pl plVar);

    void onSeekFinished(pl plVar);

    void onSeekStarted(pl plVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
