package defpackage;

import android.graphics.SurfaceTexture;
public interface vpc {
    void onError(xpc xpcVar, Exception exc);

    void onRenderedFirstFrame();

    void onRenderedFirstFrame(ok okVar);

    void onSeekFinished(ok okVar);

    void onSeekStarted(ok okVar);

    void onStateChanged(boolean z, int i);

    boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture);

    void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture);

    void onVideoSizeChanged(int i, int i2, int i3, float f);
}
