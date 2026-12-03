package defpackage;

import android.graphics.SurfaceTexture;
public interface jlc {
    void onError(llc llcVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(bk bkVar);

    void onSeekFinished(bk bkVar);

    void onSeekStarted(bk bkVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
