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
public final class kz7 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public opb D;
    public boolean E;
    public final tl0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public ui4 a;
    public h38 b;
    public gfa c;
    public gfa d;
    public xc9 f;
    public final cpa g;
    public RectF h;
    public w01 i;
    public opb k;
    public opb l;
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
    public opb z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final pc9 e = new Object();

    public kz7(cpa cpaVar, Bitmap bitmap, int i, tl0 tl0Var) {
        this.F = tl0Var;
        this.g = cpaVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) cpaVar.a) * ((int) cpaVar.b)) << 2);
        this.x = dqe.b(cpaVar.a, cpaVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(cpaVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(cpaVar.b);
        this.m.putFloat(cpaVar.a);
        this.m.putFloat(cpaVar.b);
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
        opb opbVar = this.k;
        if (opbVar != null) {
            opbVar.a(z);
        }
        opb opbVar2 = this.D;
        if (opbVar2 != null) {
            opbVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (opb opbVar3 : hashMap.values()) {
            if (opbVar3 != null) {
                opbVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        opb opbVar4 = this.z;
        if (opbVar4 != null) {
            opbVar4.a(true);
        }
        opb opbVar5 = this.l;
        if (opbVar5 != null) {
            opbVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (cfa cfaVar : map.values()) {
                if (cfaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    cfaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        i5f.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            cpa cpaVar = this.g;
            GLES20.glViewport(0, 0, (int) cpaVar.a, (int) cpaVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
        }
        GLES20.glBindFramebuffer(36160, 0);
        ui4 ui4Var = this.a;
        if (ui4Var != null) {
            ui4Var.v();
        }
        pc9 pc9Var = this.e;
        pc9Var.h = 0;
        pc9Var.g = 0.0d;
        ByteBuffer byteBuffer = pc9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(h38 h38Var, int i, boolean z, xq5 xq5Var) {
        if (this.r != null && this.i != null) {
            this.f.f(new qk3(this, h38Var, i, z, xq5Var));
        }
    }

    public final defpackage.qx d(defpackage.h38 r27, int r28, android.graphics.RectF r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kz7.d(h38, int, android.graphics.RectF):qx");
    }

    public final qx e(gfa gfaVar, int i, RectF rectF) {
        boolean z;
        w01 w01Var = gfaVar.a;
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
        cpa cpaVar = this.g;
        GLES20.glViewport(0, 0, (int) cpaVar.a, (int) cpaVar.b);
        cfa cfaVar = (cfa) this.r.get(w01Var.h(1));
        if (cfaVar == null) {
            return null;
        }
        GLES20.glUseProgram(cfaVar.a);
        GLES20.glUniformMatrix4fv(cfaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(cfaVar.d("texture"), 0);
        GLES20.glUniform1i(cfaVar.d("mask"), 1);
        cfa.a(cfaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((w01Var instanceof q01) && this.z != null) {
            GLES20.glUniform1i(cfaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (w01Var instanceof v01) {
            GLES20.glUniform1i(cfaVar.d("type"), gfaVar.a.n());
            GLES20.glUniform2f(cfaVar.d("resolution"), cpaVar.a, cpaVar.b);
            GLES20.glUniform2f(cfaVar.d("center"), gfaVar.b, gfaVar.c);
            GLES20.glUniform2f(cfaVar.d("radius"), gfaVar.d, gfaVar.e);
            GLES20.glUniform1f(cfaVar.d("thickness"), gfaVar.f);
            GLES20.glUniform1f(cfaVar.d("rounding"), gfaVar.g);
            GLES20.glUniform2f(cfaVar.d("middle"), gfaVar.i, gfaVar.j);
            GLES20.glUniform1f(cfaVar.d("rotation"), gfaVar.h);
            GLES20.glUniform1i(cfaVar.d("fill"), gfaVar.l ? 1 : 0);
            GLES20.glUniform1f(cfaVar.d("arrowTriangleLength"), gfaVar.k);
            GLES20.glUniform1i(cfaVar.d("composite"), 1);
            GLES20.glUniform1i(cfaVar.d("clear"), 0);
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
        ui4 ui4Var = this.a;
        if (ui4Var != null && this.s <= 0) {
            ui4Var.v();
        }
        this.s--;
        pc9 pc9Var = this.e;
        pc9Var.h = 0;
        pc9Var.g = 0.0d;
        ByteBuffer byteBuffer = pc9Var.j;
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
        cpa cpaVar = this.g;
        return new RectF(0.0f, 0.0f, cpaVar.a, cpaVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i == 0) {
            int b = opb.b(this.g);
            this.p = b;
            return b;
        }
        return i;
    }

    public final vn4 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        String str;
        int j;
        opb opbVar;
        vn4 vn4Var;
        cfa cfaVar;
        int i;
        int j2;
        opb opbVar2;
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
        cpa cpaVar = this.g;
        GLES20.glViewport(0, 0, (int) cpaVar.a, (int) cpaVar.b);
        Map map = this.r;
        if (map != null) {
            if (z) {
                str = "nonPremultipliedBlit";
            } else if (this.G) {
                str = "maskingBlit";
            } else {
                str = "blit";
            }
            cfa cfaVar2 = (cfa) map.get(str);
            if (cfaVar2 != null) {
                GLES20.glUseProgram(cfaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i2, -i3);
                float[] c = dqe.c(this.x, dqe.a(matrix));
                GLES20.glUniformMatrix4fv(cfaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (!z && this.G) {
                    GLES20.glUniform1i(cfaVar2.d("texture"), 1);
                    GLES20.glUniform1i(cfaVar2.d("mask"), 0);
                    GLES20.glUniform1f(cfaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (opbVar2 = this.D) != null) {
                        j2 = opbVar2.c();
                    } else {
                        j2 = j();
                    }
                    GLES20.glBindTexture(3553, j2);
                    GLES20.glActiveTexture(33985);
                    GLES20.glBindTexture(3553, this.l.c());
                } else {
                    GLES20.glUniform1i(cfaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (opbVar = this.D) != null) {
                        j = opbVar.c();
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
                if (z3 && !z2 && (cfaVar = (cfa) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(cfaVar.a);
                    GLES20.glUniformMatrix4fv(cfaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(cfaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(cfaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(cfaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    yl0 yl0Var = this.F.m;
                    if (yl0Var != null) {
                        i = yl0Var.s[2];
                    } else {
                        i = -1;
                    }
                    GLES20.glBindTexture(3553, i);
                    GLES20.glUniform1f(cfaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(cfaVar.d("mask"), 2);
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
                    vn4Var = new vn4(null, this.u, (byte) 12);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    vn4Var = new vn4(createBitmap, null, (byte) 12);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i4;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i5;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return vn4Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            i5f.a();
        }
        return this.o;
    }

    public final int j() {
        opb opbVar = this.k;
        if (opbVar != null) {
            return opbVar.c();
        }
        return 0;
    }

    public final void k(gfa gfaVar) {
        if (gfaVar == null) {
            return;
        }
        this.f.f(new gz7(this, gfaVar, (byte) 0));
    }

    public final void l(h38 h38Var, boolean z, boolean z2) {
        int i;
        int i2;
        float a;
        int size;
        double d;
        xi8[] xi8VarArr;
        double d2;
        double d3;
        float atan2;
        xi8 xi8Var;
        float f;
        double d4;
        boolean z3;
        xi8 xi8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        float f5;
        char c;
        char c2;
        float f6;
        this.b = h38Var;
        if (h38Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            i5f.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                cpa cpaVar = this.g;
                GLES20.glViewport(0, 0, (int) cpaVar.a, (int) cpaVar.b);
                float f7 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                }
                Map map = this.r;
                if (map != null) {
                    w01 w01Var = h38Var.e;
                    int i3 = 2;
                    cfa cfaVar = (cfa) map.get(w01Var.h(2));
                    if (cfaVar == null) {
                        return;
                    }
                    GLES20.glUseProgram(cfaVar.a);
                    opb opbVar = (opb) this.j.get(Integer.valueOf(w01Var.k()));
                    if (opbVar == null) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inScaled = false;
                        opbVar = new opb(BitmapFactory.decodeResource(a.b.getResources(), w01Var.k(), options));
                        this.j.put(Integer.valueOf(w01Var.k()), opbVar);
                    }
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, opbVar.c());
                    GLES20.glUniformMatrix4fv(cfaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                    GLES20.glUniform1i(cfaVar.d("texture"), 0);
                    pc9 pc9Var = this.e;
                    if (!z2) {
                        pc9Var.f = this.f.getScaleX();
                    } else {
                        pc9Var.f = 1.0f;
                    }
                    pc9 pc9Var2 = this.e;
                    pc9Var2.a = h38Var.d;
                    pc9Var2.b = h38Var.e.j();
                    if (z2) {
                        a = 1.0f;
                    } else {
                        a = h38Var.e.a();
                    }
                    pc9Var2.c = a;
                    h38Var.e.getClass();
                    pc9Var2.d = 0.0f;
                    pc9Var2.e = h38Var.e.g();
                    Vector vector = h38Var.b;
                    if (vector == null) {
                        size = 0;
                    } else {
                        size = vector.size();
                    }
                    if (size == 0) {
                        i = 0;
                    } else {
                        Vector vector2 = h38Var.b;
                        if (size == 1) {
                            xi8[] xi8VarArr2 = new xi8[vector2.size()];
                            vector2.toArray(xi8VarArr2);
                            xi8 xi8Var3 = xi8VarArr2[0];
                            float f8 = ((pc9Var2.a * pc9Var2.e) * 1.0f) / pc9Var2.f;
                            xi8Var3.getClass();
                            PointF pointF = new PointF((float) xi8Var3.a, (float) xi8Var3.b);
                            if (Math.abs(pc9Var2.d) > 0.0f) {
                                f6 = pc9Var2.d;
                            } else {
                                f6 = 0.0f;
                            }
                            float f9 = pc9Var2.c;
                            pc9Var2.c();
                            pc9Var2.b(1);
                            pc9Var2.a(pointF, f8, f6, f9, 0);
                        } else {
                            int size2 = vector2.size();
                            xi8[] xi8VarArr3 = new xi8[size2];
                            vector2.toArray(xi8VarArr3);
                            pc9Var2.c();
                            int i4 = 0;
                            while (i4 < size2 - 1) {
                                xi8 xi8Var4 = xi8VarArr3[i4];
                                int i5 = i4 + 1;
                                xi8 xi8Var5 = xi8VarArr3[i5];
                                double a2 = xi8Var4.a(xi8Var5);
                                int i6 = size2;
                                double d6 = xi8Var5.a - xi8Var4.a;
                                int i7 = i3;
                                double d7 = xi8Var5.b - xi8Var4.b;
                                double d8 = xi8Var5.c;
                                float f10 = f7;
                                double d9 = d8 - xi8Var4.c;
                                xi8 xi8Var6 = new xi8(1.0d, 1.0d, 0.0d);
                                if (Math.abs(pc9Var2.d) > f10) {
                                    xi8[] xi8VarArr4 = xi8VarArr3;
                                    atan2 = pc9Var2.d;
                                    xi8VarArr = xi8VarArr4;
                                    d = d9;
                                    d2 = d6;
                                    d3 = d8;
                                } else {
                                    d = d9;
                                    xi8VarArr = xi8VarArr3;
                                    d2 = d6;
                                    d3 = d8;
                                    atan2 = (float) Math.atan2(d7, d2);
                                }
                                double d10 = d2;
                                float f11 = (float) ((((pc9Var2.a * d3) * pc9Var2.e) * 1.0d) / pc9Var2.f);
                                double max = Math.max(1.0f, pc9Var2.b * f11);
                                if (a2 > 0.0d) {
                                    double d11 = 1.0d / a2;
                                    xi8Var = new xi8(d10 * d11, d7 * d11, d * d11);
                                } else {
                                    xi8Var = xi8Var6;
                                }
                                float min = Math.min(1.0f, pc9Var2.c * 1.15f);
                                boolean z4 = xi8Var4.d;
                                boolean z5 = xi8Var5.d;
                                xi8[] xi8VarArr5 = xi8VarArr;
                                int i8 = pc9Var2.h;
                                pc9Var2.b((int) Math.ceil((a2 - pc9Var2.g) / max));
                                ByteBuffer byteBuffer = pc9Var2.j;
                                if (byteBuffer != null && i8 >= 0) {
                                    f = f11;
                                    if (i8 < pc9Var2.i) {
                                        byteBuffer.position(i8 * 20);
                                    }
                                } else {
                                    f = f11;
                                }
                                double d12 = pc9Var2.g;
                                xi8 xi8Var7 = new xi8(xi8Var4.a + (xi8Var.a * d12), xi8Var4.b + (xi8Var.b * d12), xi8Var4.c + (xi8Var.c * d12));
                                double d13 = d12;
                                xi8 xi8Var8 = xi8Var7;
                                boolean z6 = true;
                                while (true) {
                                    if (d13 <= a2) {
                                        if (z4) {
                                            f4 = min;
                                        } else {
                                            f4 = pc9Var2.c;
                                        }
                                        d4 = d13;
                                        z3 = z5;
                                        xi8Var2 = xi8Var5;
                                        f2 = f;
                                        double d14 = a2;
                                        float f12 = f4;
                                        f3 = atan2;
                                        xi8 xi8Var9 = xi8Var8;
                                        boolean a3 = pc9Var2.a(new PointF((float) xi8Var8.a, (float) xi8Var8.b), f2, f3, f12, -1);
                                        d5 = d14;
                                        if (!a3) {
                                            z6 = a3;
                                            break;
                                        }
                                        xi8 xi8Var10 = new xi8(xi8Var9.a + (xi8Var.a * max), xi8Var9.b + (xi8Var.b * max), xi8Var9.c + (xi8Var.c * max));
                                        z6 = a3;
                                        f = f2;
                                        atan2 = f3;
                                        z5 = z3;
                                        a2 = d5;
                                        xi8Var8 = xi8Var10;
                                        xi8Var5 = xi8Var2;
                                        d13 = d4 + max;
                                        z4 = false;
                                    } else {
                                        d4 = d13;
                                        z3 = z5;
                                        xi8Var2 = xi8Var5;
                                        d5 = a2;
                                        f2 = f;
                                        f3 = atan2;
                                        break;
                                    }
                                }
                                if (z6 && z3) {
                                    pc9Var2.b(1);
                                    pc9Var2.a(new PointF((float) xi8Var2.a, (float) xi8Var2.b), f2, f3, min, -1);
                                }
                                pc9Var2.g = d4 - d5;
                                size2 = i6;
                                i4 = i5;
                                i3 = i7;
                                f7 = f10;
                                xi8VarArr3 = xi8VarArr5;
                            }
                        }
                        float f13 = f7;
                        int i9 = i3;
                        h38Var.a = pc9Var2.g;
                        rectF = new RectF(f13, f13, f13, f13);
                        int i10 = pc9Var2.h;
                        if (i10 <= 0) {
                            i = 0;
                        } else {
                            int i11 = i10 - 1;
                            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                            allocateDirect.order(ByteOrder.nativeOrder());
                            FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                            asFloatBuffer.position(0);
                            ByteBuffer byteBuffer2 = pc9Var2.j;
                            if (byteBuffer2 != null && pc9Var2.i > 0) {
                                byteBuffer2.position(0);
                            }
                            int i12 = 0;
                            for (int i13 = 0; i13 < i10; i13++) {
                                float f14 = pc9Var2.j.getFloat();
                                float f15 = pc9Var2.j.getFloat();
                                float f16 = pc9Var2.j.getFloat();
                                float f17 = pc9Var2.j.getFloat();
                                float f18 = pc9Var2.j.getFloat();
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
            ui4 ui4Var = this.a;
            if (ui4Var != null) {
                ui4Var.v();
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
        ((xc9) this.a.b).b.b(UUID.randomUUID(), new iz7(this, qxVar, (byte) 1));
        return qxVar;
    }

    public final void n(int r19, defpackage.h38 r20, float r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kz7.n(int, h38, float):void");
    }

    public final void o(int i, int i2, gfa gfaVar, float f) {
        cfa cfaVar;
        int currentColor;
        int i3;
        if (gfaVar != null) {
            w01 w01Var = this.i;
            v01 v01Var = gfaVar.a;
            if (v01Var != null && i == this.q) {
                w01Var = v01Var;
            }
            if (w01Var != null && this.f != null && (cfaVar = (cfa) this.r.get(w01Var.h(0))) != null) {
                GLES20.glUseProgram(cfaVar.a);
                GLES20.glUniformMatrix4fv(cfaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
                GLES20.glUniform1i(cfaVar.d("texture"), 0);
                GLES20.glUniform1i(cfaVar.d("mask"), 1);
                cfa.a(cfaVar.d("color"), en2.o(this.f.getCurrentColor(), (int) (Color.alpha(currentColor) * f)));
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, i);
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, i2);
                if (w01Var instanceof v01) {
                    GLES20.glUniform1i(cfaVar.d("type"), ((v01) w01Var).n());
                    int d = cfaVar.d("resolution");
                    cpa cpaVar = this.g;
                    GLES20.glUniform2f(d, cpaVar.a, cpaVar.b);
                    GLES20.glUniform2f(cfaVar.d("center"), gfaVar.b, gfaVar.c);
                    GLES20.glUniform2f(cfaVar.d("radius"), gfaVar.d, gfaVar.e);
                    GLES20.glUniform1f(cfaVar.d("thickness"), gfaVar.f);
                    GLES20.glUniform1f(cfaVar.d("rounding"), gfaVar.g);
                    GLES20.glUniform2f(cfaVar.d("middle"), gfaVar.i, gfaVar.j);
                    GLES20.glUniform1f(cfaVar.d("rotation"), gfaVar.h);
                    GLES20.glUniform1i(cfaVar.d("fill"), gfaVar.l ? 1 : 0);
                    GLES20.glUniform1f(cfaVar.d("arrowTriangleLength"), gfaVar.k);
                    GLES20.glUniform1i(cfaVar.d("composite"), 0);
                    int d2 = cfaVar.d("clear");
                    if (gfaVar == this.d) {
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
                i5f.a();
            }
        }
    }

    public final void p(qx qxVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        ui4 ui4Var;
        opb opbVar;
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
                yc4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (qxVar.b && (opbVar = this.D) != null) {
                j = opbVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) qxVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) qxVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (ui4Var = this.a) != null) {
                ui4Var.v();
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
            xc9 xc9Var = this.f;
            if (xc9Var != null && (c = xc9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            opb opbVar = this.z;
            if (opbVar != null) {
                opbVar.a(false);
            }
            this.z = new opb(this.C);
        }
    }
}
