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
public final class s18 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public yrb D;
    public boolean E;
    public final em0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public fc9 a;
    public p58 b;
    public nha c;
    public nha d;
    public ff9 f;
    public final mra g;
    public RectF h;
    public h11 i;
    public yrb k;
    public yrb l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public Map r;
    public int s;
    public final ByteBuffer u;
    public boolean v;
    public px w;
    public final float[] x;
    public float[] y;
    public yrb z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final xe9 e = new Object();

    public s18(mra mraVar, Bitmap bitmap, int i, em0 em0Var) {
        this.F = em0Var;
        this.g = mraVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) mraVar.a) * ((int) mraVar.b)) << 2);
        this.x = cte.b(mraVar.a, mraVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(mraVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(mraVar.b);
        this.m.putFloat(mraVar.a);
        this.m.putFloat(mraVar.b);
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
        yrb yrbVar = this.k;
        if (yrbVar != null) {
            yrbVar.a(z);
        }
        yrb yrbVar2 = this.D;
        if (yrbVar2 != null) {
            yrbVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (yrb yrbVar3 : hashMap.values()) {
            if (yrbVar3 != null) {
                yrbVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        yrb yrbVar4 = this.z;
        if (yrbVar4 != null) {
            yrbVar4.a(true);
        }
        yrb yrbVar5 = this.l;
        if (yrbVar5 != null) {
            yrbVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (jha jhaVar : map.values()) {
                if (jhaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    jhaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        c8f.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            mra mraVar = this.g;
            GLES20.glViewport(0, 0, (int) mraVar.a, (int) mraVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
        }
        GLES20.glBindFramebuffer(36160, 0);
        fc9 fc9Var = this.a;
        if (fc9Var != null) {
            fc9Var.f0();
        }
        xe9 xe9Var = this.e;
        xe9Var.h = 0;
        xe9Var.g = 0.0d;
        ByteBuffer byteBuffer = xe9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(p58 p58Var, int i, boolean z, xs5 xs5Var) {
        if (this.r != null && this.i != null) {
            this.f.f(new kl3(this, p58Var, i, z, xs5Var));
        }
    }

    public final defpackage.px d(defpackage.p58 r27, int r28, android.graphics.RectF r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s18.d(p58, int, android.graphics.RectF):px");
    }

    public final px e(nha nhaVar, int i, RectF rectF) {
        boolean z;
        h11 h11Var = nhaVar.a;
        if (h11Var == null) {
            h11Var = this.i;
        }
        if (this.F != null && (h11Var instanceof b11)) {
            z = true;
        } else {
            z = false;
        }
        px m = m(rectF, z);
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        mra mraVar = this.g;
        GLES20.glViewport(0, 0, (int) mraVar.a, (int) mraVar.b);
        jha jhaVar = (jha) this.r.get(h11Var.h(1));
        if (jhaVar == null) {
            return null;
        }
        GLES20.glUseProgram(jhaVar.a);
        GLES20.glUniformMatrix4fv(jhaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(jhaVar.d("texture"), 0);
        GLES20.glUniform1i(jhaVar.d("mask"), 1);
        jha.a(jhaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((h11Var instanceof b11) && this.z != null) {
            GLES20.glUniform1i(jhaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (h11Var instanceof g11) {
            GLES20.glUniform1i(jhaVar.d("type"), nhaVar.a.n());
            GLES20.glUniform2f(jhaVar.d("resolution"), mraVar.a, mraVar.b);
            GLES20.glUniform2f(jhaVar.d("center"), nhaVar.b, nhaVar.c);
            GLES20.glUniform2f(jhaVar.d("radius"), nhaVar.d, nhaVar.e);
            GLES20.glUniform1f(jhaVar.d("thickness"), nhaVar.f);
            GLES20.glUniform1f(jhaVar.d("rounding"), nhaVar.g);
            GLES20.glUniform2f(jhaVar.d("middle"), nhaVar.i, nhaVar.j);
            GLES20.glUniform1f(jhaVar.d("rotation"), nhaVar.h);
            GLES20.glUniform1i(jhaVar.d("fill"), nhaVar.l ? 1 : 0);
            GLES20.glUniform1f(jhaVar.d("arrowTriangleLength"), nhaVar.k);
            GLES20.glUniform1i(jhaVar.d("composite"), 1);
            GLES20.glUniform1i(jhaVar.d("clear"), 0);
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
        fc9 fc9Var = this.a;
        if (fc9Var != null && this.s <= 0) {
            fc9Var.f0();
        }
        this.s--;
        xe9 xe9Var = this.e;
        xe9Var.h = 0;
        xe9Var.g = 0.0d;
        ByteBuffer byteBuffer = xe9Var.j;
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
        mra mraVar = this.g;
        return new RectF(0.0f, 0.0f, mraVar.a, mraVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i == 0) {
            int b = yrb.b(this.g);
            this.p = b;
            return b;
        }
        return i;
    }

    public final jl4 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        String str;
        int j;
        yrb yrbVar;
        jl4 jl4Var;
        jha jhaVar;
        int i;
        int j2;
        yrb yrbVar2;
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
        mra mraVar = this.g;
        GLES20.glViewport(0, 0, (int) mraVar.a, (int) mraVar.b);
        Map map = this.r;
        if (map != null) {
            if (z) {
                str = "nonPremultipliedBlit";
            } else if (this.G) {
                str = "maskingBlit";
            } else {
                str = "blit";
            }
            jha jhaVar2 = (jha) map.get(str);
            if (jhaVar2 != null) {
                GLES20.glUseProgram(jhaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i2, -i3);
                float[] c = cte.c(this.x, cte.a(matrix));
                GLES20.glUniformMatrix4fv(jhaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (!z && this.G) {
                    GLES20.glUniform1i(jhaVar2.d("texture"), 1);
                    GLES20.glUniform1i(jhaVar2.d("mask"), 0);
                    GLES20.glUniform1f(jhaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (yrbVar2 = this.D) != null) {
                        j2 = yrbVar2.c();
                    } else {
                        j2 = j();
                    }
                    GLES20.glBindTexture(3553, j2);
                    GLES20.glActiveTexture(33985);
                    GLES20.glBindTexture(3553, this.l.c());
                } else {
                    GLES20.glUniform1i(jhaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (yrbVar = this.D) != null) {
                        j = yrbVar.c();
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
                if (z3 && !z2 && (jhaVar = (jha) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(jhaVar.a);
                    GLES20.glUniformMatrix4fv(jhaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(jhaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(jhaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(jhaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    jm0 jm0Var = this.F.m;
                    if (jm0Var != null) {
                        i = jm0Var.s[2];
                    } else {
                        i = -1;
                    }
                    GLES20.glBindTexture(3553, i);
                    GLES20.glUniform1f(jhaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(jhaVar.d("mask"), 2);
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
                    jl4Var = new jl4(null, this.u, (byte) 14);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    jl4Var = new jl4(createBitmap, null, (byte) 14);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i4;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i5;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return jl4Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            c8f.a();
        }
        return this.o;
    }

    public final int j() {
        yrb yrbVar = this.k;
        if (yrbVar != null) {
            return yrbVar.c();
        }
        return 0;
    }

    public final void k(nha nhaVar) {
        if (nhaVar == null) {
            return;
        }
        this.f.f(new o18(this, nhaVar, (byte) 0));
    }

    public final void l(p58 p58Var, boolean z, boolean z2) {
        int i;
        int i2;
        float a;
        int size;
        double d;
        hl8[] hl8VarArr;
        double d2;
        double d3;
        float atan2;
        hl8 hl8Var;
        float f;
        double d4;
        boolean z3;
        hl8 hl8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        float f5;
        char c;
        char c2;
        float f6;
        this.b = p58Var;
        if (p58Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            c8f.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                mra mraVar = this.g;
                GLES20.glViewport(0, 0, (int) mraVar.a, (int) mraVar.b);
                float f7 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                }
                Map map = this.r;
                if (map != null) {
                    h11 h11Var = p58Var.e;
                    int i3 = 2;
                    jha jhaVar = (jha) map.get(h11Var.h(2));
                    if (jhaVar == null) {
                        return;
                    }
                    GLES20.glUseProgram(jhaVar.a);
                    yrb yrbVar = (yrb) this.j.get(Integer.valueOf(h11Var.k()));
                    if (yrbVar == null) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inScaled = false;
                        yrbVar = new yrb(BitmapFactory.decodeResource(a.b.getResources(), h11Var.k(), options));
                        this.j.put(Integer.valueOf(h11Var.k()), yrbVar);
                    }
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, yrbVar.c());
                    GLES20.glUniformMatrix4fv(jhaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                    GLES20.glUniform1i(jhaVar.d("texture"), 0);
                    xe9 xe9Var = this.e;
                    if (!z2) {
                        xe9Var.f = this.f.getScaleX();
                    } else {
                        xe9Var.f = 1.0f;
                    }
                    xe9 xe9Var2 = this.e;
                    xe9Var2.a = p58Var.d;
                    xe9Var2.b = p58Var.e.j();
                    if (z2) {
                        a = 1.0f;
                    } else {
                        a = p58Var.e.a();
                    }
                    xe9Var2.c = a;
                    p58Var.e.getClass();
                    xe9Var2.d = 0.0f;
                    xe9Var2.e = p58Var.e.g();
                    Vector vector = p58Var.b;
                    if (vector == null) {
                        size = 0;
                    } else {
                        size = vector.size();
                    }
                    if (size == 0) {
                        i = 0;
                    } else {
                        Vector vector2 = p58Var.b;
                        if (size == 1) {
                            hl8[] hl8VarArr2 = new hl8[vector2.size()];
                            vector2.toArray(hl8VarArr2);
                            hl8 hl8Var3 = hl8VarArr2[0];
                            float f8 = ((xe9Var2.a * xe9Var2.e) * 1.0f) / xe9Var2.f;
                            hl8Var3.getClass();
                            PointF pointF = new PointF((float) hl8Var3.a, (float) hl8Var3.b);
                            if (Math.abs(xe9Var2.d) > 0.0f) {
                                f6 = xe9Var2.d;
                            } else {
                                f6 = 0.0f;
                            }
                            float f9 = xe9Var2.c;
                            xe9Var2.c();
                            xe9Var2.b(1);
                            xe9Var2.a(pointF, f8, f6, f9, 0);
                        } else {
                            int size2 = vector2.size();
                            hl8[] hl8VarArr3 = new hl8[size2];
                            vector2.toArray(hl8VarArr3);
                            xe9Var2.c();
                            int i4 = 0;
                            while (i4 < size2 - 1) {
                                hl8 hl8Var4 = hl8VarArr3[i4];
                                int i5 = i4 + 1;
                                hl8 hl8Var5 = hl8VarArr3[i5];
                                double a2 = hl8Var4.a(hl8Var5);
                                int i6 = size2;
                                double d6 = hl8Var5.a - hl8Var4.a;
                                int i7 = i3;
                                double d7 = hl8Var5.b - hl8Var4.b;
                                double d8 = hl8Var5.c;
                                float f10 = f7;
                                double d9 = d8 - hl8Var4.c;
                                hl8 hl8Var6 = new hl8(1.0d, 1.0d, 0.0d);
                                if (Math.abs(xe9Var2.d) > f10) {
                                    hl8[] hl8VarArr4 = hl8VarArr3;
                                    atan2 = xe9Var2.d;
                                    hl8VarArr = hl8VarArr4;
                                    d = d9;
                                    d2 = d6;
                                    d3 = d8;
                                } else {
                                    d = d9;
                                    hl8VarArr = hl8VarArr3;
                                    d2 = d6;
                                    d3 = d8;
                                    atan2 = (float) Math.atan2(d7, d2);
                                }
                                double d10 = d2;
                                float f11 = (float) ((((xe9Var2.a * d3) * xe9Var2.e) * 1.0d) / xe9Var2.f);
                                double max = Math.max(1.0f, xe9Var2.b * f11);
                                if (a2 > 0.0d) {
                                    double d11 = 1.0d / a2;
                                    hl8Var = new hl8(d10 * d11, d7 * d11, d * d11);
                                } else {
                                    hl8Var = hl8Var6;
                                }
                                float min = Math.min(1.0f, xe9Var2.c * 1.15f);
                                boolean z4 = hl8Var4.d;
                                boolean z5 = hl8Var5.d;
                                hl8[] hl8VarArr5 = hl8VarArr;
                                int i8 = xe9Var2.h;
                                xe9Var2.b((int) Math.ceil((a2 - xe9Var2.g) / max));
                                ByteBuffer byteBuffer = xe9Var2.j;
                                if (byteBuffer != null && i8 >= 0) {
                                    f = f11;
                                    if (i8 < xe9Var2.i) {
                                        byteBuffer.position(i8 * 20);
                                    }
                                } else {
                                    f = f11;
                                }
                                double d12 = xe9Var2.g;
                                hl8 hl8Var7 = new hl8(hl8Var4.a + (hl8Var.a * d12), hl8Var4.b + (hl8Var.b * d12), hl8Var4.c + (hl8Var.c * d12));
                                double d13 = d12;
                                hl8 hl8Var8 = hl8Var7;
                                boolean z6 = true;
                                while (true) {
                                    if (d13 <= a2) {
                                        if (z4) {
                                            f4 = min;
                                        } else {
                                            f4 = xe9Var2.c;
                                        }
                                        d4 = d13;
                                        z3 = z5;
                                        hl8Var2 = hl8Var5;
                                        f2 = f;
                                        double d14 = a2;
                                        float f12 = f4;
                                        f3 = atan2;
                                        hl8 hl8Var9 = hl8Var8;
                                        boolean a3 = xe9Var2.a(new PointF((float) hl8Var8.a, (float) hl8Var8.b), f2, f3, f12, -1);
                                        d5 = d14;
                                        if (!a3) {
                                            z6 = a3;
                                            break;
                                        }
                                        hl8 hl8Var10 = new hl8(hl8Var9.a + (hl8Var.a * max), hl8Var9.b + (hl8Var.b * max), hl8Var9.c + (hl8Var.c * max));
                                        z6 = a3;
                                        f = f2;
                                        atan2 = f3;
                                        z5 = z3;
                                        a2 = d5;
                                        hl8Var8 = hl8Var10;
                                        hl8Var5 = hl8Var2;
                                        d13 = d4 + max;
                                        z4 = false;
                                    } else {
                                        d4 = d13;
                                        z3 = z5;
                                        hl8Var2 = hl8Var5;
                                        d5 = a2;
                                        f2 = f;
                                        f3 = atan2;
                                        break;
                                    }
                                }
                                if (z6 && z3) {
                                    xe9Var2.b(1);
                                    xe9Var2.a(new PointF((float) hl8Var2.a, (float) hl8Var2.b), f2, f3, min, -1);
                                }
                                xe9Var2.g = d4 - d5;
                                size2 = i6;
                                i4 = i5;
                                i3 = i7;
                                f7 = f10;
                                hl8VarArr3 = hl8VarArr5;
                            }
                        }
                        float f13 = f7;
                        int i9 = i3;
                        p58Var.a = xe9Var2.g;
                        rectF = new RectF(f13, f13, f13, f13);
                        int i10 = xe9Var2.h;
                        if (i10 <= 0) {
                            i = 0;
                        } else {
                            int i11 = i10 - 1;
                            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                            allocateDirect.order(ByteOrder.nativeOrder());
                            FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                            asFloatBuffer.position(0);
                            ByteBuffer byteBuffer2 = xe9Var2.j;
                            if (byteBuffer2 != null && xe9Var2.i > 0) {
                                byteBuffer2.position(0);
                            }
                            int i12 = 0;
                            for (int i13 = 0; i13 < i10; i13++) {
                                float f14 = xe9Var2.j.getFloat();
                                float f15 = xe9Var2.j.getFloat();
                                float f16 = xe9Var2.j.getFloat();
                                float f17 = xe9Var2.j.getFloat();
                                float f18 = xe9Var2.j.getFloat();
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
            fc9 fc9Var = this.a;
            if (fc9Var != null) {
                fc9Var.f0();
            }
            RectF rectF3 = this.h;
            if (rectF3 != null) {
                rectF3.union(rectF);
            } else {
                this.h = rectF;
            }
        }
    }

    public final px m(RectF rectF, boolean z) {
        if (rectF == null || !rectF.setIntersect(rectF, f())) {
            return null;
        }
        Object obj = this.a.b;
        px pxVar = new px((ByteBuffer) h(rectF, true, z, false).c, z ? 1 : 0, rectF);
        ((ff9) this.a.b).b.b(UUID.randomUUID(), new q18(this, pxVar, (byte) 1));
        return pxVar;
    }

    public final void n(int r19, defpackage.p58 r20, float r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s18.n(int, p58, float):void");
    }

    public final void o(int i, int i2, nha nhaVar, float f) {
        jha jhaVar;
        int currentColor;
        int i3;
        if (nhaVar != null) {
            h11 h11Var = this.i;
            g11 g11Var = nhaVar.a;
            if (g11Var != null && i == this.q) {
                h11Var = g11Var;
            }
            if (h11Var != null && this.f != null && (jhaVar = (jha) this.r.get(h11Var.h(0))) != null) {
                GLES20.glUseProgram(jhaVar.a);
                GLES20.glUniformMatrix4fv(jhaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
                GLES20.glUniform1i(jhaVar.d("texture"), 0);
                GLES20.glUniform1i(jhaVar.d("mask"), 1);
                jha.a(jhaVar.d("color"), yn2.o(this.f.getCurrentColor(), (int) (Color.alpha(currentColor) * f)));
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, i);
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, i2);
                if (h11Var instanceof g11) {
                    GLES20.glUniform1i(jhaVar.d("type"), ((g11) h11Var).n());
                    int d = jhaVar.d("resolution");
                    mra mraVar = this.g;
                    GLES20.glUniform2f(d, mraVar.a, mraVar.b);
                    GLES20.glUniform2f(jhaVar.d("center"), nhaVar.b, nhaVar.c);
                    GLES20.glUniform2f(jhaVar.d("radius"), nhaVar.d, nhaVar.e);
                    GLES20.glUniform1f(jhaVar.d("thickness"), nhaVar.f);
                    GLES20.glUniform1f(jhaVar.d("rounding"), nhaVar.g);
                    GLES20.glUniform2f(jhaVar.d("middle"), nhaVar.i, nhaVar.j);
                    GLES20.glUniform1f(jhaVar.d("rotation"), nhaVar.h);
                    GLES20.glUniform1i(jhaVar.d("fill"), nhaVar.l ? 1 : 0);
                    GLES20.glUniform1f(jhaVar.d("arrowTriangleLength"), nhaVar.k);
                    GLES20.glUniform1i(jhaVar.d("composite"), 0);
                    int d2 = jhaVar.d("clear");
                    if (nhaVar == this.d) {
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
                c8f.a();
            }
        }
    }

    public final void p(px pxVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        fc9 fc9Var;
        yrb yrbVar;
        if (pxVar != null) {
            try {
                byte[] bArr = new byte[1024];
                byte[] bArr2 = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream((File) pxVar.d);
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
                zd4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (pxVar.b && (yrbVar = this.D) != null) {
                j = yrbVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) pxVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) pxVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (fc9Var = this.a) != null) {
                fc9Var.f0();
            }
            if (z && (file = (File) pxVar.d) != null) {
                file.delete();
                pxVar.d = null;
            }
        }
    }

    public final void q(h11 h11Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = h11Var;
        if ((h11Var instanceof b11) && (bitmap = this.A) != null && this.F == null) {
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
            ff9 ff9Var = this.f;
            if (ff9Var != null && (c = ff9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            yrb yrbVar = this.z;
            if (yrbVar != null) {
                yrbVar.a(false);
            }
            this.z = new yrb(this.C);
        }
    }
}
