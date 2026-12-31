package defpackage;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.GLES30;
import android.opengl.GLUtils;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.Utilities;
public final class hue extends uq3 {
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public volatile boolean W;
    public final ArrayList X;
    public final ArrayList Y;
    public boolean Z;
    public boolean a;
    public final ArrayList a0;
    public final AtomicBoolean b;
    public final SurfaceTexture c;
    public eue d;
    public int e;
    public int f;
    public EGL10 h;
    public EGLDisplay n;
    public EGLConfig r;
    public EGLSurface s;
    public EGLContext w;
    public int x;
    public int y;

    public hue(SurfaceTexture surfaceTexture, eue eueVar, eue eueVar2, int i, int i2) {
        super("ThanosEffect.DrawingThread", false);
        this.b = new AtomicBoolean(true);
        this.X = new ArrayList();
        this.Y = new ArrayList();
        this.Z = false;
        this.a0 = new ArrayList();
        this.c = surfaceTexture;
        this.d = eueVar2;
        this.e = i;
        this.f = i2;
        start();
    }

    public final void a(gue gueVar) {
        int i = 0;
        GLES20.glGenTextures(1, gueVar.A, 0);
        GLES20.glBindTexture(3553, gueVar.A[0]);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLUtils.texImage2D(3553, 0, gueVar.C, 0);
        GLES20.glBindTexture(3553, 0);
        gueVar.C.recycle();
        gueVar.C = null;
        if (gueVar.D) {
            ArrayList arrayList = this.X;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((gue) obj).a();
            }
            this.X.clear();
        }
        this.X.add(gueVar);
        this.W = true;
    }

    public final void b(float f, View view, Runnable runnable) {
        if (!this.b.get()) {
            if (view != null) {
                view.setVisibility(8);
            }
            if (runnable != null) {
                pm.h3(runnable);
            }
            eue eueVar = this.d;
            if (eueVar != null) {
                pm.h3(eueVar);
                this.d = null;
                return;
            }
            return;
        }
        gue gueVar = new gue(this, view, f, runnable);
        getHandler();
        this.W = true;
        postRunnable(new fue(this, gueVar, (byte) 2));
    }

    public final void c(Matrix matrix, Bitmap bitmap, Runnable runnable, Runnable runnable2) {
        if (!this.b.get()) {
            pm.h3(new h1b(runnable, runnable2, (byte) 1));
            jue.b(this.d);
            this.d = null;
            return;
        }
        gue gueVar = new gue(this, matrix, bitmap, runnable, runnable2);
        getHandler();
        this.W = true;
        postRunnable(new fue(this, gueVar, (byte) 1));
    }

    public final void d(ArrayList arrayList, Runnable runnable) {
        if (!this.b.get()) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((View) arrayList.get(i)).setVisibility(8);
            }
            if (runnable != null) {
                pm.h3(runnable);
            }
            eue eueVar = this.d;
            if (eueVar != null) {
                pm.h3(eueVar);
                this.d = null;
                return;
            }
            return;
        }
        gue gueVar = new gue(this, arrayList, runnable);
        this.W = true;
        postRunnable(new fue(this, gueVar, (byte) 0));
    }

    public final void e() {
        ArrayList arrayList;
        ArrayList arrayList2;
        long j;
        double d;
        float f;
        float f2;
        float f3;
        float f4;
        int i;
        int i2;
        int i3;
        int j2;
        int i4;
        int i5;
        int i6;
        if (this.b.get()) {
            GLES20.glClear(16384);
            int i7 = 0;
            int i8 = 0;
            while (i8 < this.X.size()) {
                gue gueVar = (gue) this.X.get(i8);
                if (gueVar.d) {
                    ArrayList arrayList3 = this.X;
                    int i9 = 0;
                    for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                        i9 += ((gue) arrayList3.get(i10)).u;
                    }
                    float f5 = gueVar.u;
                    float f6 = f5 / i9;
                    int[] iArr = gueVar.B;
                    int i11 = gueVar.t;
                    int o = oia.o();
                    int i12 = 120000;
                    if (o != 1) {
                        if (o != 2) {
                            i3 = 30000;
                        } else {
                            i3 = 120000;
                        }
                    } else {
                        i3 = 60000;
                    }
                    if (!gueVar.E.a) {
                        i12 = i3;
                    }
                    if (gueVar.D) {
                        i12 /= 2;
                    }
                    float max = Math.max(pm.O(0.4f), 1.0f);
                    gueVar.s = Utilities.j((int) ((i2 * i11) / (max * max)), (int) (i12 * f6), 10);
                    float f7 = i11;
                    float f8 = f7 / f5;
                    int round = (int) Math.round(Math.sqrt(j2 / f8));
                    gueVar.w = round;
                    gueVar.v = Math.round(gueVar.s / round);
                    while (true) {
                        i4 = gueVar.v;
                        i5 = gueVar.w;
                        i6 = i4 * i5;
                        if (i6 >= gueVar.s) {
                            break;
                        } else if (i4 / i5 < f8) {
                            gueVar.v = i4 + 1;
                        } else {
                            gueVar.w = i5 + 1;
                        }
                    }
                    gueVar.s = i6;
                    gueVar.x = Math.max(f7 / i4, f5 / i5);
                    GLES20.glGenBuffers(2, iArr, 0);
                    for (int i13 = 0; i13 < 2; i13++) {
                        GLES20.glBindBuffer(34962, iArr[i13]);
                        GLES20.glBufferData(34962, gueVar.s * 28, null, 35048);
                    }
                    if (gueVar.e != null) {
                        this.Y.add(gueVar);
                    }
                }
                this.Z = true;
                int[] iArr2 = gueVar.B;
                boolean z = gueVar.D;
                float f9 = gueVar.m;
                int i14 = gueVar.u;
                int i15 = gueVar.t;
                Matrix matrix = gueVar.r;
                hue hueVar = gueVar.E;
                long nanoTime = System.nanoTime();
                if (gueVar.b < 0) {
                    d = 0.0d;
                } else {
                    d = (nanoTime - j) / 1.0E9d;
                }
                gueVar.b = nanoTime;
                if (gueVar.n && !gueVar.o) {
                    matrix.reset();
                    matrix.postScale(i15, i14);
                    matrix.postTranslate(gueVar.i, gueVar.j);
                    gueVar.c();
                }
                gueVar.c = (float) ((f9 * d) + gueVar.c);
                GLES20.glUniformMatrix3fv(hueVar.y, 1, false, gueVar.p, 0);
                int i16 = hueVar.H;
                if (gueVar.d) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                GLES20.glUniform1f(i16, f);
                GLES20.glUniform1f(hueVar.I, gueVar.c);
                GLES20.glUniform1f(hueVar.J, ((float) d) * f9);
                GLES20.glUniform1f(hueVar.K, gueVar.s);
                GLES20.glUniform3f(hueVar.M, gueVar.v, gueVar.w, gueVar.x);
                GLES20.glUniform2f(hueVar.T, gueVar.g, gueVar.h);
                int i17 = hueVar.U;
                if (z) {
                    f2 = 0.8f;
                } else {
                    f2 = 1.0f;
                }
                GLES20.glUniform1f(i17, f2);
                int i18 = hueVar.V;
                if (z) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.6f;
                }
                GLES20.glUniform1f(i18, f3);
                GLES20.glUniform2f(hueVar.N, i15, i14);
                GLES20.glUniform1f(hueVar.O, gueVar.y);
                GLES20.glUniform2f(hueVar.P, 0.0f, 0.0f);
                GLES20.glUniform1f(hueVar.R, gueVar.k);
                GLES20.glUniform1f(hueVar.S, gueVar.l);
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, gueVar.A[0]);
                GLES20.glUniform1i(hueVar.Q, 0);
                GLES20.glBindBuffer(34962, iArr2[gueVar.z]);
                GLES20.glVertexAttribPointer(0, 2, 5126, false, 28, 0);
                GLES20.glEnableVertexAttribArray(0);
                GLES20.glVertexAttribPointer(1, 2, 5126, false, 28, 8);
                GLES20.glEnableVertexAttribArray(1);
                GLES20.glVertexAttribPointer(2, 2, 5126, false, 28, 16);
                GLES20.glEnableVertexAttribArray(2);
                GLES20.glVertexAttribPointer(3, 1, 5126, false, 28, 24);
                GLES20.glEnableVertexAttribArray(3);
                GLES30.glBindBufferBase(35982, 0, iArr2[1 - gueVar.z]);
                GLES20.glVertexAttribPointer(0, 2, 5126, false, 28, 0);
                GLES20.glEnableVertexAttribArray(0);
                GLES20.glVertexAttribPointer(1, 2, 5126, false, 28, 8);
                GLES20.glEnableVertexAttribArray(1);
                GLES20.glVertexAttribPointer(2, 2, 5126, false, 28, 16);
                GLES20.glEnableVertexAttribArray(2);
                GLES20.glVertexAttribPointer(3, 1, 5126, false, 28, 24);
                GLES20.glEnableVertexAttribArray(3);
                GLES30.glBeginTransformFeedback(0);
                GLES20.glDrawArrays(0, 0, gueVar.s);
                GLES30.glEndTransformFeedback();
                GLES20.glBindBuffer(34962, 0);
                GLES20.glBindBuffer(35982, 0);
                gueVar.d = false;
                gueVar.z = 1 - gueVar.z;
                float f10 = gueVar.c;
                float f11 = gueVar.l;
                if (gueVar.D) {
                    f4 = 2.0f;
                } else {
                    f4 = 0.9f;
                }
                if (f10 > f11 + f4) {
                    gueVar.a();
                    this.X.remove(i8);
                    i = 1;
                    this.W = !this.X.isEmpty();
                    i8--;
                } else {
                    i = 1;
                }
                i8 += i;
            }
            while (true) {
                int glGetError = GLES20.glGetError();
                if (glGetError != 0) {
                    qe4.d("thanos gles error " + glGetError);
                } else {
                    try {
                        break;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        int i19 = 0;
                        while (true) {
                            int size = this.Y.size();
                            arrayList = this.Y;
                            if (i19 >= size) {
                                break;
                            }
                            pm.h3(((gue) arrayList.get(i19)).e);
                            i19++;
                        }
                        arrayList.clear();
                        while (true) {
                            int size2 = this.X.size();
                            ArrayList arrayList4 = this.X;
                            if (i7 < size2) {
                                ((gue) arrayList4.get(i7)).a();
                                i7++;
                            } else {
                                arrayList4.clear();
                                pm.h3(new doa((byte) 11));
                                h();
                                return;
                            }
                        }
                    }
                }
            }
            this.h.eglSwapBuffers(this.n, this.s);
            while (true) {
                int size3 = this.Y.size();
                arrayList2 = this.Y;
                if (i7 >= size3) {
                    break;
                }
                pm.h3(((gue) arrayList2.get(i7)).e);
                i7++;
            }
            arrayList2.clear();
            if (this.X.isEmpty() && this.Z) {
                h();
            }
        }
    }

    public final void f() {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.h = egl10;
        EGLDisplay eglGetDisplay = egl10.eglGetDisplay(0);
        this.n = eglGetDisplay;
        EGL10 egl102 = this.h;
        if (eglGetDisplay == EGL10.EGL_NO_DISPLAY) {
            qe4.d("ThanosEffect: eglDisplay == egl.EGL_NO_DISPLAY");
            h();
        } else if (!egl102.eglInitialize(eglGetDisplay, new int[2])) {
            qe4.d("ThanosEffect: failed eglInitialize");
            h();
        } else {
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            if (!this.h.eglChooseConfig(this.n, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 64, 12344}, eGLConfigArr, 1, new int[1])) {
                qe4.d("ThanosEffect: failed eglChooseConfig");
                g();
                return;
            }
            EGLConfig eGLConfig = eGLConfigArr[0];
            this.r = eGLConfig;
            EGLContext eglCreateContext = this.h.eglCreateContext(this.n, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, 3, 12344});
            this.w = eglCreateContext;
            if (eglCreateContext == null) {
                qe4.d("ThanosEffect: eglContext == null");
                h();
                return;
            }
            EGLSurface eglCreateWindowSurface = this.h.eglCreateWindowSurface(this.n, this.r, this.c, null);
            this.s = eglCreateWindowSurface;
            if (eglCreateWindowSurface == null) {
                qe4.d("ThanosEffect: eglSurface == null");
                h();
            } else if (!this.h.eglMakeCurrent(this.n, eglCreateWindowSurface, eglCreateWindowSurface, this.w)) {
                qe4.d("ThanosEffect: failed eglMakeCurrent");
                h();
            } else {
                int glCreateShader = GLES20.glCreateShader(35633);
                int glCreateShader2 = GLES20.glCreateShader(35632);
                if (glCreateShader != 0 && glCreateShader2 != 0) {
                    GLES20.glShaderSource(glCreateShader, pm.z2(null, 2131624301));
                    GLES20.glCompileShader(glCreateShader);
                    int[] iArr = new int[1];
                    GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
                    if (iArr[0] != 1) {
                        qe4.d("ThanosEffect, compile vertex shader error: " + GLES20.glGetShaderInfoLog(glCreateShader));
                        GLES20.glDeleteShader(glCreateShader);
                        h();
                        return;
                    }
                    GLES20.glShaderSource(glCreateShader2, pm.z2(null, 2131624300));
                    GLES20.glCompileShader(glCreateShader2);
                    GLES20.glGetShaderiv(glCreateShader2, 35713, iArr, 0);
                    if (iArr[0] != 1) {
                        qe4.d("ThanosEffect, compile fragment shader error: " + GLES20.glGetShaderInfoLog(glCreateShader2));
                        GLES20.glDeleteShader(glCreateShader2);
                        h();
                        return;
                    }
                    int glCreateProgram = GLES20.glCreateProgram();
                    this.x = glCreateProgram;
                    if (glCreateProgram == 0) {
                        qe4.d("ThanosEffect: drawProgram == 0");
                        h();
                        return;
                    }
                    GLES20.glAttachShader(glCreateProgram, glCreateShader);
                    GLES20.glAttachShader(this.x, glCreateShader2);
                    GLES30.glTransformFeedbackVaryings(this.x, new String[]{"outUV", "outPosition", "outVelocity", "outTime"}, 35980);
                    GLES20.glLinkProgram(this.x);
                    GLES20.glGetProgramiv(this.x, 35714, iArr, 0);
                    int i = iArr[0];
                    int i2 = this.x;
                    if (i != 1) {
                        qe4.d("ThanosEffect, link program error: " + GLES20.glGetProgramInfoLog(i2));
                        h();
                        return;
                    }
                    this.y = GLES20.glGetUniformLocation(i2, "matrix");
                    this.N = GLES20.glGetUniformLocation(this.x, "rectSize");
                    this.P = GLES20.glGetUniformLocation(this.x, "rectPos");
                    this.H = GLES20.glGetUniformLocation(this.x, "reset");
                    this.I = GLES20.glGetUniformLocation(this.x, "time");
                    this.J = GLES20.glGetUniformLocation(this.x, "deltaTime");
                    this.K = GLES20.glGetUniformLocation(this.x, "particlesCount");
                    this.L = GLES20.glGetUniformLocation(this.x, "size");
                    this.M = GLES20.glGetUniformLocation(this.x, "gridSize");
                    this.Q = GLES20.glGetUniformLocation(this.x, "tex");
                    this.O = GLES20.glGetUniformLocation(this.x, "seed");
                    this.R = GLES20.glGetUniformLocation(this.x, "dp");
                    this.S = GLES20.glGetUniformLocation(this.x, "longevity");
                    this.T = GLES20.glGetUniformLocation(this.x, "offset");
                    this.U = GLES20.glGetUniformLocation(this.x, "scale");
                    this.V = GLES20.glGetUniformLocation(this.x, "uvOffset");
                    GLES20.glViewport(0, 0, this.e, this.f);
                    GLES20.glDisable(3042);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glUseProgram(this.x);
                    GLES20.glUniform2f(this.L, this.e, this.f);
                    return;
                }
                qe4.d("ThanosEffect: vertexShader == 0 || fragmentShader == 0");
                h();
            }
        }
    }

    public final void g() {
        if (!this.b.get()) {
            qe4.b("ThanosEffect: kill failed, already dead");
            return;
        }
        qe4.b("ThanosEffect: kill");
        try {
            Handler handler = getHandler();
            if (handler != null) {
                handler.sendMessage(handler.obtainMessage(2));
            }
        } catch (Exception unused) {
        }
    }

    public final void h() {
        ArrayList arrayList;
        AtomicBoolean atomicBoolean = this.b;
        if (!atomicBoolean.get()) {
            qe4.b("ThanosEffect: killInternal failed, already dead");
            return;
        }
        qe4.b("ThanosEffect: killInternal");
        int i = 0;
        atomicBoolean.set(false);
        while (true) {
            arrayList = this.X;
            if (i >= arrayList.size()) {
                break;
            }
            ((gue) arrayList.get(i)).a();
            i++;
        }
        arrayList.clear();
        SurfaceTexture surfaceTexture = this.c;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        jue.b(this.d);
        this.d = null;
        Looper myLooper = Looper.myLooper();
        if (myLooper != null) {
            myLooper.quit();
        }
    }

    @Override
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i != 0) {
            int i2 = 0;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        ArrayList arrayList = this.X;
                        if (i != 4) {
                            if (i == 5) {
                                View view = (View) message.obj;
                                while (i2 < arrayList.size()) {
                                    gue gueVar = (gue) arrayList.get(i2);
                                    if (gueVar.a.contains(view)) {
                                        gueVar.a();
                                        arrayList.remove(i2);
                                        i2--;
                                    }
                                    i2++;
                                }
                                return;
                            }
                            return;
                        }
                        while (i2 < arrayList.size()) {
                            gue gueVar2 = (gue) arrayList.get(i2);
                            gueVar2.g += message.arg1;
                            gueVar2.h += message.arg2;
                            i2++;
                        }
                        return;
                    }
                    a((gue) message.obj);
                    return;
                }
                h();
                return;
            }
            int i3 = message.arg1;
            int i4 = message.arg2;
            if (this.b.get()) {
                this.e = i3;
                this.f = i4;
                GLES20.glViewport(0, 0, i3, i4);
                GLES20.glUniform2f(this.L, i3, i4);
            }
            e();
            return;
        }
        e();
    }

    @Override
    public final void run() {
        ArrayList arrayList = this.a0;
        int i = 0;
        try {
            f();
            if (!arrayList.isEmpty()) {
                while (i < arrayList.size()) {
                    a((gue) arrayList.get(i));
                    i++;
                }
                arrayList.clear();
            }
            super.run();
        } catch (Exception e) {
            qe4.g(e, true);
            while (i < arrayList.size()) {
                gue gueVar = (gue) arrayList.get(i);
                Runnable runnable = gueVar.e;
                if (runnable != null) {
                    pm.h3(runnable);
                }
                gueVar.a();
                i++;
            }
            arrayList.clear();
            pm.h3(new doa((byte) 10));
            h();
        }
    }
}
