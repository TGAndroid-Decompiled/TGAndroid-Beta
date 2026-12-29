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
public final class a88 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public xke D;
    public boolean E;
    public final tn0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public v87 a;
    public ub8 b;
    public vma c;
    public vma d;
    public mk9 f;
    public final owa g;
    public RectF h;
    public o21 i;
    public xke k;
    public xke l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public Map r;
    public int s;
    public final ByteBuffer u;
    public boolean v;
    public cz w;
    public final float[] x;
    public float[] y;
    public xke z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final ek9 e = new Object();

    public a88(owa owaVar, Bitmap bitmap, int i, tn0 tn0Var) {
        this.F = tn0Var;
        this.g = owaVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) owaVar.a) * ((int) owaVar.b)) << 2);
        this.x = vph.b(owaVar.a, owaVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(owaVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(owaVar.b);
        this.m.putFloat(owaVar.a);
        this.m.putFloat(owaVar.b);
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
        xke xkeVar = this.k;
        if (xkeVar != null) {
            xkeVar.a(z);
        }
        xke xkeVar2 = this.D;
        if (xkeVar2 != null) {
            xkeVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (xke xkeVar3 : hashMap.values()) {
            if (xkeVar3 != null) {
                xkeVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        xke xkeVar4 = this.z;
        if (xkeVar4 != null) {
            xkeVar4.a(true);
        }
        xke xkeVar5 = this.l;
        if (xkeVar5 != null) {
            xkeVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (qma qmaVar : map.values()) {
                if (qmaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    qmaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        j5i.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            owa owaVar = this.g;
            GLES20.glViewport(0, 0, (int) owaVar.a, (int) owaVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
        }
        GLES20.glBindFramebuffer(36160, 0);
        v87 v87Var = this.a;
        if (v87Var != null) {
            v87Var.b0();
        }
        ek9 ek9Var = this.e;
        ek9Var.h = 0;
        ek9Var.g = 0.0d;
        ByteBuffer byteBuffer = ek9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(ub8 ub8Var, int i, boolean z, qw5 qw5Var) {
        if (this.r != null && this.i != null) {
            this.f.f(new nn3(this, ub8Var, i, z, qw5Var));
        }
    }

    public final defpackage.cz d(defpackage.ub8 r27, int r28, android.graphics.RectF r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a88.d(ub8, int, android.graphics.RectF):cz");
    }

    public final cz e(vma vmaVar, int i, RectF rectF) {
        boolean z;
        o21 o21Var = vmaVar.a;
        if (o21Var == null) {
            o21Var = this.i;
        }
        if (this.F != null && (o21Var instanceof i21)) {
            z = true;
        } else {
            z = false;
        }
        cz m = m(rectF, z);
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        owa owaVar = this.g;
        GLES20.glViewport(0, 0, (int) owaVar.a, (int) owaVar.b);
        qma qmaVar = (qma) this.r.get(o21Var.h(1));
        if (qmaVar == null) {
            return null;
        }
        GLES20.glUseProgram(qmaVar.a);
        GLES20.glUniformMatrix4fv(qmaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(qmaVar.d("texture"), 0);
        GLES20.glUniform1i(qmaVar.d("mask"), 1);
        qma.a(qmaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((o21Var instanceof i21) && this.z != null) {
            GLES20.glUniform1i(qmaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (o21Var instanceof n21) {
            GLES20.glUniform1i(qmaVar.d("type"), vmaVar.a.n());
            GLES20.glUniform2f(qmaVar.d("resolution"), owaVar.a, owaVar.b);
            GLES20.glUniform2f(qmaVar.d("center"), vmaVar.b, vmaVar.c);
            GLES20.glUniform2f(qmaVar.d("radius"), vmaVar.d, vmaVar.e);
            GLES20.glUniform1f(qmaVar.d("thickness"), vmaVar.f);
            GLES20.glUniform1f(qmaVar.d("rounding"), vmaVar.g);
            GLES20.glUniform2f(qmaVar.d("middle"), vmaVar.i, vmaVar.j);
            GLES20.glUniform1f(qmaVar.d("rotation"), vmaVar.h);
            GLES20.glUniform1i(qmaVar.d("fill"), vmaVar.l ? 1 : 0);
            GLES20.glUniform1f(qmaVar.d("arrowTriangleLength"), vmaVar.k);
            GLES20.glUniform1i(qmaVar.d("composite"), 1);
            GLES20.glUniform1i(qmaVar.d("clear"), 0);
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
        v87 v87Var = this.a;
        if (v87Var != null && this.s <= 0) {
            v87Var.b0();
        }
        this.s--;
        ek9 ek9Var = this.e;
        ek9Var.h = 0;
        ek9Var.g = 0.0d;
        ByteBuffer byteBuffer = ek9Var.j;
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
        owa owaVar = this.g;
        return new RectF(0.0f, 0.0f, owaVar.a, owaVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i == 0) {
            int b = xke.b(this.g);
            this.p = b;
            return b;
        }
        return i;
    }

    public final ey3 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        String str;
        int j;
        xke xkeVar;
        ey3 ey3Var;
        qma qmaVar;
        int i;
        int j2;
        xke xkeVar2;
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
        owa owaVar = this.g;
        GLES20.glViewport(0, 0, (int) owaVar.a, (int) owaVar.b);
        Map map = this.r;
        if (map != null) {
            if (z) {
                str = "nonPremultipliedBlit";
            } else if (this.G) {
                str = "maskingBlit";
            } else {
                str = "blit";
            }
            qma qmaVar2 = (qma) map.get(str);
            if (qmaVar2 != null) {
                GLES20.glUseProgram(qmaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i2, -i3);
                float[] c = vph.c(this.x, vph.a(matrix));
                GLES20.glUniformMatrix4fv(qmaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (!z && this.G) {
                    GLES20.glUniform1i(qmaVar2.d("texture"), 1);
                    GLES20.glUniform1i(qmaVar2.d("mask"), 0);
                    GLES20.glUniform1f(qmaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (xkeVar2 = this.D) != null) {
                        j2 = xkeVar2.c();
                    } else {
                        j2 = j();
                    }
                    GLES20.glBindTexture(3553, j2);
                    GLES20.glActiveTexture(33985);
                    GLES20.glBindTexture(3553, this.l.c());
                } else {
                    GLES20.glUniform1i(qmaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (xkeVar = this.D) != null) {
                        j = xkeVar.c();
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
                if (z3 && !z2 && (qmaVar = (qma) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(qmaVar.a);
                    GLES20.glUniformMatrix4fv(qmaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(qmaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(qmaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(qmaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    yn0 yn0Var = this.F.m;
                    if (yn0Var != null) {
                        i = yn0Var.s[2];
                    } else {
                        i = -1;
                    }
                    GLES20.glBindTexture(3553, i);
                    GLES20.glUniform1f(qmaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(qmaVar.d("mask"), 2);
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
                    ey3Var = new ey3((Object) null, this.u, (byte) 22);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    ey3Var = new ey3(createBitmap, (Object) null, (byte) 22);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i4;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i5;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return ey3Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            j5i.a();
        }
        return this.o;
    }

    public final int j() {
        xke xkeVar = this.k;
        if (xkeVar != null) {
            return xkeVar.c();
        }
        return 0;
    }

    public final void k(vma vmaVar) {
        if (vmaVar == null) {
            return;
        }
        this.f.f(new w78(this, vmaVar, (byte) 0));
    }

    public final void l(ub8 ub8Var, boolean z, boolean z2) {
        int i;
        int i2;
        float a;
        int size;
        double d;
        zq8[] zq8VarArr;
        double d2;
        double d3;
        float atan2;
        zq8 zq8Var;
        float f;
        double d4;
        boolean z3;
        zq8 zq8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        float f5;
        char c;
        char c2;
        float f6;
        this.b = ub8Var;
        if (ub8Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            j5i.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                owa owaVar = this.g;
                GLES20.glViewport(0, 0, (int) owaVar.a, (int) owaVar.b);
                float f7 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                }
                Map map = this.r;
                if (map != null) {
                    o21 o21Var = ub8Var.e;
                    int i3 = 2;
                    qma qmaVar = (qma) map.get(o21Var.h(2));
                    if (qmaVar == null) {
                        return;
                    }
                    GLES20.glUseProgram(qmaVar.a);
                    xke xkeVar = (xke) this.j.get(Integer.valueOf(o21Var.k()));
                    if (xkeVar == null) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inScaled = false;
                        xkeVar = new xke(BitmapFactory.decodeResource(a.b.getResources(), o21Var.k(), options));
                        this.j.put(Integer.valueOf(o21Var.k()), xkeVar);
                    }
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, xkeVar.c());
                    GLES20.glUniformMatrix4fv(qmaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                    GLES20.glUniform1i(qmaVar.d("texture"), 0);
                    ek9 ek9Var = this.e;
                    if (!z2) {
                        ek9Var.f = this.f.getScaleX();
                    } else {
                        ek9Var.f = 1.0f;
                    }
                    ek9 ek9Var2 = this.e;
                    ek9Var2.a = ub8Var.d;
                    ek9Var2.b = ub8Var.e.j();
                    if (z2) {
                        a = 1.0f;
                    } else {
                        a = ub8Var.e.a();
                    }
                    ek9Var2.c = a;
                    ub8Var.e.getClass();
                    ek9Var2.d = 0.0f;
                    ek9Var2.e = ub8Var.e.g();
                    Vector vector = ub8Var.b;
                    if (vector == null) {
                        size = 0;
                    } else {
                        size = vector.size();
                    }
                    if (size == 0) {
                        i = 0;
                    } else {
                        Vector vector2 = ub8Var.b;
                        if (size == 1) {
                            zq8[] zq8VarArr2 = new zq8[vector2.size()];
                            vector2.toArray(zq8VarArr2);
                            zq8 zq8Var3 = zq8VarArr2[0];
                            float f8 = ((ek9Var2.a * ek9Var2.e) * 1.0f) / ek9Var2.f;
                            zq8Var3.getClass();
                            PointF pointF = new PointF((float) zq8Var3.a, (float) zq8Var3.b);
                            if (Math.abs(ek9Var2.d) > 0.0f) {
                                f6 = ek9Var2.d;
                            } else {
                                f6 = 0.0f;
                            }
                            float f9 = ek9Var2.c;
                            ek9Var2.c();
                            ek9Var2.b(1);
                            ek9Var2.a(pointF, f8, f6, f9, 0);
                        } else {
                            int size2 = vector2.size();
                            zq8[] zq8VarArr3 = new zq8[size2];
                            vector2.toArray(zq8VarArr3);
                            ek9Var2.c();
                            int i4 = 0;
                            while (i4 < size2 - 1) {
                                zq8 zq8Var4 = zq8VarArr3[i4];
                                int i5 = i4 + 1;
                                zq8 zq8Var5 = zq8VarArr3[i5];
                                double a2 = zq8Var4.a(zq8Var5);
                                int i6 = size2;
                                double d6 = zq8Var5.a - zq8Var4.a;
                                int i7 = i3;
                                double d7 = zq8Var5.b - zq8Var4.b;
                                double d8 = zq8Var5.c;
                                float f10 = f7;
                                double d9 = d8 - zq8Var4.c;
                                zq8 zq8Var6 = new zq8(1.0d, 1.0d, 0.0d);
                                if (Math.abs(ek9Var2.d) > f10) {
                                    zq8[] zq8VarArr4 = zq8VarArr3;
                                    atan2 = ek9Var2.d;
                                    zq8VarArr = zq8VarArr4;
                                    d = d9;
                                    d2 = d6;
                                    d3 = d8;
                                } else {
                                    d = d9;
                                    zq8VarArr = zq8VarArr3;
                                    d2 = d6;
                                    d3 = d8;
                                    atan2 = (float) Math.atan2(d7, d2);
                                }
                                double d10 = d2;
                                float f11 = (float) ((((ek9Var2.a * d3) * ek9Var2.e) * 1.0d) / ek9Var2.f);
                                double max = Math.max(1.0f, ek9Var2.b * f11);
                                if (a2 > 0.0d) {
                                    double d11 = 1.0d / a2;
                                    zq8Var = new zq8(d10 * d11, d7 * d11, d * d11);
                                } else {
                                    zq8Var = zq8Var6;
                                }
                                float min = Math.min(1.0f, ek9Var2.c * 1.15f);
                                boolean z4 = zq8Var4.d;
                                boolean z5 = zq8Var5.d;
                                zq8[] zq8VarArr5 = zq8VarArr;
                                int i8 = ek9Var2.h;
                                ek9Var2.b((int) Math.ceil((a2 - ek9Var2.g) / max));
                                ByteBuffer byteBuffer = ek9Var2.j;
                                if (byteBuffer != null && i8 >= 0) {
                                    f = f11;
                                    if (i8 < ek9Var2.i) {
                                        byteBuffer.position(i8 * 20);
                                    }
                                } else {
                                    f = f11;
                                }
                                double d12 = ek9Var2.g;
                                zq8 zq8Var7 = new zq8(zq8Var4.a + (zq8Var.a * d12), zq8Var4.b + (zq8Var.b * d12), zq8Var4.c + (zq8Var.c * d12));
                                double d13 = d12;
                                zq8 zq8Var8 = zq8Var7;
                                boolean z6 = true;
                                while (true) {
                                    if (d13 <= a2) {
                                        if (z4) {
                                            f4 = min;
                                        } else {
                                            f4 = ek9Var2.c;
                                        }
                                        d4 = d13;
                                        z3 = z5;
                                        zq8Var2 = zq8Var5;
                                        f2 = f;
                                        double d14 = a2;
                                        float f12 = f4;
                                        f3 = atan2;
                                        zq8 zq8Var9 = zq8Var8;
                                        boolean a3 = ek9Var2.a(new PointF((float) zq8Var8.a, (float) zq8Var8.b), f2, f3, f12, -1);
                                        d5 = d14;
                                        if (!a3) {
                                            z6 = a3;
                                            break;
                                        }
                                        zq8 zq8Var10 = new zq8(zq8Var9.a + (zq8Var.a * max), zq8Var9.b + (zq8Var.b * max), zq8Var9.c + (zq8Var.c * max));
                                        z6 = a3;
                                        f = f2;
                                        atan2 = f3;
                                        z5 = z3;
                                        a2 = d5;
                                        zq8Var8 = zq8Var10;
                                        zq8Var5 = zq8Var2;
                                        d13 = d4 + max;
                                        z4 = false;
                                    } else {
                                        d4 = d13;
                                        z3 = z5;
                                        zq8Var2 = zq8Var5;
                                        d5 = a2;
                                        f2 = f;
                                        f3 = atan2;
                                        break;
                                    }
                                }
                                if (z6 && z3) {
                                    ek9Var2.b(1);
                                    ek9Var2.a(new PointF((float) zq8Var2.a, (float) zq8Var2.b), f2, f3, min, -1);
                                }
                                ek9Var2.g = d4 - d5;
                                size2 = i6;
                                i4 = i5;
                                i3 = i7;
                                f7 = f10;
                                zq8VarArr3 = zq8VarArr5;
                            }
                        }
                        float f13 = f7;
                        int i9 = i3;
                        ub8Var.a = ek9Var2.g;
                        rectF = new RectF(f13, f13, f13, f13);
                        int i10 = ek9Var2.h;
                        if (i10 <= 0) {
                            i = 0;
                        } else {
                            int i11 = i10 - 1;
                            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                            allocateDirect.order(ByteOrder.nativeOrder());
                            FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                            asFloatBuffer.position(0);
                            ByteBuffer byteBuffer2 = ek9Var2.j;
                            if (byteBuffer2 != null && ek9Var2.i > 0) {
                                byteBuffer2.position(0);
                            }
                            int i12 = 0;
                            for (int i13 = 0; i13 < i10; i13++) {
                                float f14 = ek9Var2.j.getFloat();
                                float f15 = ek9Var2.j.getFloat();
                                float f16 = ek9Var2.j.getFloat();
                                float f17 = ek9Var2.j.getFloat();
                                float f18 = ek9Var2.j.getFloat();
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
            v87 v87Var = this.a;
            if (v87Var != null) {
                v87Var.b0();
            }
            RectF rectF3 = this.h;
            if (rectF3 != null) {
                rectF3.union(rectF);
            } else {
                this.h = rectF;
            }
        }
    }

    public final cz m(RectF rectF, boolean z) {
        if (rectF == null || !rectF.setIntersect(rectF, f())) {
            return null;
        }
        Object obj = this.a.b;
        cz czVar = new cz((ByteBuffer) h(rectF, true, z, false).c, z ? 1 : 0, rectF);
        ((mk9) this.a.b).b.b(UUID.randomUUID(), new y78(this, czVar, (byte) 1));
        return czVar;
    }

    public final void n(int r19, defpackage.ub8 r20, float r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a88.n(int, ub8, float):void");
    }

    public final void o(int i, int i2, vma vmaVar, float f) {
        qma qmaVar;
        int currentColor;
        int i3;
        if (vmaVar != null) {
            o21 o21Var = this.i;
            n21 n21Var = vmaVar.a;
            if (n21Var != null && i == this.q) {
                o21Var = n21Var;
            }
            if (o21Var != null && this.f != null && (qmaVar = (qma) this.r.get(o21Var.h(0))) != null) {
                GLES20.glUseProgram(qmaVar.a);
                GLES20.glUniformMatrix4fv(qmaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
                GLES20.glUniform1i(qmaVar.d("texture"), 0);
                GLES20.glUniform1i(qmaVar.d("mask"), 1);
                qma.a(qmaVar.d("color"), so2.p(this.f.getCurrentColor(), (int) (Color.alpha(currentColor) * f)));
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, i);
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, i2);
                if (o21Var instanceof n21) {
                    GLES20.glUniform1i(qmaVar.d("type"), ((n21) o21Var).n());
                    int d = qmaVar.d("resolution");
                    owa owaVar = this.g;
                    GLES20.glUniform2f(d, owaVar.a, owaVar.b);
                    GLES20.glUniform2f(qmaVar.d("center"), vmaVar.b, vmaVar.c);
                    GLES20.glUniform2f(qmaVar.d("radius"), vmaVar.d, vmaVar.e);
                    GLES20.glUniform1f(qmaVar.d("thickness"), vmaVar.f);
                    GLES20.glUniform1f(qmaVar.d("rounding"), vmaVar.g);
                    GLES20.glUniform2f(qmaVar.d("middle"), vmaVar.i, vmaVar.j);
                    GLES20.glUniform1f(qmaVar.d("rotation"), vmaVar.h);
                    GLES20.glUniform1i(qmaVar.d("fill"), vmaVar.l ? 1 : 0);
                    GLES20.glUniform1f(qmaVar.d("arrowTriangleLength"), vmaVar.k);
                    GLES20.glUniform1i(qmaVar.d("composite"), 0);
                    int d2 = qmaVar.d("clear");
                    if (vmaVar == this.d) {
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
                j5i.a();
            }
        }
    }

    public final void p(cz czVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        v87 v87Var;
        xke xkeVar;
        if (czVar != null) {
            try {
                byte[] bArr = new byte[1024];
                byte[] bArr2 = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream((File) czVar.d);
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
                ug4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (czVar.b && (xkeVar = this.D) != null) {
                j = xkeVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) czVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) czVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (v87Var = this.a) != null) {
                v87Var.b0();
            }
            if (z && (file = (File) czVar.d) != null) {
                file.delete();
                czVar.d = null;
            }
        }
    }

    public final void q(o21 o21Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = o21Var;
        if ((o21Var instanceof i21) && (bitmap = this.A) != null && this.F == null) {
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
            mk9 mk9Var = this.f;
            if (mk9Var != null && (c = mk9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            xke xkeVar = this.z;
            if (xkeVar != null) {
                xkeVar.a(false);
            }
            this.z = new xke(this.C);
        }
    }
}
