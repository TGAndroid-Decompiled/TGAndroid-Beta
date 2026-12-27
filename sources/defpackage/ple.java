package defpackage;

import android.graphics.SurfaceTexture;
public interface ple {
    void onError(rle rleVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(nl nlVar);

    void onSeekFinished(nl nlVar);

    void onSeekStarted(nl nlVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
