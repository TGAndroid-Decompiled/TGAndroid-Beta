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
public final class r08 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public wqb D;
    public boolean E;
    public final tl0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public es8 a;
    public o48 b;
    public mga c;
    public mga d;
    public ee9 f;
    public final jqa g;
    public RectF h;
    public w01 i;
    public wqb k;
    public wqb l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public Map r;
    public int s;
    public final ByteBuffer u;
    public boolean v;
    public qx w;
    public final float[] x;
    public float[] y;
    public wqb z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final wd9 e = new Object();

    public r08(jqa jqaVar, Bitmap bitmap, int i, tl0 tl0Var) {
        this.F = tl0Var;
        this.g = jqaVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) jqaVar.a) * ((int) jqaVar.b)) << 2);
        this.x = cse.b(jqaVar.a, jqaVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(jqaVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(jqaVar.b);
        this.m.putFloat(jqaVar.a);
        this.m.putFloat(jqaVar.b);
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
        wqb wqbVar = this.k;
        if (wqbVar != null) {
            wqbVar.a(z);
        }
        wqb wqbVar2 = this.D;
        if (wqbVar2 != null) {
            wqbVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (wqb wqbVar3 : hashMap.values()) {
            if (wqbVar3 != null) {
                wqbVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        wqb wqbVar4 = this.z;
        if (wqbVar4 != null) {
            wqbVar4.a(true);
        }
        wqb wqbVar5 = this.l;
        if (wqbVar5 != null) {
            wqbVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (iga igaVar : map.values()) {
                if (igaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    igaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        c7f.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            jqa jqaVar = this.g;
            GLES20.glViewport(0, 0, (int) jqaVar.a, (int) jqaVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
        }
        GLES20.glBindFramebuffer(36160, 0);
        es8 es8Var = this.a;
        if (es8Var != null) {
            es8Var.a0();
        }
        wd9 wd9Var = this.e;
        wd9Var.h = 0;
        wd9Var.g = 0.0d;
        ByteBuffer byteBuffer = wd9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(o48 o48Var, int i, boolean z, bs5 bs5Var) {
        if (this.r != null && this.i != null) {
            this.f.f(new sk3(this, o48Var, i, z, bs5Var));
        }
    }

    public final defpackage.qx d(defpackage.o48 r27, int r28, android.graphics.RectF r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r08.d(o48, int, android.graphics.RectF):qx");
    }

    public final qx e(mga mgaVar, int i, RectF rectF) {
        boolean z;
        w01 w01Var = mgaVar.a;
        if (w01Var == null) {
            w01Var = this.i;
        }
        if (this.F != null && (w01Var instanceof q01)) {
            z = true;
        } else {
            z = false;
        }
        qx m = m(rectF, z);
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        jqa jqaVar = this.g;
        GLES20.glViewport(0, 0, (int) jqaVar.a, (int) jqaVar.b);
        iga igaVar = (iga) this.r.get(w01Var.h(1));
        if (igaVar == null) {
            return null;
        }
        GLES20.glUseProgram(igaVar.a);
        GLES20.glUniformMatrix4fv(igaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(igaVar.d("texture"), 0);
        GLES20.glUniform1i(igaVar.d("mask"), 1);
        iga.a(igaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((w01Var instanceof q01) && this.z != null) {
            GLES20.glUniform1i(igaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (w01Var instanceof v01) {
            GLES20.glUniform1i(igaVar.d("type"), mgaVar.a.n());
            GLES20.glUniform2f(igaVar.d("resolution"), jqaVar.a, jqaVar.b);
            GLES20.glUniform2f(igaVar.d("center"), mgaVar.b, mgaVar.c);
            GLES20.glUniform2f(igaVar.d("radius"), mgaVar.d, mgaVar.e);
            GLES20.glUniform1f(igaVar.d("thickness"), mgaVar.f);
            GLES20.glUniform1f(igaVar.d("rounding"), mgaVar.g);
            GLES20.glUniform2f(igaVar.d("middle"), mgaVar.i, mgaVar.j);
            GLES20.glUniform1f(igaVar.d("rotation"), mgaVar.h);
            GLES20.glUniform1i(igaVar.d("fill"), mgaVar.l ? 1 : 0);
            GLES20.glUniform1f(igaVar.d("arrowTriangleLength"), mgaVar.k);
            GLES20.glUniform1i(igaVar.d("composite"), 1);
            GLES20.glUniform1i(igaVar.d("clear"), 0);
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
        es8 es8Var = this.a;
        if (es8Var != null && this.s <= 0) {
            es8Var.a0();
        }
        this.s--;
        wd9 wd9Var = this.e;
        wd9Var.h = 0;
        wd9Var.g = 0.0d;
        ByteBuffer byteBuffer = wd9Var.j;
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
        jqa jqaVar = this.g;
        return new RectF(0.0f, 0.0f, jqaVar.a, jqaVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i == 0) {
            int b = wqb.b(this.g);
            this.p = b;
            return b;
        }
        return i;
    }

    public final ao4 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        String str;
        int j;
        wqb wqbVar;
        ao4 ao4Var;
        iga igaVar;
        int i;
        int j2;
        wqb wqbVar2;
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
        jqa jqaVar = this.g;
        GLES20.glViewport(0, 0, (int) jqaVar.a, (int) jqaVar.b);
        Map map = this.r;
        if (map != null) {
            if (z) {
                str = "nonPremultipliedBlit";
            } else if (this.G) {
                str = "maskingBlit";
            } else {
                str = "blit";
            }
            iga igaVar2 = (iga) map.get(str);
            if (igaVar2 != null) {
                GLES20.glUseProgram(igaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i2, -i3);
                float[] c = cse.c(this.x, cse.a(matrix));
                GLES20.glUniformMatrix4fv(igaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (!z && this.G) {
                    GLES20.glUniform1i(igaVar2.d("texture"), 1);
                    GLES20.glUniform1i(igaVar2.d("mask"), 0);
                    GLES20.glUniform1f(igaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (wqbVar2 = this.D) != null) {
                        j2 = wqbVar2.c();
                    } else {
                        j2 = j();
                    }
                    GLES20.glBindTexture(3553, j2);
                    GLES20.glActiveTexture(33985);
                    GLES20.glBindTexture(3553, this.l.c());
                } else {
                    GLES20.glUniform1i(igaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (wqbVar = this.D) != null) {
                        j = wqbVar.c();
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
                if (z3 && !z2 && (igaVar = (iga) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(igaVar.a);
                    GLES20.glUniformMatrix4fv(igaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(igaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(igaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(igaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    yl0 yl0Var = this.F.m;
                    if (yl0Var != null) {
                        i = yl0Var.s[2];
                    } else {
                        i = -1;
                    }
                    GLES20.glBindTexture(3553, i);
                    GLES20.glUniform1f(igaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(igaVar.d("mask"), 2);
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
                    ao4Var = new ao4(null, this.u, (byte) 12);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    ao4Var = new ao4(createBitmap, null, (byte) 12);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i4;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i5;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return ao4Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            c7f.a();
        }
        return this.o;
    }

    public final int j() {
        wqb wqbVar = this.k;
        if (wqbVar != null) {
            return wqbVar.c();
        }
        return 0;
    }

    public final void k(mga mgaVar) {
        if (mgaVar == null) {
            return;
        }
        this.f.f(new n08(this, mgaVar, (byte) 0));
    }

    public final void l(o48 o48Var, boolean z, boolean z2) {
        int i;
        int i2;
        float a;
        int size;
        double d;
        fk8[] fk8VarArr;
        double d2;
        double d3;
        float atan2;
        fk8 fk8Var;
        float f;
        double d4;
        boolean z3;
        fk8 fk8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        float f5;
        char c;
        char c2;
        float f6;
        this.b = o48Var;
        if (o48Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            c7f.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                jqa jqaVar = this.g;
                GLES20.glViewport(0, 0, (int) jqaVar.a, (int) jqaVar.b);
                float f7 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                }
                Map map = this.r;
                if (map != null) {
                    w01 w01Var = o48Var.e;
                    int i3 = 2;
                    iga igaVar = (iga) map.get(w01Var.h(2));
                    if (igaVar == null) {
                        return;
                    }
                    GLES20.glUseProgram(igaVar.a);
                    wqb wqbVar = (wqb) this.j.get(Integer.valueOf(w01Var.k()));
                    if (wqbVar == null) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inScaled = false;
                        wqbVar = new wqb(BitmapFactory.decodeResource(a.b.getResources(), w01Var.k(), options));
                        this.j.put(Integer.valueOf(w01Var.k()), wqbVar);
                    }
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, wqbVar.c());
                    GLES20.glUniformMatrix4fv(igaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                    GLES20.glUniform1i(igaVar.d("texture"), 0);
                    wd9 wd9Var = this.e;
                    if (!z2) {
                        wd9Var.f = this.f.getScaleX();
                    } else {
                        wd9Var.f = 1.0f;
                    }
                    wd9 wd9Var2 = this.e;
                    wd9Var2.a = o48Var.d;
                    wd9Var2.b = o48Var.e.j();
                    if (z2) {
                        a = 1.0f;
                    } else {
                        a = o48Var.e.a();
                    }
                    wd9Var2.c = a;
                    o48Var.e.getClass();
                    wd9Var2.d = 0.0f;
                    wd9Var2.e = o48Var.e.g();
                    Vector vector = o48Var.b;
                    if (vector == null) {
                        size = 0;
                    } else {
                        size = vector.size();
                    }
                    if (size == 0) {
                        i = 0;
                    } else {
                        Vector vector2 = o48Var.b;
                        if (size == 1) {
                            fk8[] fk8VarArr2 = new fk8[vector2.size()];
                            vector2.toArray(fk8VarArr2);
                            fk8 fk8Var3 = fk8VarArr2[0];
                            float f8 = ((wd9Var2.a * wd9Var2.e) * 1.0f) / wd9Var2.f;
                            fk8Var3.getClass();
                            PointF pointF = new PointF((float) fk8Var3.a, (float) fk8Var3.b);
                            if (Math.abs(wd9Var2.d) > 0.0f) {
                                f6 = wd9Var2.d;
                            } else {
                                f6 = 0.0f;
                            }
                            float f9 = wd9Var2.c;
                            wd9Var2.c();
                            wd9Var2.b(1);
                            wd9Var2.a(pointF, f8, f6, f9, 0);
                        } else {
                            int size2 = vector2.size();
                            fk8[] fk8VarArr3 = new fk8[size2];
                            vector2.toArray(fk8VarArr3);
                            wd9Var2.c();
                            int i4 = 0;
                            while (i4 < size2 - 1) {
                                fk8 fk8Var4 = fk8VarArr3[i4];
                                int i5 = i4 + 1;
                                fk8 fk8Var5 = fk8VarArr3[i5];
                                double a2 = fk8Var4.a(fk8Var5);
                                int i6 = size2;
                                double d6 = fk8Var5.a - fk8Var4.a;
                                int i7 = i3;
                                double d7 = fk8Var5.b - fk8Var4.b;
                                double d8 = fk8Var5.c;
                                float f10 = f7;
                                double d9 = d8 - fk8Var4.c;
                                fk8 fk8Var6 = new fk8(1.0d, 1.0d, 0.0d);
                                if (Math.abs(wd9Var2.d) > f10) {
                                    fk8[] fk8VarArr4 = fk8VarArr3;
                                    atan2 = wd9Var2.d;
                                    fk8VarArr = fk8VarArr4;
                                    d = d9;
                                    d2 = d6;
                                    d3 = d8;
                                } else {
                                    d = d9;
                                    fk8VarArr = fk8VarArr3;
                                    d2 = d6;
                                    d3 = d8;
                                    atan2 = (float) Math.atan2(d7, d2);
                                }
                                double d10 = d2;
                                float f11 = (float) ((((wd9Var2.a * d3) * wd9Var2.e) * 1.0d) / wd9Var2.f);
                                double max = Math.max(1.0f, wd9Var2.b * f11);
                                if (a2 > 0.0d) {
                                    double d11 = 1.0d / a2;
                                    fk8Var = new fk8(d10 * d11, d7 * d11, d * d11);
                                } else {
                                    fk8Var = fk8Var6;
                                }
                                float min = Math.min(1.0f, wd9Var2.c * 1.15f);
                                boolean z4 = fk8Var4.d;
                                boolean z5 = fk8Var5.d;
                                fk8[] fk8VarArr5 = fk8VarArr;
                                int i8 = wd9Var2.h;
                                wd9Var2.b((int) Math.ceil((a2 - wd9Var2.g) / max));
                                ByteBuffer byteBuffer = wd9Var2.j;
                                if (byteBuffer != null && i8 >= 0) {
                                    f = f11;
                                    if (i8 < wd9Var2.i) {
                                        byteBuffer.position(i8 * 20);
                                    }
                                } else {
                                    f = f11;
                                }
                                double d12 = wd9Var2.g;
                                fk8 fk8Var7 = new fk8(fk8Var4.a + (fk8Var.a * d12), fk8Var4.b + (fk8Var.b * d12), fk8Var4.c + (fk8Var.c * d12));
                                double d13 = d12;
                                fk8 fk8Var8 = fk8Var7;
                                boolean z6 = true;
                                while (true) {
                                    if (d13 <= a2) {
                                        if (z4) {
                                            f4 = min;
                                        } else {
                                            f4 = wd9Var2.c;
                                        }
                                        d4 = d13;
                                        z3 = z5;
                                        fk8Var2 = fk8Var5;
                                        f2 = f;
                                        double d14 = a2;
                                        float f12 = f4;
                                        f3 = atan2;
                                        fk8 fk8Var9 = fk8Var8;
                                        boolean a3 = wd9Var2.a(new PointF((float) fk8Var8.a, (float) fk8Var8.b), f2, f3, f12, -1);
                                        d5 = d14;
                                        if (!a3) {
                                            z6 = a3;
                                            break;
                                        }
                                        fk8 fk8Var10 = new fk8(fk8Var9.a + (fk8Var.a * max), fk8Var9.b + (fk8Var.b * max), fk8Var9.c + (fk8Var.c * max));
                                        z6 = a3;
                                        f = f2;
                                        atan2 = f3;
                                        z5 = z3;
                                        a2 = d5;
                                        fk8Var8 = fk8Var10;
                                        fk8Var5 = fk8Var2;
                                        d13 = d4 + max;
                                        z4 = false;
                                    } else {
                                        d4 = d13;
                                        z3 = z5;
                                        fk8Var2 = fk8Var5;
                                        d5 = a2;
                                        f2 = f;
                                        f3 = atan2;
                                        break;
                                    }
                                }
                                if (z6 && z3) {
                                    wd9Var2.b(1);
                                    wd9Var2.a(new PointF((float) fk8Var2.a, (float) fk8Var2.b), f2, f3, min, -1);
                                }
                                wd9Var2.g = d4 - d5;
                                size2 = i6;
                                i4 = i5;
                                i3 = i7;
                                f7 = f10;
                                fk8VarArr3 = fk8VarArr5;
                            }
                        }
                        float f13 = f7;
                        int i9 = i3;
                        o48Var.a = wd9Var2.g;
                        rectF = new RectF(f13, f13, f13, f13);
                        int i10 = wd9Var2.h;
                        if (i10 <= 0) {
                            i = 0;
                        } else {
                            int i11 = i10 - 1;
                            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                            allocateDirect.order(ByteOrder.nativeOrder());
                            FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                            asFloatBuffer.position(0);
                            ByteBuffer byteBuffer2 = wd9Var2.j;
                            if (byteBuffer2 != null && wd9Var2.i > 0) {
                                byteBuffer2.position(0);
                            }
                            int i12 = 0;
                            for (int i13 = 0; i13 < i10; i13++) {
                                float f14 = wd9Var2.j.getFloat();
                                float f15 = wd9Var2.j.getFloat();
                                float f16 = wd9Var2.j.getFloat();
                                float f17 = wd9Var2.j.getFloat();
                                float f18 = wd9Var2.j.getFloat();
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
            es8 es8Var = this.a;
            if (es8Var != null) {
                es8Var.a0();
            }
            RectF rectF3 = this.h;
            if (rectF3 != null) {
                rectF3.union(rectF);
            } else {
                this.h = rectF;
            }
        }
    }

    public final qx m(RectF rectF, boolean z) {
        if (rectF == null || !rectF.setIntersect(rectF, f())) {
            return null;
        }
        Object obj = this.a.b;
        qx qxVar = new qx((ByteBuffer) h(rectF, true, z, false).c, z ? 1 : 0, rectF);
        ((ee9) this.a.b).b.b(UUID.randomUUID(), new p08(this, qxVar, (byte) 1));
        return qxVar;
    }

    public final void n(int r19, defpackage.o48 r20, float r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r08.n(int, o48, float):void");
    }

    public final void o(int i, int i2, mga mgaVar, float f) {
        iga igaVar;
        int currentColor;
        int i3;
        if (mgaVar != null) {
            w01 w01Var = this.i;
            v01 v01Var = mgaVar.a;
            if (v01Var != null && i == this.q) {
                w01Var = v01Var;
            }
            if (w01Var != null && this.f != null && (igaVar = (iga) this.r.get(w01Var.h(0))) != null) {
                GLES20.glUseProgram(igaVar.a);
                GLES20.glUniformMatrix4fv(igaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
                GLES20.glUniform1i(igaVar.d("texture"), 0);
                GLES20.glUniform1i(igaVar.d("mask"), 1);
                iga.a(igaVar.d("color"), fn2.o(this.f.getCurrentColor(), (int) (Color.alpha(currentColor) * f)));
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, i);
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, i2);
                if (w01Var instanceof v01) {
                    GLES20.glUniform1i(igaVar.d("type"), ((v01) w01Var).n());
                    int d = igaVar.d("resolution");
                    jqa jqaVar = this.g;
                    GLES20.glUniform2f(d, jqaVar.a, jqaVar.b);
                    GLES20.glUniform2f(igaVar.d("center"), mgaVar.b, mgaVar.c);
                    GLES20.glUniform2f(igaVar.d("radius"), mgaVar.d, mgaVar.e);
                    GLES20.glUniform1f(igaVar.d("thickness"), mgaVar.f);
                    GLES20.glUniform1f(igaVar.d("rounding"), mgaVar.g);
                    GLES20.glUniform2f(igaVar.d("middle"), mgaVar.i, mgaVar.j);
                    GLES20.glUniform1f(igaVar.d("rotation"), mgaVar.h);
                    GLES20.glUniform1i(igaVar.d("fill"), mgaVar.l ? 1 : 0);
                    GLES20.glUniform1f(igaVar.d("arrowTriangleLength"), mgaVar.k);
                    GLES20.glUniform1i(igaVar.d("composite"), 0);
                    int d2 = igaVar.d("clear");
                    if (mgaVar == this.d) {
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
                c7f.a();
            }
        }
    }

    public final void p(qx qxVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        es8 es8Var;
        wqb wqbVar;
        if (qxVar != null) {
            try {
                byte[] bArr = new byte[1024];
                byte[] bArr2 = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream((File) qxVar.d);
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
                ed4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (qxVar.b && (wqbVar = this.D) != null) {
                j = wqbVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) qxVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) qxVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (es8Var = this.a) != null) {
                es8Var.a0();
            }
            if (z && (file = (File) qxVar.d) != null) {
                file.delete();
                qxVar.d = null;
            }
        }
    }

    public final void q(w01 w01Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = w01Var;
        if ((w01Var instanceof q01) && (bitmap = this.A) != null && this.F == null) {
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
            ee9 ee9Var = this.f;
            if (ee9Var != null && (c = ee9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            wqb wqbVar = this.z;
            if (wqbVar != null) {
                wqbVar.a(false);
            }
            this.z = new wqb(this.C);
        }
    }
}
