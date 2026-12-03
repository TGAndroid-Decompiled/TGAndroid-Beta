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
public final class l28 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public vsb D;
    public boolean E;
    public final qm0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public xt8 a;
    public i68 b;
    public gia c;
    public gia d;
    public yf9 f;
    public final fsa g;
    public RectF h;
    public t11 i;
    public vsb k;
    public vsb l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public Map r;
    public int s;
    public final ByteBuffer u;
    public boolean v;
    public dy w;
    public final float[] x;
    public float[] y;
    public vsb z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final qf9 e = new Object();

    public l28(fsa fsaVar, Bitmap bitmap, int i, qm0 qm0Var) {
        this.F = qm0Var;
        this.g = fsaVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) fsaVar.a) * ((int) fsaVar.b)) << 2);
        this.x = eue.b(fsaVar.a, fsaVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(fsaVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(fsaVar.b);
        this.m.putFloat(fsaVar.a);
        this.m.putFloat(fsaVar.b);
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
        vsb vsbVar = this.k;
        if (vsbVar != null) {
            vsbVar.a(z);
        }
        vsb vsbVar2 = this.D;
        if (vsbVar2 != null) {
            vsbVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (vsb vsbVar3 : hashMap.values()) {
            if (vsbVar3 != null) {
                vsbVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        vsb vsbVar4 = this.z;
        if (vsbVar4 != null) {
            vsbVar4.a(true);
        }
        vsb vsbVar5 = this.l;
        if (vsbVar5 != null) {
            vsbVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (bia biaVar : map.values()) {
                if (biaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    biaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        f9f.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            fsa fsaVar = this.g;
            GLES20.glViewport(0, 0, (int) fsaVar.a, (int) fsaVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
        }
        GLES20.glBindFramebuffer(36160, 0);
        xt8 xt8Var = this.a;
        if (xt8Var != null) {
            xt8Var.Z();
        }
        qf9 qf9Var = this.e;
        qf9Var.h = 0;
        qf9Var.g = 0.0d;
        ByteBuffer byteBuffer = qf9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(i68 i68Var, int i, boolean z, rt5 rt5Var) {
        if (this.r != null && this.i != null) {
            this.f.f(new dm3(this, i68Var, i, z, rt5Var));
        }
    }

    public final defpackage.dy d(defpackage.i68 r27, int r28, android.graphics.RectF r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l28.d(i68, int, android.graphics.RectF):dy");
    }

    public final dy e(gia giaVar, int i, RectF rectF) {
        boolean z;
        t11 t11Var = giaVar.a;
        if (t11Var == null) {
            t11Var = this.i;
        }
        if (this.F != null && (t11Var instanceof n11)) {
            z = true;
        } else {
            z = false;
        }
        dy m = m(rectF, z);
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        fsa fsaVar = this.g;
        GLES20.glViewport(0, 0, (int) fsaVar.a, (int) fsaVar.b);
        bia biaVar = (bia) this.r.get(t11Var.h(1));
        if (biaVar == null) {
            return null;
        }
        GLES20.glUseProgram(biaVar.a);
        GLES20.glUniformMatrix4fv(biaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(biaVar.d("texture"), 0);
        GLES20.glUniform1i(biaVar.d("mask"), 1);
        bia.a(biaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((t11Var instanceof n11) && this.z != null) {
            GLES20.glUniform1i(biaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (t11Var instanceof s11) {
            GLES20.glUniform1i(biaVar.d("type"), giaVar.a.n());
            GLES20.glUniform2f(biaVar.d("resolution"), fsaVar.a, fsaVar.b);
            GLES20.glUniform2f(biaVar.d("center"), giaVar.b, giaVar.c);
            GLES20.glUniform2f(biaVar.d("radius"), giaVar.d, giaVar.e);
            GLES20.glUniform1f(biaVar.d("thickness"), giaVar.f);
            GLES20.glUniform1f(biaVar.d("rounding"), giaVar.g);
            GLES20.glUniform2f(biaVar.d("middle"), giaVar.i, giaVar.j);
            GLES20.glUniform1f(biaVar.d("rotation"), giaVar.h);
            GLES20.glUniform1i(biaVar.d("fill"), giaVar.l ? 1 : 0);
            GLES20.glUniform1f(biaVar.d("arrowTriangleLength"), giaVar.k);
            GLES20.glUniform1i(biaVar.d("composite"), 1);
            GLES20.glUniform1i(biaVar.d("clear"), 0);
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
        xt8 xt8Var = this.a;
        if (xt8Var != null && this.s <= 0) {
            xt8Var.Z();
        }
        this.s--;
        qf9 qf9Var = this.e;
        qf9Var.h = 0;
        qf9Var.g = 0.0d;
        ByteBuffer byteBuffer = qf9Var.j;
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
        fsa fsaVar = this.g;
        return new RectF(0.0f, 0.0f, fsaVar.a, fsaVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i == 0) {
            int b = vsb.b(this.g);
            this.p = b;
            return b;
        }
        return i;
    }

    public final dm4 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        String str;
        int j;
        vsb vsbVar;
        dm4 dm4Var;
        bia biaVar;
        int i;
        int j2;
        vsb vsbVar2;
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
        fsa fsaVar = this.g;
        GLES20.glViewport(0, 0, (int) fsaVar.a, (int) fsaVar.b);
        Map map = this.r;
        if (map != null) {
            if (z) {
                str = "nonPremultipliedBlit";
            } else if (this.G) {
                str = "maskingBlit";
            } else {
                str = "blit";
            }
            bia biaVar2 = (bia) map.get(str);
            if (biaVar2 != null) {
                GLES20.glUseProgram(biaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i2, -i3);
                float[] c = eue.c(this.x, eue.a(matrix));
                GLES20.glUniformMatrix4fv(biaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (!z && this.G) {
                    GLES20.glUniform1i(biaVar2.d("texture"), 1);
                    GLES20.glUniform1i(biaVar2.d("mask"), 0);
                    GLES20.glUniform1f(biaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (vsbVar2 = this.D) != null) {
                        j2 = vsbVar2.c();
                    } else {
                        j2 = j();
                    }
                    GLES20.glBindTexture(3553, j2);
                    GLES20.glActiveTexture(33985);
                    GLES20.glBindTexture(3553, this.l.c());
                } else {
                    GLES20.glUniform1i(biaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (vsbVar = this.D) != null) {
                        j = vsbVar.c();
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
                if (z3 && !z2 && (biaVar = (bia) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(biaVar.a);
                    GLES20.glUniformMatrix4fv(biaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(biaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(biaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(biaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    vm0 vm0Var = this.F.m;
                    if (vm0Var != null) {
                        i = vm0Var.s[2];
                    } else {
                        i = -1;
                    }
                    GLES20.glBindTexture(3553, i);
                    GLES20.glUniform1f(biaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(biaVar.d("mask"), 2);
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
                    dm4Var = new dm4(null, this.u, (byte) 14);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    dm4Var = new dm4(createBitmap, null, (byte) 14);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i4;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i5;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return dm4Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            f9f.a();
        }
        return this.o;
    }

    public final int j() {
        vsb vsbVar = this.k;
        if (vsbVar != null) {
            return vsbVar.c();
        }
        return 0;
    }

    public final void k(gia giaVar) {
        if (giaVar == null) {
            return;
        }
        this.f.f(new h28(this, giaVar, (byte) 0));
    }

    public final void l(i68 i68Var, boolean z, boolean z2) {
        int i;
        int i2;
        float a;
        int size;
        double d;
        am8[] am8VarArr;
        double d2;
        double d3;
        float atan2;
        am8 am8Var;
        float f;
        double d4;
        boolean z3;
        am8 am8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        float f5;
        char c;
        char c2;
        float f6;
        this.b = i68Var;
        if (i68Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            f9f.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                fsa fsaVar = this.g;
                GLES20.glViewport(0, 0, (int) fsaVar.a, (int) fsaVar.b);
                float f7 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                }
                Map map = this.r;
                if (map != null) {
                    t11 t11Var = i68Var.e;
                    int i3 = 2;
                    bia biaVar = (bia) map.get(t11Var.h(2));
                    if (biaVar == null) {
                        return;
                    }
                    GLES20.glUseProgram(biaVar.a);
                    vsb vsbVar = (vsb) this.j.get(Integer.valueOf(t11Var.k()));
                    if (vsbVar == null) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inScaled = false;
                        vsbVar = new vsb(BitmapFactory.decodeResource(a.b.getResources(), t11Var.k(), options));
                        this.j.put(Integer.valueOf(t11Var.k()), vsbVar);
                    }
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, vsbVar.c());
                    GLES20.glUniformMatrix4fv(biaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                    GLES20.glUniform1i(biaVar.d("texture"), 0);
                    qf9 qf9Var = this.e;
                    if (!z2) {
                        qf9Var.f = this.f.getScaleX();
                    } else {
                        qf9Var.f = 1.0f;
                    }
                    qf9 qf9Var2 = this.e;
                    qf9Var2.a = i68Var.d;
                    qf9Var2.b = i68Var.e.j();
                    if (z2) {
                        a = 1.0f;
                    } else {
                        a = i68Var.e.a();
                    }
                    qf9Var2.c = a;
                    i68Var.e.getClass();
                    qf9Var2.d = 0.0f;
                    qf9Var2.e = i68Var.e.g();
                    Vector vector = i68Var.b;
                    if (vector == null) {
                        size = 0;
                    } else {
                        size = vector.size();
                    }
                    if (size == 0) {
                        i = 0;
                    } else {
                        Vector vector2 = i68Var.b;
                        if (size == 1) {
                            am8[] am8VarArr2 = new am8[vector2.size()];
                            vector2.toArray(am8VarArr2);
                            am8 am8Var3 = am8VarArr2[0];
                            float f8 = ((qf9Var2.a * qf9Var2.e) * 1.0f) / qf9Var2.f;
                            am8Var3.getClass();
                            PointF pointF = new PointF((float) am8Var3.a, (float) am8Var3.b);
                            if (Math.abs(qf9Var2.d) > 0.0f) {
                                f6 = qf9Var2.d;
                            } else {
                                f6 = 0.0f;
                            }
                            float f9 = qf9Var2.c;
                            qf9Var2.c();
                            qf9Var2.b(1);
                            qf9Var2.a(pointF, f8, f6, f9, 0);
                        } else {
                            int size2 = vector2.size();
                            am8[] am8VarArr3 = new am8[size2];
                            vector2.toArray(am8VarArr3);
                            qf9Var2.c();
                            int i4 = 0;
                            while (i4 < size2 - 1) {
                                am8 am8Var4 = am8VarArr3[i4];
                                int i5 = i4 + 1;
                                am8 am8Var5 = am8VarArr3[i5];
                                double a2 = am8Var4.a(am8Var5);
                                int i6 = size2;
                                double d6 = am8Var5.a - am8Var4.a;
                                int i7 = i3;
                                double d7 = am8Var5.b - am8Var4.b;
                                double d8 = am8Var5.c;
                                float f10 = f7;
                                double d9 = d8 - am8Var4.c;
                                am8 am8Var6 = new am8(1.0d, 1.0d, 0.0d);
                                if (Math.abs(qf9Var2.d) > f10) {
                                    am8[] am8VarArr4 = am8VarArr3;
                                    atan2 = qf9Var2.d;
                                    am8VarArr = am8VarArr4;
                                    d = d9;
                                    d2 = d6;
                                    d3 = d8;
                                } else {
                                    d = d9;
                                    am8VarArr = am8VarArr3;
                                    d2 = d6;
                                    d3 = d8;
                                    atan2 = (float) Math.atan2(d7, d2);
                                }
                                double d10 = d2;
                                float f11 = (float) ((((qf9Var2.a * d3) * qf9Var2.e) * 1.0d) / qf9Var2.f);
                                double max = Math.max(1.0f, qf9Var2.b * f11);
                                if (a2 > 0.0d) {
                                    double d11 = 1.0d / a2;
                                    am8Var = new am8(d10 * d11, d7 * d11, d * d11);
                                } else {
                                    am8Var = am8Var6;
                                }
                                float min = Math.min(1.0f, qf9Var2.c * 1.15f);
                                boolean z4 = am8Var4.d;
                                boolean z5 = am8Var5.d;
                                am8[] am8VarArr5 = am8VarArr;
                                int i8 = qf9Var2.h;
                                qf9Var2.b((int) Math.ceil((a2 - qf9Var2.g) / max));
                                ByteBuffer byteBuffer = qf9Var2.j;
                                if (byteBuffer != null && i8 >= 0) {
                                    f = f11;
                                    if (i8 < qf9Var2.i) {
                                        byteBuffer.position(i8 * 20);
                                    }
                                } else {
                                    f = f11;
                                }
                                double d12 = qf9Var2.g;
                                am8 am8Var7 = new am8(am8Var4.a + (am8Var.a * d12), am8Var4.b + (am8Var.b * d12), am8Var4.c + (am8Var.c * d12));
                                double d13 = d12;
                                am8 am8Var8 = am8Var7;
                                boolean z6 = true;
                                while (true) {
                                    if (d13 <= a2) {
                                        if (z4) {
                                            f4 = min;
                                        } else {
                                            f4 = qf9Var2.c;
                                        }
                                        d4 = d13;
                                        z3 = z5;
                                        am8Var2 = am8Var5;
                                        f2 = f;
                                        double d14 = a2;
                                        float f12 = f4;
                                        f3 = atan2;
                                        am8 am8Var9 = am8Var8;
                                        boolean a3 = qf9Var2.a(new PointF((float) am8Var8.a, (float) am8Var8.b), f2, f3, f12, -1);
                                        d5 = d14;
                                        if (!a3) {
                                            z6 = a3;
                                            break;
                                        }
                                        am8 am8Var10 = new am8(am8Var9.a + (am8Var.a * max), am8Var9.b + (am8Var.b * max), am8Var9.c + (am8Var.c * max));
                                        z6 = a3;
                                        f = f2;
                                        atan2 = f3;
                                        z5 = z3;
                                        a2 = d5;
                                        am8Var8 = am8Var10;
                                        am8Var5 = am8Var2;
                                        d13 = d4 + max;
                                        z4 = false;
                                    } else {
                                        d4 = d13;
                                        z3 = z5;
                                        am8Var2 = am8Var5;
                                        d5 = a2;
                                        f2 = f;
                                        f3 = atan2;
                                        break;
                                    }
                                }
                                if (z6 && z3) {
                                    qf9Var2.b(1);
                                    qf9Var2.a(new PointF((float) am8Var2.a, (float) am8Var2.b), f2, f3, min, -1);
                                }
                                qf9Var2.g = d4 - d5;
                                size2 = i6;
                                i4 = i5;
                                i3 = i7;
                                f7 = f10;
                                am8VarArr3 = am8VarArr5;
                            }
                        }
                        float f13 = f7;
                        int i9 = i3;
                        i68Var.a = qf9Var2.g;
                        rectF = new RectF(f13, f13, f13, f13);
                        int i10 = qf9Var2.h;
                        if (i10 <= 0) {
                            i = 0;
                        } else {
                            int i11 = i10 - 1;
                            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                            allocateDirect.order(ByteOrder.nativeOrder());
                            FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                            asFloatBuffer.position(0);
                            ByteBuffer byteBuffer2 = qf9Var2.j;
                            if (byteBuffer2 != null && qf9Var2.i > 0) {
                                byteBuffer2.position(0);
                            }
                            int i12 = 0;
                            for (int i13 = 0; i13 < i10; i13++) {
                                float f14 = qf9Var2.j.getFloat();
                                float f15 = qf9Var2.j.getFloat();
                                float f16 = qf9Var2.j.getFloat();
                                float f17 = qf9Var2.j.getFloat();
                                float f18 = qf9Var2.j.getFloat();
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
            xt8 xt8Var = this.a;
            if (xt8Var != null) {
                xt8Var.Z();
            }
            RectF rectF3 = this.h;
            if (rectF3 != null) {
                rectF3.union(rectF);
            } else {
                this.h = rectF;
            }
        }
    }

    public final dy m(RectF rectF, boolean z) {
        if (rectF == null || !rectF.setIntersect(rectF, f())) {
            return null;
        }
        Object obj = this.a.b;
        dy dyVar = new dy((ByteBuffer) h(rectF, true, z, false).c, z ? 1 : 0, rectF);
        ((yf9) this.a.b).b.b(UUID.randomUUID(), new j28(this, dyVar, (byte) 1));
        return dyVar;
    }

    public final void n(int r19, defpackage.i68 r20, float r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l28.n(int, i68, float):void");
    }

    public final void o(int i, int i2, gia giaVar, float f) {
        bia biaVar;
        int currentColor;
        int i3;
        if (giaVar != null) {
            t11 t11Var = this.i;
            s11 s11Var = giaVar.a;
            if (s11Var != null && i == this.q) {
                t11Var = s11Var;
            }
            if (t11Var != null && this.f != null && (biaVar = (bia) this.r.get(t11Var.h(0))) != null) {
                GLES20.glUseProgram(biaVar.a);
                GLES20.glUniformMatrix4fv(biaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
                GLES20.glUniform1i(biaVar.d("texture"), 0);
                GLES20.glUniform1i(biaVar.d("mask"), 1);
                bia.a(biaVar.d("color"), lo2.o(this.f.getCurrentColor(), (int) (Color.alpha(currentColor) * f)));
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, i);
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, i2);
                if (t11Var instanceof s11) {
                    GLES20.glUniform1i(biaVar.d("type"), ((s11) t11Var).n());
                    int d = biaVar.d("resolution");
                    fsa fsaVar = this.g;
                    GLES20.glUniform2f(d, fsaVar.a, fsaVar.b);
                    GLES20.glUniform2f(biaVar.d("center"), giaVar.b, giaVar.c);
                    GLES20.glUniform2f(biaVar.d("radius"), giaVar.d, giaVar.e);
                    GLES20.glUniform1f(biaVar.d("thickness"), giaVar.f);
                    GLES20.glUniform1f(biaVar.d("rounding"), giaVar.g);
                    GLES20.glUniform2f(biaVar.d("middle"), giaVar.i, giaVar.j);
                    GLES20.glUniform1f(biaVar.d("rotation"), giaVar.h);
                    GLES20.glUniform1i(biaVar.d("fill"), giaVar.l ? 1 : 0);
                    GLES20.glUniform1f(biaVar.d("arrowTriangleLength"), giaVar.k);
                    GLES20.glUniform1i(biaVar.d("composite"), 0);
                    int d2 = biaVar.d("clear");
                    if (giaVar == this.d) {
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
                f9f.a();
            }
        }
    }

    public final void p(dy dyVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        xt8 xt8Var;
        vsb vsbVar;
        if (dyVar != null) {
            try {
                byte[] bArr = new byte[1024];
                byte[] bArr2 = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream((File) dyVar.d);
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
                ue4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (dyVar.b && (vsbVar = this.D) != null) {
                j = vsbVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) dyVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) dyVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (xt8Var = this.a) != null) {
                xt8Var.Z();
            }
            if (z && (file = (File) dyVar.d) != null) {
                file.delete();
                dyVar.d = null;
            }
        }
    }

    public final void q(t11 t11Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = t11Var;
        if ((t11Var instanceof n11) && (bitmap = this.A) != null && this.F == null) {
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
            yf9 yf9Var = this.f;
            if (yf9Var != null && (c = yf9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            vsb vsbVar = this.z;
            if (vsbVar != null) {
                vsbVar.a(false);
            }
            this.z = new vsb(this.C);
        }
    }
}
