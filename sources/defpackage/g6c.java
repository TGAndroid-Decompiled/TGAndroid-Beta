package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.view.TextureView;
import android.view.View;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.messenger.voip.VoIPService;
import org.webrtc.EglBase;
import org.webrtc.Logging;
import org.webrtc.RendererCommon;
import org.webrtc.ThreadUtils;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public class g6c extends TextureView implements TextureView.SurfaceTextureListener, VideoSink, RendererCommon.RendererEvents {
    public boolean H;
    public int I;
    public e6c J;
    public int K;
    public VideoSink L;
    public Runnable M;
    public int N;
    public boolean O;
    public final String a;
    public final n8d b;
    public final f6c c;
    public RendererCommon.RendererEvents d;
    public int e;
    public int f;
    public int h;
    public int n;
    public boolean r;
    public int s;
    public int w;
    public boolean x;
    public boolean y;

    public g6c(Context context) {
        super(context);
        ?? obj = new Object();
        RendererCommon.ScalingType scalingType = RendererCommon.ScalingType.SCALE_ASPECT_BALANCED;
        obj.a = n8d.a(scalingType);
        obj.b = n8d.a(scalingType);
        this.b = obj;
        String resourceName = getResourceName();
        this.a = resourceName;
        this.c = new f6c(resourceName);
        setSurfaceTextureListener(this);
    }

    private String getResourceName() {
        try {
            return getResources().getResourceEntryName(getId());
        } catch (Resources.NotFoundException unused) {
            return "";
        }
    }

    public final void a() {
        f6c f6cVar = this.c;
        synchronized (f6cVar.c) {
            c1 c1Var = f6cVar.d;
            if (c1Var != null) {
                c1Var.postAtFrontOfQueue(new h5d(f6cVar, (byte) 1));
            }
        }
        f6cVar.a = false;
        this.c.S = false;
    }

    public final void b(EglBase.Context context, RendererCommon.RendererEvents rendererEvents) {
        c(context, rendererEvents, EglBase.CONFIG_PLAIN, new j6d());
    }

    public final void c(EglBase.Context context, RendererCommon.RendererEvents rendererEvents, int[] iArr, j6d j6dVar) {
        ThreadUtils.checkIsOnMainThread();
        this.d = rendererEvents;
        this.e = 0;
        this.f = 0;
        f6c f6cVar = this.c;
        f6cVar.getClass();
        ThreadUtils.checkIsOnMainThread();
        f6cVar.P = this;
        synchronized (f6cVar.Q) {
            f6cVar.S = false;
            f6cVar.T = 0;
            f6cVar.U = 0;
            f6cVar.V = 0;
        }
        f6cVar.b(context, iArr, j6dVar);
    }

    public final void d() {
        int i;
        int i2;
        if (this.O) {
            i = OrientationHelper.cameraOrientation;
        } else {
            i = 0;
        }
        boolean z = this.y;
        if (z) {
            i = 360 - i;
        }
        int i3 = -i;
        if (this.O) {
            int i4 = this.I;
            if (i4 == 1) {
                if (z) {
                    i2 = 90;
                } else {
                    i2 = -90;
                }
            } else if (i4 == 3) {
                if (z) {
                    i2 = 270;
                } else {
                    i2 = -270;
                }
            }
            i3 += i2;
        }
        this.c.i(i3);
        this.c.h(this.y);
    }

    public final void e() {
        f6c f6cVar = this.c;
        f6cVar.c("Releasing.");
        CountDownLatch countDownLatch = new CountDownLatch(1);
        synchronized (f6cVar.c) {
            c1 c1Var = f6cVar.d;
            if (c1Var == null) {
                f6cVar.c("Already released");
            } else {
                c1Var.postAtFrontOfQueue(new yvc(f6cVar, countDownLatch, (byte) 22));
                f6cVar.d.post(new yvc(f6cVar, f6cVar.d.getLooper(), (byte) 23));
                f6cVar.d = null;
                ThreadUtils.awaitUninterruptibly(countDownLatch);
                synchronized (f6cVar.y) {
                    VideoFrame videoFrame = f6cVar.H;
                    if (videoFrame != null) {
                        videoFrame.release();
                        f6cVar.H = null;
                    }
                }
                f6cVar.c("Releasing done.");
            }
        }
        e6c e6cVar = this.J;
        if (e6cVar != null) {
            e6cVar.stop();
        }
    }

    public final void f() {
        View view;
        float f;
        float f2;
        float min;
        if (this.J != null && this.e != 0 && this.f != 0 && (view = (View) getParent()) != null) {
            int orientation = this.J.getOrientation();
            float measuredWidth = getMeasuredWidth();
            float measuredHeight = getMeasuredHeight();
            float measuredWidth2 = view.getMeasuredWidth();
            float measuredHeight2 = view.getMeasuredHeight();
            if (orientation != 90 && orientation != 270) {
                f2 = measuredWidth;
                f = measuredHeight;
            } else {
                f = measuredWidth;
                f2 = measuredHeight;
            }
            float f3 = f2 / measuredWidth;
            float f4 = f / measuredHeight;
            if (f2 < f) {
                min = Math.max(f3, f4);
            } else {
                min = Math.min(f3, f4);
            }
            float f5 = f2 * min;
            float f6 = f * min;
            if (Math.abs((f5 / f6) - (measuredWidth2 / measuredHeight2)) < 0.1f) {
                min *= Math.max(measuredWidth2 / f5, measuredHeight2 / f6);
            }
            if (orientation == 270) {
                orientation = -90;
            }
            animate().scaleX(min).scaleY(min).rotation(-orientation).setDuration(180L).start();
        }
    }

    public final void g() {
        ThreadUtils.checkIsOnMainThread();
        if (this.r && this.e != 0 && this.f != 0 && getWidth() != 0 && getHeight() != 0) {
            float width = getWidth() / getHeight();
            int i = this.e;
            int i2 = this.f;
            if (i / i2 > width) {
                i = (int) (i2 * width);
            } else {
                i2 = (int) (i2 / width);
            }
            int min = Math.min(getWidth(), i);
            int min2 = Math.min(getHeight(), i2);
            StringBuilder sb = new StringBuilder("updateSurfaceSize. Layout size: ");
            sb.append(getWidth());
            sb.append("x");
            sb.append(getHeight());
            sb.append(", frame size: ");
            sb.append(this.e);
            sb.append("x");
            yw2.w(sb, this.f, ", requested surface size: ", min, "x");
            sb.append(min2);
            sb.append(", old surface size: ");
            sb.append(this.s);
            sb.append("x");
            sb.append(this.w);
            String sb2 = sb.toString();
            Logging.d("TextureViewRenderer", this.a + ": " + sb2);
            if (min == this.s && min2 == this.w) {
                return;
            }
            this.s = min;
            this.w = min2;
            return;
        }
        this.w = 0;
        this.s = 0;
    }

    public final void h() {
        int i;
        int i2;
        int i3 = this.n;
        if (i3 != 0 && (i = this.h) != 0) {
            if (this.H) {
                if (this.O) {
                    if (this.I == 0) {
                        i = i3;
                        i3 = i;
                    }
                } else {
                    int i4 = this.N;
                    if (i4 != 0 && i4 != 180 && i4 != -180) {
                        i2 = i3;
                    } else {
                        i2 = i;
                    }
                    if (i4 != 0 && i4 != 180 && i4 != -180) {
                        i3 = i;
                    }
                    i = i2;
                }
            } else {
                int i5 = this.N - OrientationHelper.cameraOrientation;
                if (i5 != 0 && i5 != 180 && i5 != -180) {
                    i = this.n;
                } else {
                    i = this.h;
                }
                if (i5 != 0 && i5 != 180 && i5 != -180) {
                    i3 = this.h;
                } else {
                    i3 = this.n;
                }
            }
            if (this.e != i || this.f != i3) {
                synchronized (this.c.Q) {
                    Runnable runnable = this.M;
                    if (runnable != null) {
                        cn.r(runnable);
                    }
                    cv cvVar = new cv(this, i, i3, (byte) 18);
                    this.M = cvVar;
                    if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                        cvVar.run();
                    } else {
                        cn.g3(cvVar);
                    }
                }
            }
        }
    }

    public void onFirstFrameRendered() {
        RendererCommon.RendererEvents rendererEvents = this.d;
        if (rendererEvents != null) {
            rendererEvents.onFirstFrameRendered();
        }
    }

    @Override
    public final void onFrame(VideoFrame videoFrame) {
        this.c.onFrame(videoFrame);
    }

    @Override
    public final void onFrameResolutionChanged(int r9, int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g6c.onFrameResolutionChanged(int, int, int):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        Point b;
        ThreadUtils.checkIsOnMainThread();
        if (!this.x && this.H) {
            h();
        }
        int i3 = this.K;
        n8d n8dVar = this.b;
        boolean z = this.x;
        if (i3 > 0) {
            b = n8dVar.b(z, View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i)), View.MeasureSpec.getMode(i)), View.MeasureSpec.makeMeasureSpec(Math.min(this.K, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2)), this.e, this.f);
        } else {
            b = n8dVar.b(z, i, i2, this.e, this.f);
        }
        setMeasuredDimension(b.x, b.y);
        if (this.e != 0 && this.f != 0) {
            f6c f6cVar = this.c;
            float measuredWidth = getMeasuredWidth() / getMeasuredHeight();
            if (f6cVar.J != measuredWidth) {
                synchronized (f6cVar.I) {
                    f6cVar.J = measuredWidth;
                }
            }
        }
        g();
    }

    @Override
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        ThreadUtils.checkIsOnMainThread();
        this.w = 0;
        this.s = 0;
        g();
        this.c.onSurfaceTextureAvailable(surfaceTexture, i, i2);
    }

    @Override
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        VideoSink videoSink = this.L;
        if (videoSink instanceof VoIPService.ProxyVideoSink) {
            VoIPService.ProxyVideoSink proxyVideoSink = (VoIPService.ProxyVideoSink) videoSink;
            proxyVideoSink.removeTarget(this);
            proxyVideoSink.removeBackground(this);
        }
        this.c.onSurfaceTextureDestroyed(surfaceTexture);
        return true;
    }

    @Override
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        this.s = i;
        this.w = i2;
        this.c.onSurfaceTextureSizeChanged(surfaceTexture, i, i2);
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        this.c.getClass();
    }

    public void setBackgroundRenderer(TextureView textureView) {
        if (!ml6.e(512)) {
            return;
        }
        if (textureView == null) {
            ThreadUtils.checkIsOnMainThread();
            this.c.f(null, true);
            return;
        }
        textureView.setSurfaceTextureListener(new r46(this, (byte) 4));
    }

    public void setEnableHardwareScaler(boolean z) {
        ThreadUtils.checkIsOnMainThread();
        this.r = z;
        g();
    }

    public void setFpsReduction(float f) {
        this.c.g(f);
    }

    public void setIsCamera(boolean z) {
        this.x = z;
        if (!z) {
            e6c e6cVar = new e6c(this);
            this.J = e6cVar;
            e6cVar.start();
        }
    }

    public void setMaxTextureSize(int i) {
        this.K = i;
    }

    public void setMirror(boolean z) {
        if (this.y != z) {
            this.y = z;
            if (this.H) {
                d();
            } else {
                this.c.h(z);
            }
            g();
            requestLayout();
        }
    }

    public void setParentSink(VideoSink videoSink) {
        this.L = videoSink;
    }

    public void setRotateTextureWithScreen(boolean z) {
        if (this.H != z) {
            this.H = z;
            requestLayout();
        }
    }

    @Override
    public void setRotation(float f) {
        super.setRotation(f);
    }

    @Override
    public void setRotationX(float f) {
        super.setRotationX(f);
    }

    @Override
    public void setRotationY(float f) {
        super.setRotationY(f);
    }

    public void setScalingType(RendererCommon.ScalingType scalingType) {
        ThreadUtils.checkIsOnMainThread();
        n8d n8dVar = this.b;
        n8dVar.getClass();
        n8dVar.a = n8d.a(scalingType);
        n8dVar.b = n8d.a(scalingType);
        requestLayout();
    }

    public void setScreenRotation(int i) {
        this.I = i;
        d();
        h();
    }

    public void setUseCameraRotation(boolean z) {
        if (this.O != z) {
            this.O = z;
            d();
            h();
        }
    }
}
