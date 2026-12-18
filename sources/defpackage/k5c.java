package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import java.util.concurrent.CountDownLatch;
import org.webrtc.Logging;
import org.webrtc.ThreadUtils;
import org.webrtc.VideoFrame;
public final class k5c extends m4d implements TextureView.SurfaceTextureListener {
    public l5c P;
    public final Object Q;
    public boolean R;
    public boolean S;
    public int T;
    public int U;
    public int V;

    public k5c(String str) {
        super(str);
        this.Q = new Object();
    }

    @Override
    public final void g(float f) {
        boolean z;
        synchronized (this.Q) {
            if (f == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            this.R = z;
        }
        super.g(f);
    }

    @Override
    public final void onFrame(VideoFrame videoFrame) {
        synchronized (this.Q) {
            if (!this.R) {
                if (this.T != videoFrame.getRotatedWidth() || this.U != videoFrame.getRotatedHeight() || this.V != videoFrame.getRotation()) {
                    Logging.d("TextureEglRenderer", this.b + ": " + ("Reporting frame resolution changed to " + videoFrame.getBuffer().getWidth() + "x" + videoFrame.getBuffer().getHeight() + " with rotation " + videoFrame.getRotation()));
                    l5c l5cVar = this.P;
                    if (l5cVar != null) {
                        l5cVar.onFrameResolutionChanged(videoFrame.getBuffer().getWidth(), videoFrame.getBuffer().getHeight(), videoFrame.getRotation());
                    }
                    this.T = videoFrame.getRotatedWidth();
                    this.U = videoFrame.getRotatedHeight();
                    this.V = videoFrame.getRotation();
                }
            }
        }
        super.onFrame(videoFrame);
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        ThreadUtils.checkIsOnMainThread();
        a(surfaceTexture, false);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ThreadUtils.checkIsOnMainThread();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        f(new zs3(countDownLatch, (byte) 1), false);
        ThreadUtils.awaitUninterruptibly(countDownLatch);
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ThreadUtils.checkIsOnMainThread();
        Logging.d("TextureEglRenderer", this.b + ": " + ("surfaceChanged: size: " + i + "x" + i2));
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
