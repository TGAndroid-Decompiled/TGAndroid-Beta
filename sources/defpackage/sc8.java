package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.opengl.GLES20;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Vector;
import java.util.zip.Inflater;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
public final class sc8 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public h5c D;
    public boolean E;
    public final tn0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public it8 a;
    public tg8 b;
    public cua c;
    public cua d;
    public nq9 f;
    public final g4b g;
    public RectF h;
    public v21 i;
    public h5c k;
    public h5c l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public Map r;
    public int s;
    public final ByteBuffer u;
    public boolean v;
    public ty w;
    public final float[] x;
    public float[] y;
    public h5c z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final fq9 e = new Object();

    public sc8(g4b g4bVar, Bitmap bitmap, int i, tn0 tn0Var) {
        this.F = tn0Var;
        this.g = g4bVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) g4bVar.a) * ((int) g4bVar.b)) << 2);
        this.x = r9f.b(g4bVar.a, g4bVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(g4bVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(g4bVar.b);
        this.m.putFloat(g4bVar.a);
        this.m.putFloat(g4bVar.b);
        this.m.rewind();
        if (this.n == null) {
            ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(32);
            this.n = allocateDirect2;
            allocateDirect2.order(ByteOrder.nativeOrder());
            allocateDirect2.putFloat(0.0f);
            allocateDirect2.putFloat(0.0f);
            allocateDirect2.putFloat(1.0f);
            allocateDirect2.putFloat(0.0f);
            allocateDirect2.putFloat(0.0f);
            allocateDirect2.putFloat(1.0f);
            allocateDirect2.putFloat(1.0f);
            allocateDirect2.putFloat(1.0f);
            allocateDirect2.rewind();
        }
    }

    public final void a(boolean z) {
        int i = this.o;
        int[] iArr = this.t;
        if (i != 0) {
            iArr[0] = i;
            GLES20.glDeleteFramebuffers(1, iArr, 0);
            this.o = 0;
        }
        h5c h5cVar = this.k;
        if (h5cVar != null) {
            h5cVar.a(z);
        }
        h5c h5cVar2 = this.D;
        if (h5cVar2 != null) {
            h5cVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (h5c h5cVar3 : hashMap.values()) {
            if (h5cVar3 != null) {
                h5cVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        h5c h5cVar4 = this.z;
        if (h5cVar4 != null) {
            h5cVar4.a(true);
        }
        h5c h5cVar5 = this.l;
        if (h5cVar5 != null) {
            h5cVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (xta xtaVar : map.values()) {
                if (xtaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    xtaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        uof.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            g4b g4bVar = this.g;
            GLES20.glViewport(0, 0, (int) g4bVar.a, (int) g4bVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
        }
        GLES20.glBindFramebuffer(36160, 0);
        it8 it8Var = this.a;
        if (it8Var != null) {
            it8Var.B1();
        }
        fq9 fq9Var = this.e;
        fq9Var.h = 0;
        fq9Var.g = 0.0d;
        ByteBuffer byteBuffer = fq9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(tg8 tg8Var, int i, boolean z, f16 f16Var) {
        if (this.r != null && this.i != null) {
            this.f.f(new np3(this, tg8Var, i, z, f16Var));
        }
    }

    public final defpackage.ty d(defpackage.tg8 r27, int r28, android.graphics.RectF r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc8.d(tg8, int, android.graphics.RectF):ty");
    }

    public final ty e(cua cuaVar, int i, RectF rectF) {
        boolean z;
        v21 v21Var = cuaVar.a;
        if (v21Var == null) {
            v21Var = this.i;
        }
        if (this.F != null && (v21Var instanceof p21)) {
            z = true;
        } else {
            z = false;
        }
        ty m = m(rectF, z);
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        g4b g4bVar = this.g;
        GLES20.glViewport(0, 0, (int) g4bVar.a, (int) g4bVar.b);
        xta xtaVar = (xta) this.r.get(v21Var.h(1));
        if (xtaVar == null) {
            return null;
        }
        GLES20.glUseProgram(xtaVar.a);
        GLES20.glUniformMatrix4fv(xtaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(xtaVar.d("texture"), 0);
        GLES20.glUniform1i(xtaVar.d("mask"), 1);
        xta.a(xtaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((v21Var instanceof p21) && this.z != null) {
            GLES20.glUniform1i(xtaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (v21Var instanceof u21) {
            GLES20.glUniform1i(xtaVar.d("type"), cuaVar.a.n());
            GLES20.glUniform2f(xtaVar.d("resolution"), g4bVar.a, g4bVar.b);
            GLES20.glUniform2f(xtaVar.d("center"), cuaVar.b, cuaVar.c);
            GLES20.glUniform2f(xtaVar.d("radius"), cuaVar.d, cuaVar.e);
            GLES20.glUniform1f(xtaVar.d("thickness"), cuaVar.f);
            GLES20.glUniform1f(xtaVar.d("rounding"), cuaVar.g);
            GLES20.glUniform2f(xtaVar.d("middle"), cuaVar.i, cuaVar.j);
            GLES20.glUniform1f(xtaVar.d("rotation"), cuaVar.h);
            GLES20.glUniform1i(xtaVar.d("fill"), cuaVar.l ? 1 : 0);
            GLES20.glUniform1f(xtaVar.d("arrowTriangleLength"), cuaVar.k);
            GLES20.glUniform1i(xtaVar.d("composite"), 1);
            GLES20.glUniform1i(xtaVar.d("clear"), 0);
        }
        GLES20.glBlendFunc(1, 0);
        GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
        GLES20.glEnableVertexAttribArray(0);
        GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
        GLES20.glEnableVertexAttribArray(1);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glBindFramebuffer(36160, 0);
        it8 it8Var = this.a;
        if (it8Var != null && this.s <= 0) {
            it8Var.B1();
        }
        this.s--;
        fq9 fq9Var = this.e;
        fq9Var.h = 0;
        fq9Var.g = 0.0d;
        ByteBuffer byteBuffer = fq9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.J = 0.0f;
        this.H = false;
        this.I = 0.0f;
        this.d = null;
        this.b = null;
        this.c = null;
        return m;
    }

    public final RectF f() {
        g4b g4bVar = this.g;
        return new RectF(0.0f, 0.0f, g4bVar.a, g4bVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i == 0) {
            int b = h5c.b(this.g);
            this.p = b;
            return b;
        }
        return i;
    }

    public final bb4 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        String str;
        int j;
        h5c h5cVar;
        bb4 bb4Var;
        xta xtaVar;
        int i;
        int j2;
        h5c h5cVar2;
        int i2 = (int) rectF.left;
        int i3 = (int) rectF.top;
        int width = (int) rectF.width();
        int height = (int) rectF.height();
        GLES20.glGenFramebuffers(1, this.t, 0);
        int i4 = this.t[0];
        GLES20.glBindFramebuffer(36160, i4);
        GLES20.glGenTextures(1, this.t, 0);
        int i5 = this.t[0];
        GLES20.glBindTexture(3553, i5);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9728);
        GLES20.glTexImage2D(3553, 0, 6408, width, height, 0, 6408, 5121, null);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i5, 0);
        g4b g4bVar = this.g;
        GLES20.glViewport(0, 0, (int) g4bVar.a, (int) g4bVar.b);
        Map map = this.r;
        if (map != null) {
            if (z) {
                str = "nonPremultipliedBlit";
            } else if (this.G) {
                str = "maskingBlit";
            } else {
                str = "blit";
            }
            xta xtaVar2 = (xta) map.get(str);
            if (xtaVar2 != null) {
                GLES20.glUseProgram(xtaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i2, -i3);
                float[] c = r9f.c(this.x, r9f.a(matrix));
                GLES20.glUniformMatrix4fv(xtaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (!z && this.G) {
                    GLES20.glUniform1i(xtaVar2.d("texture"), 1);
                    GLES20.glUniform1i(xtaVar2.d("mask"), 0);
                    GLES20.glUniform1f(xtaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (h5cVar2 = this.D) != null) {
                        j2 = h5cVar2.c();
                    } else {
                        j2 = j();
                    }
                    GLES20.glBindTexture(3553, j2);
                    GLES20.glActiveTexture(33985);
                    GLES20.glBindTexture(3553, this.l.c());
                } else {
                    GLES20.glUniform1i(xtaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (h5cVar = this.D) != null) {
                        j = h5cVar.c();
                    } else {
                        j = j();
                    }
                    GLES20.glBindTexture(3553, j);
                }
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(16384);
                GLES20.glBlendFunc(1, 0);
                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
                GLES20.glEnableVertexAttribArray(0);
                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
                GLES20.glEnableVertexAttribArray(1);
                GLES20.glDrawArrays(5, 0, 4);
                if (z3 && !z2 && (xtaVar = (xta) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(xtaVar.a);
                    GLES20.glUniformMatrix4fv(xtaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(xtaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(xtaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(xtaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    yn0 yn0Var = this.F.m;
                    if (yn0Var != null) {
                        i = yn0Var.s[2];
                    } else {
                        i = -1;
                    }
                    GLES20.glBindTexture(3553, i);
                    GLES20.glUniform1f(xtaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(xtaVar.d("mask"), 2);
                    GLES20.glActiveTexture(33986);
                    GLES20.glBindTexture(3553, j());
                    GLES20.glBlendFunc(1, 771);
                    GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
                    GLES20.glEnableVertexAttribArray(0);
                    GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
                    GLES20.glEnableVertexAttribArray(1);
                    synchronized (this.F.h) {
                        GLES20.glDrawArrays(5, 0, 4);
                    }
                }
                this.u.limit((width * height) << 2);
                GLES20.glReadPixels(0, 0, width, height, 6408, 5121, this.u);
                if (z) {
                    bb4Var = new bb4(null, this.u, (byte) 18);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    bb4Var = new bb4(createBitmap, null, (byte) 18);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i4;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i5;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return bb4Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            uof.a();
        }
        return this.o;
    }

    public final int j() {
        h5c h5cVar = this.k;
        if (h5cVar != null) {
            return h5cVar.c();
        }
        return 0;
    }

    public final void k(cua cuaVar) {
        if (cuaVar == null) {
            return;
        }
        this.f.f(new oc8(this, cuaVar, (byte) 0));
    }

    public final void l(tg8 tg8Var, boolean z, boolean z2) {
        int i;
        int i2;
        float a;
        int size;
        double d;
        jw8[] jw8VarArr;
        double d2;
        double d3;
        float atan2;
        jw8 jw8Var;
        float f;
        double d4;
        boolean z3;
        jw8 jw8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        float f5;
        char c;
        char c2;
        float f6;
        this.b = tg8Var;
        if (tg8Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            uof.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                g4b g4bVar = this.g;
                GLES20.glViewport(0, 0, (int) g4bVar.a, (int) g4bVar.b);
                float f7 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                }
                Map map = this.r;
                if (map != null) {
                    v21 v21Var = tg8Var.e;
                    int i3 = 2;
                    xta xtaVar = (xta) map.get(v21Var.h(2));
                    if (xtaVar == null) {
                        return;
                    }
                    GLES20.glUseProgram(xtaVar.a);
                    h5c h5cVar = (h5c) this.j.get(Integer.valueOf(v21Var.k()));
                    if (h5cVar == null) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inScaled = false;
                        h5cVar = new h5c(BitmapFactory.decodeResource(a.b.getResources(), v21Var.k(), options));
                        this.j.put(Integer.valueOf(v21Var.k()), h5cVar);
                    }
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, h5cVar.c());
                    GLES20.glUniformMatrix4fv(xtaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                    GLES20.glUniform1i(xtaVar.d("texture"), 0);
                    fq9 fq9Var = this.e;
                    if (!z2) {
                        fq9Var.f = this.f.getScaleX();
                    } else {
                        fq9Var.f = 1.0f;
                    }
                    fq9 fq9Var2 = this.e;
                    fq9Var2.a = tg8Var.d;
                    fq9Var2.b = tg8Var.e.j();
                    if (z2) {
                        a = 1.0f;
                    } else {
                        a = tg8Var.e.a();
                    }
                    fq9Var2.c = a;
                    tg8Var.e.getClass();
                    fq9Var2.d = 0.0f;
                    fq9Var2.e = tg8Var.e.g();
                    Vector vector = tg8Var.b;
                    if (vector == null) {
                        size = 0;
                    } else {
                        size = vector.size();
                    }
                    if (size == 0) {
                        i = 0;
                    } else {
                        Vector vector2 = tg8Var.b;
                        if (size == 1) {
                            jw8[] jw8VarArr2 = new jw8[vector2.size()];
                            vector2.toArray(jw8VarArr2);
                            jw8 jw8Var3 = jw8VarArr2[0];
                            float f8 = ((fq9Var2.a * fq9Var2.e) * 1.0f) / fq9Var2.f;
                            jw8Var3.getClass();
                            PointF pointF = new PointF((float) jw8Var3.a, (float) jw8Var3.b);
                            if (Math.abs(fq9Var2.d) > 0.0f) {
                                f6 = fq9Var2.d;
                            } else {
                                f6 = 0.0f;
                            }
                            float f9 = fq9Var2.c;
                            fq9Var2.c();
                            fq9Var2.b(1);
                            fq9Var2.a(pointF, f8, f6, f9, 0);
                        } else {
                            int size2 = vector2.size();
                            jw8[] jw8VarArr3 = new jw8[size2];
                            vector2.toArray(jw8VarArr3);
                            fq9Var2.c();
                            int i4 = 0;
                            while (i4 < size2 - 1) {
                                jw8 jw8Var4 = jw8VarArr3[i4];
                                int i5 = i4 + 1;
                                jw8 jw8Var5 = jw8VarArr3[i5];
                                double a2 = jw8Var4.a(jw8Var5);
                                int i6 = size2;
                                double d6 = jw8Var5.a - jw8Var4.a;
                                int i7 = i3;
                                double d7 = jw8Var5.b - jw8Var4.b;
                                double d8 = jw8Var5.c;
                                float f10 = f7;
                                double d9 = d8 - jw8Var4.c;
                                jw8 jw8Var6 = new jw8(1.0d, 1.0d, 0.0d);
                                if (Math.abs(fq9Var2.d) > f10) {
                                    jw8[] jw8VarArr4 = jw8VarArr3;
                                    atan2 = fq9Var2.d;
                                    jw8VarArr = jw8VarArr4;
                                    d = d9;
                                    d2 = d6;
                                    d3 = d8;
                                } else {
                                    d = d9;
                                    jw8VarArr = jw8VarArr3;
                                    d2 = d6;
                                    d3 = d8;
                                    atan2 = (float) Math.atan2(d7, d2);
                                }
                                double d10 = d2;
                                float f11 = (float) ((((fq9Var2.a * d3) * fq9Var2.e) * 1.0d) / fq9Var2.f);
                                double max = Math.max(1.0f, fq9Var2.b * f11);
                                if (a2 > 0.0d) {
                                    double d11 = 1.0d / a2;
                                    jw8Var = new jw8(d10 * d11, d7 * d11, d * d11);
                                } else {
                                    jw8Var = jw8Var6;
                                }
                                float min = Math.min(1.0f, fq9Var2.c * 1.15f);
                                boolean z4 = jw8Var4.d;
                                boolean z5 = jw8Var5.d;
                                jw8[] jw8VarArr5 = jw8VarArr;
                                int i8 = fq9Var2.h;
                                fq9Var2.b((int) Math.ceil((a2 - fq9Var2.g) / max));
                                ByteBuffer byteBuffer = fq9Var2.j;
                                if (byteBuffer != null && i8 >= 0) {
                                    f = f11;
                                    if (i8 < fq9Var2.i) {
                                        byteBuffer.position(i8 * 20);
                                    }
                                } else {
                                    f = f11;
                                }
                                double d12 = fq9Var2.g;
                                jw8 jw8Var7 = new jw8(jw8Var4.a + (jw8Var.a * d12), jw8Var4.b + (jw8Var.b * d12), jw8Var4.c + (jw8Var.c * d12));
                                double d13 = d12;
                                jw8 jw8Var8 = jw8Var7;
                                boolean z6 = true;
                                while (true) {
                                    if (d13 <= a2) {
                                        if (z4) {
                                            f4 = min;
                                        } else {
                                            f4 = fq9Var2.c;
                                        }
                                        d4 = d13;
                                        z3 = z5;
                                        jw8Var2 = jw8Var5;
                                        f2 = f;
                                        double d14 = a2;
                                        float f12 = f4;
                                        f3 = atan2;
                                        jw8 jw8Var9 = jw8Var8;
                                        boolean a3 = fq9Var2.a(new PointF((float) jw8Var8.a, (float) jw8Var8.b), f2, f3, f12, -1);
                                        d5 = d14;
                                        if (!a3) {
                                            z6 = a3;
                                            break;
                                        }
                                        jw8 jw8Var10 = new jw8(jw8Var9.a + (jw8Var.a * max), jw8Var9.b + (jw8Var.b * max), jw8Var9.c + (jw8Var.c * max));
                                        z6 = a3;
                                        f = f2;
                                        atan2 = f3;
                                        z5 = z3;
                                        a2 = d5;
                                        jw8Var8 = jw8Var10;
                                        jw8Var5 = jw8Var2;
                                        d13 = d4 + max;
                                        z4 = false;
                                    } else {
                                        d4 = d13;
                                        z3 = z5;
                                        jw8Var2 = jw8Var5;
                                        d5 = a2;
                                        f2 = f;
                                        f3 = atan2;
                                        break;
                                    }
                                }
                                if (z6 && z3) {
                                    fq9Var2.b(1);
                                    fq9Var2.a(new PointF((float) jw8Var2.a, (float) jw8Var2.b), f2, f3, min, -1);
                                }
                                fq9Var2.g = d4 - d5;
                                size2 = i6;
                                i4 = i5;
                                i3 = i7;
                                f7 = f10;
                                jw8VarArr3 = jw8VarArr5;
                            }
                        }
                        float f13 = f7;
                        int i9 = i3;
                        tg8Var.a = fq9Var2.g;
                        rectF = new RectF(f13, f13, f13, f13);
                        int i10 = fq9Var2.h;
                        if (i10 <= 0) {
                            i = 0;
                        } else {
                            int i11 = i10 - 1;
                            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                            allocateDirect.order(ByteOrder.nativeOrder());
                            FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                            asFloatBuffer.position(0);
                            ByteBuffer byteBuffer2 = fq9Var2.j;
                            if (byteBuffer2 != null && fq9Var2.i > 0) {
                                byteBuffer2.position(0);
                            }
                            int i12 = 0;
                            for (int i13 = 0; i13 < i10; i13++) {
                                float f14 = fq9Var2.j.getFloat();
                                float f15 = fq9Var2.j.getFloat();
                                float f16 = fq9Var2.j.getFloat();
                                float f17 = fq9Var2.j.getFloat();
                                float f18 = fq9Var2.j.getFloat();
                                RectF rectF2 = new RectF(f14 - f16, f15 - f16, f14 + f16, f15 + f16);
                                float f19 = rectF2.left;
                                float f20 = rectF2.top;
                                float f21 = rectF2.right;
                                float f22 = rectF2.bottom;
                                float[] fArr = new float[8];
                                fArr[0] = f19;
                                fArr[1] = f20;
                                fArr[i9] = f21;
                                fArr[3] = f20;
                                fArr[4] = f19;
                                fArr[5] = f22;
                                fArr[6] = f21;
                                fArr[7] = f22;
                                float centerX = rectF2.centerX();
                                float centerY = rectF2.centerY();
                                Matrix matrix = new Matrix();
                                matrix.setRotate((float) Math.toDegrees(f17), centerX, centerY);
                                matrix.mapPoints(fArr);
                                matrix.mapRect(rectF2);
                                rectF2.left = (int) Math.floor(rectF2.left);
                                rectF2.top = (int) Math.floor(rectF2.top);
                                rectF2.right = (int) Math.ceil(rectF2.right);
                                rectF2.bottom = (int) Math.ceil(rectF2.bottom);
                                rectF.union(rectF2);
                                if (i12 != 0) {
                                    c = 0;
                                    asFloatBuffer.put(fArr[0]);
                                    c2 = 1;
                                    asFloatBuffer.put(fArr[1]);
                                    f5 = 0.0f;
                                    asFloatBuffer.put(0.0f);
                                    asFloatBuffer.put(0.0f);
                                    asFloatBuffer.put(f18);
                                    i12++;
                                } else {
                                    f5 = 0.0f;
                                    c = 0;
                                    c2 = 1;
                                }
                                asFloatBuffer.put(fArr[c]);
                                asFloatBuffer.put(fArr[c2]);
                                asFloatBuffer.put(f5);
                                asFloatBuffer.put(f5);
                                asFloatBuffer.put(f18);
                                asFloatBuffer.put(fArr[i9]);
                                asFloatBuffer.put(fArr[3]);
                                asFloatBuffer.put(1.0f);
                                asFloatBuffer.put(f5);
                                asFloatBuffer.put(f18);
                                asFloatBuffer.put(fArr[4]);
                                asFloatBuffer.put(fArr[5]);
                                asFloatBuffer.put(f5);
                                asFloatBuffer.put(1.0f);
                                asFloatBuffer.put(f18);
                                asFloatBuffer.put(fArr[6]);
                                asFloatBuffer.put(fArr[7]);
                                asFloatBuffer.put(1.0f);
                                asFloatBuffer.put(1.0f);
                                asFloatBuffer.put(f18);
                                int i14 = i12 + 4;
                                if (i13 != i11) {
                                    asFloatBuffer.put(fArr[6]);
                                    asFloatBuffer.put(fArr[7]);
                                    asFloatBuffer.put(1.0f);
                                    asFloatBuffer.put(1.0f);
                                    asFloatBuffer.put(f18);
                                    i12 += 5;
                                } else {
                                    i12 = i14;
                                }
                            }
                            asFloatBuffer.position(0);
                            GLES20.glVertexAttribPointer(0, 2, 5126, false, 20, (Buffer) asFloatBuffer.slice());
                            GLES20.glEnableVertexAttribArray(0);
                            asFloatBuffer.position(i9);
                            GLES20.glVertexAttribPointer(1, 2, 5126, true, 20, (Buffer) asFloatBuffer.slice());
                            GLES20.glEnableVertexAttribArray(1);
                            asFloatBuffer.position(4);
                            GLES20.glVertexAttribPointer(2, 1, 5126, true, 20, (Buffer) asFloatBuffer.slice());
                            GLES20.glEnableVertexAttribArray(2);
                            i = 0;
                            GLES20.glDrawArrays(5, 0, i12);
                        }
                    }
                    i2 = 36160;
                } else {
                    return;
                }
            } else {
                i = 0;
                i2 = 36160;
            }
            GLES20.glBindFramebuffer(i2, i);
            it8 it8Var = this.a;
            if (it8Var != null) {
                it8Var.B1();
            }
            RectF rectF3 = this.h;
            if (rectF3 != null) {
                rectF3.union(rectF);
            } else {
                this.h = rectF;
            }
        }
    }

    public final ty m(RectF rectF, boolean z) {
        if (rectF == null || !rectF.setIntersect(rectF, f())) {
            return null;
        }
        Object obj = this.a.b;
        ty tyVar = new ty((ByteBuffer) h(rectF, true, z, false).c, z ? 1 : 0, rectF);
        ((nq9) this.a.b).b.b(UUID.randomUUID(), new qc8(this, tyVar, (byte) 1));
        return tyVar;
    }

    public final void n(int r19, defpackage.tg8 r20, float r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sc8.n(int, tg8, float):void");
    }

    public final void o(int i, int i2, cua cuaVar, float f) {
        xta xtaVar;
        int currentColor;
        int i3;
        if (cuaVar != null) {
            v21 v21Var = this.i;
            u21 u21Var = cuaVar.a;
            if (u21Var != null && i == this.q) {
                v21Var = u21Var;
            }
            if (v21Var != null && this.f != null && (xtaVar = (xta) this.r.get(v21Var.h(0))) != null) {
                GLES20.glUseProgram(xtaVar.a);
                GLES20.glUniformMatrix4fv(xtaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
                GLES20.glUniform1i(xtaVar.d("texture"), 0);
                GLES20.glUniform1i(xtaVar.d("mask"), 1);
                xta.a(xtaVar.d("color"), lq2.o(this.f.getCurrentColor(), (int) (Color.alpha(currentColor) * f)));
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, i);
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, i2);
                if (v21Var instanceof u21) {
                    GLES20.glUniform1i(xtaVar.d("type"), ((u21) v21Var).n());
                    int d = xtaVar.d("resolution");
                    g4b g4bVar = this.g;
                    GLES20.glUniform2f(d, g4bVar.a, g4bVar.b);
                    GLES20.glUniform2f(xtaVar.d("center"), cuaVar.b, cuaVar.c);
                    GLES20.glUniform2f(xtaVar.d("radius"), cuaVar.d, cuaVar.e);
                    GLES20.glUniform1f(xtaVar.d("thickness"), cuaVar.f);
                    GLES20.glUniform1f(xtaVar.d("rounding"), cuaVar.g);
                    GLES20.glUniform2f(xtaVar.d("middle"), cuaVar.i, cuaVar.j);
                    GLES20.glUniform1f(xtaVar.d("rotation"), cuaVar.h);
                    GLES20.glUniform1i(xtaVar.d("fill"), cuaVar.l ? 1 : 0);
                    GLES20.glUniform1f(xtaVar.d("arrowTriangleLength"), cuaVar.k);
                    GLES20.glUniform1i(xtaVar.d("composite"), 0);
                    int d2 = xtaVar.d("clear");
                    if (cuaVar == this.d) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    GLES20.glUniform1i(d2, i3);
                }
                GLES20.glBlendFunc(1, 771);
                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.m);
                GLES20.glEnableVertexAttribArray(0);
                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.n);
                GLES20.glEnableVertexAttribArray(1);
                GLES20.glDrawArrays(5, 0, 4);
                uof.a();
            }
        }
    }

    public final void p(ty tyVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        it8 it8Var;
        h5c h5cVar;
        if (tyVar != null) {
            try {
                byte[] bArr = new byte[1024];
                byte[] bArr2 = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream((File) tyVar.d);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Inflater inflater = new Inflater(true);
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read != -1) {
                        inflater.setInput(bArr, 0, read);
                    }
                    while (true) {
                        int inflate = inflater.inflate(bArr2, 0, 1024);
                        if (inflate == 0) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr2, 0, inflate);
                    }
                    if (inflater.finished()) {
                        break;
                    }
                    inflater.needsInput();
                }
                inflater.end();
                ByteBuffer wrap = ByteBuffer.wrap(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
                byteArrayOutputStream.close();
                fileInputStream.close();
                byteBuffer = wrap;
            } catch (Exception e) {
                pj4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (tyVar.b && (h5cVar = this.D) != null) {
                j = h5cVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) tyVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) tyVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (it8Var = this.a) != null) {
                it8Var.B1();
            }
            if (z && (file = (File) tyVar.d) != null) {
                file.delete();
                tyVar.d = null;
            }
        }
    }

    public final void q(v21 v21Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = v21Var;
        if ((v21Var instanceof p21) && (bitmap = this.A) != null && this.F == null) {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            int i = this.B;
            if (i == 90 || i == 270 || i == -90) {
                height = width;
                width = height;
            }
            if (this.C == null) {
                this.C = Bitmap.createBitmap((int) (width / 8.0f), (int) (height / 8.0f), Bitmap.Config.ARGB_8888);
            }
            Canvas canvas = new Canvas(this.C);
            canvas.save();
            canvas.scale(0.125f, 0.125f);
            if (this.M != null) {
                this.M = new Paint(1);
            }
            canvas.save();
            canvas.rotate(i);
            if (i == 90) {
                canvas.translate(0.0f, -width);
            } else if (i == 180) {
                canvas.translate(-width, -height);
            } else if (i == 270) {
                canvas.translate(-height, 0.0f);
            }
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.M);
            canvas.restore();
            nq9 nq9Var = this.f;
            if (nq9Var != null && (c = nq9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            h5c h5cVar = this.z;
            if (h5cVar != null) {
                h5cVar.a(false);
            }
            this.z = new h5c(this.C);
        }
    }
}
