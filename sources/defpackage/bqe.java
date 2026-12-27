package defpackage;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.os.HandlerThread;
import java.util.ArrayList;
import java.util.Iterator;
import org.webrtc.EglBase;
import org.webrtc.GlTextureFrameBuffer;
import org.webrtc.Logging;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
public abstract class bqe implements VideoSink {
    public VideoFrame H;
    public final Object I;
    public float J;
    public boolean K;
    public int L;
    public final GlTextureFrameBuffer M;
    public final aqe N;
    public final aqe O;
    public boolean a;
    public final String b;
    public final Object c;
    public c1 d;
    public final ArrayList e;
    public final Object f;
    public long h;
    public long n;
    public xpe r;
    public final dte s;
    public are w;
    public final Matrix x;
    public final Object y;

    public bqe(String str) {
        dte dteVar = new dte();
        this.c = new Object();
        this.e = new ArrayList();
        this.f = new Object();
        this.x = new Matrix();
        this.y = new Object();
        this.I = new Object();
        this.M = new GlTextureFrameBuffer(6408);
        this.N = new aqe(this, false);
        this.O = new aqe(this, true);
        this.b = str;
        this.s = dteVar;
    }

    public final void a(SurfaceTexture surfaceTexture, boolean z) {
        if (z) {
            this.O.a(surfaceTexture);
            synchronized (this.c) {
                c1 c1Var = this.d;
                if (c1Var != null) {
                    c1Var.post(this.O);
                } else {
                    mk4.b("can't create background surface. render thread is null");
                }
            }
            return;
        }
        this.N.a(surfaceTexture);
        e(this.N);
    }

    public final void b(EglBase.Context context, int[] iArr, are areVar) {
        synchronized (this.c) {
            if (this.d == null) {
                c("Initializing VoIPEglRenderer");
                this.w = areVar;
                this.a = false;
                HandlerThread handlerThread = new HandlerThread(this.b + "VoIPEglRenderer");
                handlerThread.start();
                c1 c1Var = new c1(handlerThread.getLooper(), new zpe((qqd) this), (byte) 14);
                this.d = c1Var;
                c1Var.post(new yle((qqd) this, context, iArr, (byte) 6));
                this.d.post(this.N);
            } else {
                throw new IllegalStateException(this.b + "Already initialized");
            }
        }
    }

    public final void c(String str) {
        Logging.d("VoIPEglRenderer", this.b + str);
    }

    public final void d(boolean z) {
        float f;
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            Matrix matrix = this.x;
            matrix.reset();
            matrix.preTranslate(0.5f, 0.5f);
            matrix.preRotate(this.L);
            if (this.K) {
                f = -1.0f;
            } else {
                f = 1.0f;
            }
            matrix.preScale(f, 1.0f);
            matrix.preScale(1.0f, -1.0f);
            matrix.preTranslate(-0.5f, -0.5f);
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                if (it.next() == null) {
                    if (!z) {
                        throw null;
                    }
                    it.remove();
                    throw null;
                }
                zwd.f();
            }
        }
    }

    public final void e(Runnable runnable) {
        synchronized (this.c) {
            c1 c1Var = this.d;
            if (c1Var != null) {
                c1Var.post(runnable);
            }
        }
    }

    public final void f(au3 au3Var, boolean z) {
        this.N.a(null);
        synchronized (this.c) {
            c1 c1Var = this.d;
            if (c1Var != null) {
                c1Var.removeCallbacks(this.N);
                this.d.postAtFrontOfQueue(new jbe(this, z, au3Var, (byte) 4));
            } else if (au3Var != null) {
                au3Var.run();
            }
        }
    }

    public void g(float f) {
        long j;
        c("setFpsReduction: " + f);
        synchronized (this.f) {
            long j2 = this.n;
            if (f <= 0.0f) {
                j = Long.MAX_VALUE;
                this.n = Long.MAX_VALUE;
            } else {
                j = 1.0E9f / f;
                this.n = j;
            }
            if (j != j2) {
                this.h = System.nanoTime();
            }
        }
    }

    public final void h(boolean z) {
        c("setMirrorHorizontally: " + z);
        synchronized (this.I) {
            this.K = z;
        }
    }

    public final void i(int i) {
        synchronized (this.I) {
            this.L = i;
        }
    }

    @Override
    public void onFrame(VideoFrame videoFrame) {
        synchronized (this.c) {
            if (this.d == null) {
                c("Dropping frame - Not initialized or already released.");
                return;
            }
            synchronized (this.y) {
                VideoFrame videoFrame2 = this.H;
                if (videoFrame2 != null) {
                    videoFrame2.release();
                }
                this.H = videoFrame;
                videoFrame.retain();
                this.d.post(new ype(this, (byte) 0));
            }
        }
    }
}
