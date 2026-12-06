package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
public final class nh9 extends br3 {
    public final ph9 E;
    public final SurfaceTexture a;
    public EGL10 b;
    public EGLDisplay c;
    public EGLContext d;
    public EGLSurface e;
    public boolean f;
    public volatile boolean h;
    public int n;
    public int r;
    public mh9 s;
    public final wm0 w;
    public final q97 x;
    public final mh9 y;

    public nh9(ph9 ph9Var, SurfaceTexture surfaceTexture, wm0 wm0Var) {
        super("CanvasInternal", true);
        this.E = ph9Var;
        this.x = new q97(this, (byte) 18);
        this.y = new mh9(this, (byte) 0);
        this.w = wm0Var;
        this.a = surfaceTexture;
    }

    public final void a() {
        if (!this.f) {
            return;
        }
        if (this.d.equals(this.b.eglGetCurrentContext()) && this.e.equals(this.b.eglGetCurrentSurface(12377))) {
            return;
        }
        EGL10 egl10 = this.b;
        EGLDisplay eGLDisplay = this.c;
        EGLSurface eGLSurface = this.e;
        egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, this.d);
    }

    public final void finish() {
        wm0 wm0Var = this.w;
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
            if (wm0Var != null) {
                synchronized (wm0Var.f) {
                    if (wm0Var.g == eGLContext) {
                        wm0Var.g = null;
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
        if (wm0Var != null) {
            mh9 mh9Var = this.y;
            ArrayList arrayList = wm0Var.e;
            arrayList.remove(mh9Var);
            if (arrayList.isEmpty() && wm0Var.d.isEmpty()) {
                wm0Var.n.a();
            }
        }
    }

    @Override
    public final void run() {
        EGLContext eGLContext;
        Bitmap bitmap;
        int i;
        ph9 ph9Var = this.E;
        Bitmap bitmap2 = ph9Var.h;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            SurfaceTexture surfaceTexture = this.a;
            wm0 wm0Var = this.w;
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.b = egl10;
            EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.c = eglGetDisplay;
            int i2 = 0;
            r6 = false;
            r6 = false;
            r6 = false;
            r6 = false;
            boolean z = false;
            if (eglGetDisplay == EGL10.EGL_NO_DISPLAY) {
                if (j21.a) {
                    f10.w(this.b, new StringBuilder("eglGetDisplay failed "));
                }
                finish();
            } else {
                if (!this.b.eglInitialize(eglGetDisplay, new int[2])) {
                    if (j21.a) {
                        f10.w(this.b, new StringBuilder("eglInitialize failed "));
                    }
                    finish();
                } else {
                    int[] iArr = new int[1];
                    EGLConfig[] eGLConfigArr = new EGLConfig[1];
                    if (!this.b.eglChooseConfig(this.c, new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344}, eGLConfigArr, 1, iArr)) {
                        if (j21.a) {
                            f10.w(this.b, new StringBuilder("eglChooseConfig failed "));
                        }
                        finish();
                    } else {
                        if (iArr[0] > 0) {
                            EGLConfig eGLConfig = eGLConfigArr[0];
                            int[] iArr2 = {12440, 2, 12344};
                            if (wm0Var != null) {
                                synchronized (wm0Var.f) {
                                    eGLContext = wm0Var.g;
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
                                if (j21.a) {
                                    f10.w(this.b, new StringBuilder("eglCreateContext failed "));
                                }
                                finish();
                            } else {
                                if (wm0Var != null) {
                                    wm0Var.a(eglCreateContext);
                                    wm0Var.e.add(this.y);
                                }
                                if (surfaceTexture != null) {
                                    EGLSurface eglCreateWindowSurface = this.b.eglCreateWindowSurface(this.c, eGLConfig, surfaceTexture, null);
                                    this.e = eglCreateWindowSurface;
                                    if (eglCreateWindowSurface != null && eglCreateWindowSurface != EGL10.EGL_NO_SURFACE) {
                                        if (!this.b.eglMakeCurrent(this.c, eglCreateWindowSurface, eglCreateWindowSurface, this.d)) {
                                            if (j21.a) {
                                                f10.w(this.b, new StringBuilder("eglMakeCurrent failed "));
                                            }
                                            finish();
                                        } else {
                                            GLES20.glEnable(3042);
                                            GLES20.glDisable(3024);
                                            GLES20.glDisable(2960);
                                            GLES20.glDisable(2929);
                                            a48 a48Var = ph9Var.c;
                                            a48Var.getClass();
                                            Map map = wja.a;
                                            HashMap hashMap = new HashMap();
                                            for (Map.Entry entry : wja.a.entrySet()) {
                                                Map map2 = (Map) entry.getValue();
                                                String str = (String) map2.get("fragment");
                                                String[] strArr = (String[]) map2.get("attributes");
                                                String[] strArr2 = (String[]) map2.get("uniforms");
                                                ?? obj = new Object();
                                                obj.b = new HashMap();
                                                obj.a = GLES20.glCreateProgram();
                                                n79 b = uja.b(35633, (String) map2.get("vertex"));
                                                int i3 = b.b;
                                                if (b.c == 0) {
                                                    if (j21.a) {
                                                        if4.d("Vertex shader compilation failed");
                                                    }
                                                    uja.c(i3, i2, obj.a);
                                                } else {
                                                    n79 b2 = uja.b(35632, str);
                                                    int i4 = b2.b;
                                                    if (b2.c == 0) {
                                                        if (j21.a) {
                                                            if4.d("Fragment shader compilation failed");
                                                        }
                                                        uja.c(i3, i4, obj.a);
                                                    } else {
                                                        GLES20.glAttachShader(obj.a, i3);
                                                        GLES20.glAttachShader(obj.a, i4);
                                                        int i5 = i2;
                                                        while (true) {
                                                            int length = strArr.length;
                                                            i = obj.a;
                                                            if (i5 >= length) {
                                                                break;
                                                            }
                                                            GLES20.glBindAttribLocation(i, i5, strArr[i5]);
                                                            i5++;
                                                        }
                                                        GLES20.glLinkProgram(i);
                                                        int[] iArr3 = new int[1];
                                                        GLES20.glGetProgramiv(i, 35714, iArr3, i2);
                                                        if (iArr3[i2] == 0 && j21.a) {
                                                            if4.d(GLES20.glGetProgramInfoLog(i));
                                                        }
                                                        if (iArr3[i2] == 0) {
                                                            uja.c(i3, i4, obj.a);
                                                        } else {
                                                            int length2 = strArr2.length;
                                                            for (int i6 = i2; i6 < length2; i6++) {
                                                                String str2 = strArr2[i6];
                                                                obj.b.put(str2, Integer.valueOf(GLES20.glGetUniformLocation(obj.a, str2)));
                                                            }
                                                            if (i3 != 0) {
                                                                GLES20.glDeleteShader(i3);
                                                            }
                                                            if (i4 != 0) {
                                                                GLES20.glDeleteShader(i4);
                                                            }
                                                        }
                                                    }
                                                }
                                                hashMap.put((String) entry.getKey(), obj);
                                                i2 = 0;
                                            }
                                            a48Var.r = DesugarCollections.unmodifiableMap(hashMap);
                                            fua fuaVar = a48Var.g;
                                            if (ph9Var.h.getWidth() != fuaVar.a || ph9Var.h.getHeight() != fuaVar.b) {
                                                Bitmap createBitmap = Bitmap.createBitmap((int) fuaVar.a, (int) fuaVar.b, Bitmap.Config.ARGB_8888);
                                                new Canvas(createBitmap).drawBitmap(ph9Var.h, (Rect) null, new RectF(0.0f, 0.0f, fuaVar.a, fuaVar.b), (Paint) null);
                                                ph9Var.h = createBitmap;
                                                ph9Var.r = true;
                                            }
                                            if (ph9Var.n != null && (bitmap.getWidth() != fuaVar.a || ph9Var.n.getHeight() != fuaVar.b)) {
                                                Bitmap createBitmap2 = Bitmap.createBitmap((int) fuaVar.a, (int) fuaVar.b, Bitmap.Config.ARGB_8888);
                                                new Canvas(createBitmap2).drawBitmap(ph9Var.n, (Rect) null, new RectF(0.0f, 0.0f, fuaVar.a, fuaVar.b), (Paint) null);
                                                ph9Var.n = createBitmap2;
                                                ph9Var.r = true;
                                            }
                                            Bitmap bitmap3 = ph9Var.h;
                                            Bitmap bitmap4 = ph9Var.n;
                                            if (a48Var.k == null) {
                                                a48Var.k = new qub(bitmap3);
                                            }
                                            if (a48Var.D == null) {
                                                a48Var.D = new qub(bitmap4);
                                            }
                                            if (a48Var.G && a48Var.l == null) {
                                                a48Var.l = new qub(a48Var.A);
                                            }
                                            ebf.a();
                                            z = true;
                                        }
                                    } else {
                                        if (j21.a) {
                                            f10.w(this.b, new StringBuilder("createWindowSurface failed "));
                                        }
                                        finish();
                                    }
                                } else {
                                    finish();
                                }
                            }
                        } else {
                            if (j21.a) {
                                if4.d("eglConfig not initialized");
                            }
                            finish();
                        }
                        z = false;
                    }
                }
            }
            this.f = z;
            super.run();
        }
    }
}
