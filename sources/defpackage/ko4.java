package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Locale;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
public final class ko4 extends qv3 {
    public final float[] H;
    public final int[] I;
    public boolean J;
    public boolean K;
    public final to0 L;
    public yo0 M;
    public final po4 N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public boolean X;
    public int Y;
    public int Z;
    public final SurfaceTexture a;
    public int a0;
    public EGL10 b;
    public int b0;
    public EGLDisplay c;
    public final FloatBuffer c0;
    public EGLContext d;
    public boolean d0;
    public EGLSurface e;
    public long e0;
    public boolean f;
    public final jzb f0;
    public boolean g0;
    public final boolean h;
    public final Runnable h0;
    public volatile int n;
    public volatile int r;
    public Bitmap s;
    public final int w;
    public SurfaceTexture x;
    public boolean y;

    public ko4(SurfaceTexture surfaceTexture, Bitmap bitmap, int i, boolean z, boolean z2, to0 to0Var, int i2, int i3) {
        super("PhotoFilterGLThread", false);
        boolean z3;
        this.H = new float[16];
        this.I = new int[1];
        this.h0 = new io4(this, (byte) 1);
        this.a = surfaceTexture;
        this.n = i2;
        this.r = i3;
        this.s = bitmap;
        this.w = i;
        this.L = to0Var;
        if (to0Var != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.K = z3;
        if (z3) {
            yo0 yo0Var = new yo0();
            this.M = yo0Var;
            to0 to0Var2 = yo0Var.t;
            if (to0Var2 != null && to0Var2.m != null) {
                to0Var2.m = null;
            }
            yo0Var.t = to0Var;
            if (to0Var != null && to0Var.m != yo0Var) {
                to0Var.m = yo0Var;
                to0Var.d();
            }
        }
        this.h = false;
        po4 po4Var = new po4(false, null);
        this.N = po4Var;
        po4Var.i1 = z2;
        float[] fArr = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        if (z) {
            fArr[2] = 0.0f;
            fArr[0] = 1.0f;
            fArr[6] = 0.0f;
            fArr[4] = 1.0f;
        }
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        this.c0 = asFloatBuffer;
        asFloatBuffer.put(fArr);
        asFloatBuffer.position(0);
        start();
    }

    public final void a() {
        if (!this.d.equals(this.b.eglGetCurrentContext()) || !this.e.equals(this.b.eglGetCurrentSurface(12377))) {
            EGL10 egl10 = this.b;
            EGLDisplay eGLDisplay = this.c;
            EGLSurface eGLSurface = this.e;
            if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.d) && g41.a) {
                y50.x(this.b, new StringBuilder("eglMakeCurrent failed "));
            }
        }
    }

    public final void b(boolean z, boolean z2, boolean z3) {
        postRunnable(new jo4(this, z, z3, z2, (byte) 0));
    }

    public final void c(no4 no4Var) {
        postRunnable(new ln4(this, no4Var, (byte) 6));
    }

    public final void d() {
        int i;
        int i2;
        if (!this.d0 && (i = this.a0) > 0 && (i2 = this.b0) > 0) {
            this.N.i(this.s, this.w, this.I[0], i, i2);
            this.d0 = true;
            po4 po4Var = this.N;
            this.Y = po4Var.X0;
            this.Z = po4Var.Y0;
        }
    }

    public final boolean e(asb asbVar) {
        int i;
        String str;
        int h;
        int h2;
        if (asbVar != null) {
            i = asbVar.a();
        } else {
            i = 0;
        }
        if (i == 1) {
            str = cn.z2(null, 2131624062);
        } else if (i == 2) {
            str = cn.z2(null, 2131624063);
        } else {
            str = "";
        }
        if (i != 0) {
            h = po4.h(35633, "attribute vec4 position;uniform mat4 videoMatrix;attribute vec4 inputTexCoord;varying vec2 vTextureCoord;void main() {gl_Position = position;vTextureCoord = vec2(videoMatrix * inputTexCoord).xy;}");
            h2 = po4.h(35632, String.format(Locale.US, "%1$s\nvarying highp vec2 vTextureCoord;void main() {gl_FragColor = TEX(vTextureCoord);}", str));
        } else {
            h = po4.h(35633, "attribute vec4 position;uniform mat4 videoMatrix;attribute vec4 inputTexCoord;varying vec2 vTextureCoord;void main() {gl_Position = position;vTextureCoord = vec2(videoMatrix * inputTexCoord).xy;}");
            h2 = po4.h(35632, "#extension GL_OES_EGL_image_external : require\n" + "varying highp vec2 vTextureCoord;uniform sampler2D sTexture;void main() {gl_FragColor = texture2D(sTexture, vTextureCoord);}".replace("sampler2D", "samplerExternalOES"));
        }
        if (h == 0 || h2 == 0) {
            return false;
        }
        int i2 = this.S;
        if (i2 != 0) {
            GLES20.glDeleteProgram(i2);
        }
        int glCreateProgram = GLES20.glCreateProgram();
        this.S = glCreateProgram;
        GLES20.glAttachShader(glCreateProgram, h);
        GLES20.glAttachShader(this.S, h2);
        GLES20.glBindAttribLocation(this.S, 0, "position");
        GLES20.glBindAttribLocation(this.S, 1, "inputTexCoord");
        GLES20.glLinkProgram(this.S);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(this.S, 35714, iArr, 0);
        int i3 = iArr[0];
        int i4 = this.S;
        if (i3 == 0) {
            GLES20.glDeleteProgram(i4);
            this.S = 0;
        } else {
            this.T = GLES20.glGetAttribLocation(i4, "position");
            this.V = GLES20.glGetAttribLocation(this.S, "inputTexCoord");
            this.W = GLES20.glGetUniformLocation(this.S, "sourceImage");
            this.U = GLES20.glGetUniformLocation(this.S, "videoMatrix");
        }
        return true;
    }

    public final void f(int i, int i2) {
        if (this.M == null) {
            return;
        }
        postRunnable(new ho4(this, i, i2, (byte) 2));
    }

    public final void finish() {
        this.s = null;
        if (this.e != null) {
            EGL10 egl10 = this.b;
            EGLDisplay eGLDisplay = this.c;
            EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
            egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            this.b.eglDestroySurface(this.c, this.e);
            this.e = null;
        }
        EGLContext eGLContext = this.d;
        if (eGLContext != null) {
            to0 to0Var = this.L;
            if (to0Var != null) {
                synchronized (to0Var.f) {
                    if (to0Var.g == eGLContext) {
                        to0Var.g = null;
                    }
                }
            }
            this.b.eglDestroyContext(this.c, this.d);
            this.d = null;
        }
        EGLDisplay eGLDisplay2 = this.c;
        if (eGLDisplay2 != null) {
            this.b.eglTerminate(eGLDisplay2);
            this.c = null;
        }
        SurfaceTexture surfaceTexture = this.a;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
    }

    @Override
    public final void run() {
        EGLContext eGLContext;
        int i;
        int i2;
        yo0 yo0Var;
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.b = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        this.c = eglGetDisplay;
        boolean z = false;
        if (eglGetDisplay == EGL10.EGL_NO_DISPLAY) {
            if (g41.a) {
                y50.x(this.b, new StringBuilder("eglGetDisplay failed "));
            }
            finish();
        } else if (!this.b.eglInitialize(eglGetDisplay, new int[2])) {
            if (g41.a) {
                y50.x(this.b, new StringBuilder("eglInitialize failed "));
            }
            finish();
        } else {
            int[] iArr = new int[1];
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (!this.b.eglChooseConfig(this.c, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
                if (g41.a) {
                    y50.x(this.b, new StringBuilder("eglChooseConfig failed "));
                }
                finish();
            } else if (iArr[0] > 0) {
                EGLConfig eGLConfig = eGLConfigArr[0];
                int[] iArr2 = {12440, 2, 12344};
                to0 to0Var = this.L;
                if (to0Var != null) {
                    synchronized (to0Var.f) {
                        eGLContext = to0Var.g;
                        if (eGLContext == null) {
                            eGLContext = EGL10.EGL_NO_CONTEXT;
                        }
                    }
                } else {
                    eGLContext = EGL10.EGL_NO_CONTEXT;
                }
                EGLContext eglCreateContext = this.b.eglCreateContext(this.c, eGLConfig, eGLContext, iArr2);
                this.d = eglCreateContext;
                if (eglCreateContext == null) {
                    if (g41.a) {
                        y50.x(this.b, new StringBuilder("eglCreateContext failed "));
                    }
                    finish();
                } else {
                    to0 to0Var2 = this.L;
                    if (to0Var2 != null) {
                        to0Var2.a(eglCreateContext);
                    }
                    SurfaceTexture surfaceTexture = this.a;
                    if (surfaceTexture != null) {
                        EGLSurface eglCreateWindowSurface = this.b.eglCreateWindowSurface(this.c, eGLConfig, surfaceTexture, null);
                        this.e = eglCreateWindowSurface;
                        if (eglCreateWindowSurface != null && eglCreateWindowSurface != EGL10.EGL_NO_SURFACE) {
                            if (!this.b.eglMakeCurrent(this.c, eglCreateWindowSurface, eglCreateWindowSurface, this.d)) {
                                if (g41.a) {
                                    y50.x(this.b, new StringBuilder("eglMakeCurrent failed "));
                                }
                                finish();
                            } else {
                                int h = po4.h(35633, "attribute vec4 position;attribute vec2 inputTexCoord;varying vec2 vTextureCoord;void main() {gl_Position = position;vTextureCoord = inputTexCoord;}");
                                int h2 = po4.h(35632, "varying highp vec2 vTextureCoord;uniform sampler2D sTexture;void main() {gl_FragColor = texture2D(sTexture, vTextureCoord);}");
                                if (h != 0 && h2 != 0) {
                                    int glCreateProgram = GLES20.glCreateProgram();
                                    this.O = glCreateProgram;
                                    GLES20.glAttachShader(glCreateProgram, h);
                                    GLES20.glAttachShader(this.O, h2);
                                    GLES20.glBindAttribLocation(this.O, 0, "position");
                                    GLES20.glBindAttribLocation(this.O, 1, "inputTexCoord");
                                    GLES20.glLinkProgram(this.O);
                                    int[] iArr3 = new int[1];
                                    GLES20.glGetProgramiv(this.O, 35714, iArr3, 0);
                                    int i3 = iArr3[0];
                                    int i4 = this.O;
                                    if (i3 == 0) {
                                        GLES20.glDeleteProgram(i4);
                                        this.O = 0;
                                    } else {
                                        this.P = GLES20.glGetAttribLocation(i4, "position");
                                        this.Q = GLES20.glGetAttribLocation(this.O, "inputTexCoord");
                                        this.R = GLES20.glGetUniformLocation(this.O, "sourceImage");
                                    }
                                    if (e(null)) {
                                        Bitmap bitmap = this.s;
                                        if (bitmap != null) {
                                            i = bitmap.getWidth();
                                            i2 = this.s.getHeight();
                                        } else {
                                            i = this.a0;
                                            i2 = this.b0;
                                        }
                                        int i5 = i;
                                        int i6 = i2;
                                        if (this.f0 != null) {
                                            GLES20.glGenTextures(1, this.I, 0);
                                            Matrix.setIdentityM(this.H, 0);
                                            SurfaceTexture surfaceTexture2 = new SurfaceTexture(this.I[0]);
                                            this.x = surfaceTexture2;
                                            surfaceTexture2.setOnFrameAvailableListener(new td1(this, (byte) 1));
                                            GLES20.glBindTexture(36197, this.I[0]);
                                            GLES20.glTexParameterf(36197, 10240, 9729.0f);
                                            GLES20.glTexParameterf(36197, 10241, 9728.0f);
                                            GLES20.glTexParameteri(36197, 10242, 33071);
                                            GLES20.glTexParameteri(36197, 10243, 33071);
                                            cn.g3(new io4(this, (byte) 2));
                                        }
                                        if (this.K && (yo0Var = this.M) != null && !yo0Var.b(this.n / this.r, this.L.a ? 1 : 0)) {
                                            tk4.d("Failed to create uiBlurFramebuffer");
                                            this.K = false;
                                            this.M = null;
                                        }
                                        if (!this.N.a()) {
                                            finish();
                                        } else {
                                            if (i5 != 0 && i6 != 0) {
                                                this.N.i(this.s, this.w, this.I[0], i5, i6);
                                                this.d0 = true;
                                                po4 po4Var = this.N;
                                                this.Y = po4Var.X0;
                                                this.Z = po4Var.Y0;
                                            }
                                            z = true;
                                        }
                                    }
                                }
                            }
                        } else {
                            if (g41.a) {
                                y50.x(this.b, new StringBuilder("createWindowSurface failed "));
                            }
                            finish();
                        }
                    } else {
                        finish();
                    }
                }
            } else {
                if (g41.a) {
                    tk4.d("eglConfig not initialized");
                }
                finish();
            }
        }
        this.f = z;
        super.run();
    }

    public ko4(SurfaceTexture surfaceTexture, jzb jzbVar, asb asbVar, to0 to0Var, int i, int i2) {
        super("VideoFilterGLThread", false);
        this.H = new float[16];
        this.I = new int[1];
        this.h0 = new io4(this, (byte) 1);
        this.a = surfaceTexture;
        this.n = i;
        this.r = i2;
        this.f0 = jzbVar;
        this.L = to0Var;
        boolean z = to0Var != null;
        this.K = z;
        if (z) {
            yo0 yo0Var = new yo0();
            this.M = yo0Var;
            to0 to0Var2 = yo0Var.t;
            if (to0Var2 != null && to0Var2.m != null) {
                to0Var2.m = null;
            }
            yo0Var.t = to0Var;
            if (to0Var != null && to0Var.m != yo0Var) {
                to0Var.m = yo0Var;
                to0Var.d();
            }
        }
        this.h = true;
        this.N = new po4(true, asbVar);
        start();
    }
}
