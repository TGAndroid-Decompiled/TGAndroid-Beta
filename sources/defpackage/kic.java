package defpackage;

import android.graphics.SurfaceTexture;
public interface kic {
    void onError(mic micVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(uk ukVar);

    void onSeekFinished(uk ukVar);

    void onSeekStarted(uk ukVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
