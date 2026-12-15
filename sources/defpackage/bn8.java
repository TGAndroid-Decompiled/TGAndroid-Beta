package defpackage;

import android.graphics.SurfaceTexture;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.webrtc.EglBase;
import org.webrtc.EglRenderer;
import org.webrtc.GlRectDrawer;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public final class bn8 implements VideoSink {
    public final EglRenderer a;
    public SurfaceTexture b;
    public boolean c;

    public bn8(en8 en8Var) {
        EglRenderer eglRenderer = new EglRenderer("pip-egl");
        this.a = eglRenderer;
        eglRenderer.init(VideoCapturerDevice.getEglBase().getEglBaseContext(), EglBase.CONFIG_PLAIN, new GlRectDrawer());
        en8Var.setSurfaceTextureListener(new ey5(this, (byte) 1));
        SurfaceTexture surfaceTexture = en8Var.getSurfaceTexture();
        if (surfaceTexture != null && en8Var.a != null) {
            int width = en8Var.getWidth();
            int height = en8Var.getHeight();
            if (!this.c && this.b != surfaceTexture) {
                this.b = surfaceTexture;
                if (width > 0 && height > 0) {
                    eglRenderer.setLayoutAspectRatio(width / height);
                }
                eglRenderer.createEglSurface(surfaceTexture);
            }
        }
    }

    public final void a() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.a.release();
        this.b = null;
    }

    @Override
    public final void onFrame(VideoFrame videoFrame) {
        if (!this.c) {
            this.a.onFrame(videoFrame);
        }
    }
}
