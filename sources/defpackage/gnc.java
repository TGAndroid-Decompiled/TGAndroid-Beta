package defpackage;

import android.graphics.SurfaceTexture;
public interface gnc {
    void onError(inc incVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(ik ikVar);

    void onSeekFinished(ik ikVar);

    void onSeekStarted(ik ikVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
