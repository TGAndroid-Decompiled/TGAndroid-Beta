package defpackage;

import android.graphics.SurfaceTexture;
public interface rnc {
    void onError(tnc tncVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(nk nkVar);

    void onSeekFinished(nk nkVar);

    void onSeekStarted(nk nkVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
