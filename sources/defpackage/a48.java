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
public final class a48 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public qub D;
    public boolean E;
    public final wm0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public cp8 a;
    public z78 b;
    public zja c;
    public zja d;
    public ph9 f;
    public final fua g;
    public RectF h;
    public z11 i;
    public qub k;
    public qub l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public Map r;
    public int s;
    public final ByteBuffer u;
    public boolean v;
    public jy w;
    public final float[] x;
    public float[] y;
    public qub z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final hh9 e = new Object();

    public a48(fua fuaVar, Bitmap bitmap, int i, wm0 wm0Var) {
        this.F = wm0Var;
        this.g = fuaVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) fuaVar.a) * ((int) fuaVar.b)) << 2);
        this.x = zve.b(fuaVar.a, fuaVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(fuaVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(fuaVar.b);
        this.m.putFloat(fuaVar.a);
        this.m.putFloat(fuaVar.b);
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
        qub qubVar = this.k;
        if (qubVar != null) {
            qubVar.a(z);
        }
        qub qubVar2 = this.D;
        if (qubVar2 != null) {
            qubVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (qub qubVar3 : hashMap.values()) {
            if (qubVar3 != null) {
                qubVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        qub qubVar4 = this.z;
        if (qubVar4 != null) {
            qubVar4.a(true);
        }
        qub qubVar5 = this.l;
        if (qubVar5 != null) {
            qubVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (uja ujaVar : map.values()) {
                if (ujaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    ujaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        ebf.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            fua fuaVar = this.g;
            GLES20.glViewport(0, 0, (int) fuaVar.a, (int) fuaVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
        }
        GLES20.glBindFramebuffer(36160, 0);
        cp8 cp8Var = this.a;
        if (cp8Var != null) {
            cp8Var.Y();
        }
        hh9 hh9Var = this.e;
        hh9Var.h = 0;
        hh9Var.g = 0.0d;
        ByteBuffer byteBuffer = hh9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(z78 z78Var, int i, boolean z, hu5 hu5Var) {
        if (this.r != null && this.i != null) {
            this.f.f(new jm3(this, z78Var, i, z, hu5Var));
        }
    }

    public final defpackage.jy d(defpackage.z78 r27, int r28, android.graphics.RectF r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a48.d(z78, int, android.graphics.RectF):jy");
    }

    public final jy e(zja zjaVar, int i, RectF rectF) {
        boolean z;
        z11 z11Var = zjaVar.a;
        if (z11Var == null) {
            z11Var = this.i;
        }
        if (this.F != null && (z11Var instanceof t11)) {
            z = true;
        } else {
            z = false;
        }
        jy m = m(rectF, z);
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        fua fuaVar = this.g;
        GLES20.glViewport(0, 0, (int) fuaVar.a, (int) fuaVar.b);
        uja ujaVar = (uja) this.r.get(z11Var.h(1));
        if (ujaVar == null) {
            return null;
        }
        GLES20.glUseProgram(ujaVar.a);
        GLES20.glUniformMatrix4fv(ujaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(ujaVar.d("texture"), 0);
        GLES20.glUniform1i(ujaVar.d("mask"), 1);
        uja.a(ujaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((z11Var instanceof t11) && this.z != null) {
            GLES20.glUniform1i(ujaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (z11Var instanceof y11) {
            GLES20.glUniform1i(ujaVar.d("type"), zjaVar.a.n());
            GLES20.glUniform2f(ujaVar.d("resolution"), fuaVar.a, fuaVar.b);
            GLES20.glUniform2f(ujaVar.d("center"), zjaVar.b, zjaVar.c);
            GLES20.glUniform2f(ujaVar.d("radius"), zjaVar.d, zjaVar.e);
            GLES20.glUniform1f(ujaVar.d("thickness"), zjaVar.f);
            GLES20.glUniform1f(ujaVar.d("rounding"), zjaVar.g);
            GLES20.glUniform2f(ujaVar.d("middle"), zjaVar.i, zjaVar.j);
            GLES20.glUniform1f(ujaVar.d("rotation"), zjaVar.h);
            GLES20.glUniform1i(ujaVar.d("fill"), zjaVar.l ? 1 : 0);
            GLES20.glUniform1f(ujaVar.d("arrowTriangleLength"), zjaVar.k);
            GLES20.glUniform1i(ujaVar.d("composite"), 1);
            GLES20.glUniform1i(ujaVar.d("clear"), 0);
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
        cp8 cp8Var = this.a;
        if (cp8Var != null && this.s <= 0) {
            cp8Var.Y();
        }
        this.s--;
        hh9 hh9Var = this.e;
        hh9Var.h = 0;
        hh9Var.g = 0.0d;
        ByteBuffer byteBuffer = hh9Var.j;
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
        fua fuaVar = this.g;
        return new RectF(0.0f, 0.0f, fuaVar.a, fuaVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i == 0) {
            int b = qub.b(this.g);
            this.p = b;
            return b;
        }
        return i;
    }

    public final xp4 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        String str;
        int j;
        qub qubVar;
        xp4 xp4Var;
        uja ujaVar;
        int i;
        int j2;
        qub qubVar2;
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
        fua fuaVar = this.g;
        GLES20.glViewport(0, 0, (int) fuaVar.a, (int) fuaVar.b);
        Map map = this.r;
        if (map != null) {
            if (z) {
                str = "nonPremultipliedBlit";
            } else if (this.G) {
                str = "maskingBlit";
            } else {
                str = "blit";
            }
            uja ujaVar2 = (uja) map.get(str);
            if (ujaVar2 != null) {
                GLES20.glUseProgram(ujaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i2, -i3);
                float[] c = zve.c(this.x, zve.a(matrix));
                GLES20.glUniformMatrix4fv(ujaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (!z && this.G) {
                    GLES20.glUniform1i(ujaVar2.d("texture"), 1);
                    GLES20.glUniform1i(ujaVar2.d("mask"), 0);
                    GLES20.glUniform1f(ujaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (qubVar2 = this.D) != null) {
                        j2 = qubVar2.c();
                    } else {
                        j2 = j();
                    }
                    GLES20.glBindTexture(3553, j2);
                    GLES20.glActiveTexture(33985);
                    GLES20.glBindTexture(3553, this.l.c());
                } else {
                    GLES20.glUniform1i(ujaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (qubVar = this.D) != null) {
                        j = qubVar.c();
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
                if (z3 && !z2 && (ujaVar = (uja) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(ujaVar.a);
                    GLES20.glUniformMatrix4fv(ujaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(ujaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(ujaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(ujaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    bn0 bn0Var = this.F.m;
                    if (bn0Var != null) {
                        i = bn0Var.s[2];
                    } else {
                        i = -1;
                    }
                    GLES20.glBindTexture(3553, i);
                    GLES20.glUniform1f(ujaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(ujaVar.d("mask"), 2);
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
                    xp4Var = new xp4(null, this.u, (byte) 13);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    xp4Var = new xp4(createBitmap, null, (byte) 13);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i4;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i5;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return xp4Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            ebf.a();
        }
        return this.o;
    }

    public final int j() {
        qub qubVar = this.k;
        if (qubVar != null) {
            return qubVar.c();
        }
        return 0;
    }

    public final void k(zja zjaVar) {
        if (zjaVar == null) {
            return;
        }
        this.f.f(new w38(this, zjaVar, (byte) 0));
    }

    public final void l(z78 z78Var, boolean z, boolean z2) {
        int i;
        int i2;
        float a;
        int size;
        double d;
        pn8[] pn8VarArr;
        double d2;
        double d3;
        float atan2;
        pn8 pn8Var;
        float f;
        double d4;
        boolean z3;
        pn8 pn8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        float f5;
        char c;
        char c2;
        float f6;
        this.b = z78Var;
        if (z78Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            ebf.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                fua fuaVar = this.g;
                GLES20.glViewport(0, 0, (int) fuaVar.a, (int) fuaVar.b);
                float f7 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                }
                Map map = this.r;
                if (map != null) {
                    z11 z11Var = z78Var.e;
                    int i3 = 2;
                    uja ujaVar = (uja) map.get(z11Var.h(2));
                    if (ujaVar == null) {
                        return;
                    }
                    GLES20.glUseProgram(ujaVar.a);
                    qub qubVar = (qub) this.j.get(Integer.valueOf(z11Var.k()));
                    if (qubVar == null) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inScaled = false;
                        qubVar = new qub(BitmapFactory.decodeResource(a.b.getResources(), z11Var.k(), options));
                        this.j.put(Integer.valueOf(z11Var.k()), qubVar);
                    }
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, qubVar.c());
                    GLES20.glUniformMatrix4fv(ujaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                    GLES20.glUniform1i(ujaVar.d("texture"), 0);
                    hh9 hh9Var = this.e;
                    if (!z2) {
                        hh9Var.f = this.f.getScaleX();
                    } else {
                        hh9Var.f = 1.0f;
                    }
                    hh9 hh9Var2 = this.e;
                    hh9Var2.a = z78Var.d;
                    hh9Var2.b = z78Var.e.j();
                    if (z2) {
                        a = 1.0f;
                    } else {
                        a = z78Var.e.a();
                    }
                    hh9Var2.c = a;
                    z78Var.e.getClass();
                    hh9Var2.d = 0.0f;
                    hh9Var2.e = z78Var.e.g();
                    Vector vector = z78Var.b;
                    if (vector == null) {
                        size = 0;
                    } else {
                        size = vector.size();
                    }
                    if (size == 0) {
                        i = 0;
                    } else {
                        Vector vector2 = z78Var.b;
                        if (size == 1) {
                            pn8[] pn8VarArr2 = new pn8[vector2.size()];
                            vector2.toArray(pn8VarArr2);
                            pn8 pn8Var3 = pn8VarArr2[0];
                            float f8 = ((hh9Var2.a * hh9Var2.e) * 1.0f) / hh9Var2.f;
                            pn8Var3.getClass();
                            PointF pointF = new PointF((float) pn8Var3.a, (float) pn8Var3.b);
                            if (Math.abs(hh9Var2.d) > 0.0f) {
                                f6 = hh9Var2.d;
                            } else {
                                f6 = 0.0f;
                            }
                            float f9 = hh9Var2.c;
                            hh9Var2.c();
                            hh9Var2.b(1);
                            hh9Var2.a(pointF, f8, f6, f9, 0);
                        } else {
                            int size2 = vector2.size();
                            pn8[] pn8VarArr3 = new pn8[size2];
                            vector2.toArray(pn8VarArr3);
                            hh9Var2.c();
                            int i4 = 0;
                            while (i4 < size2 - 1) {
                                pn8 pn8Var4 = pn8VarArr3[i4];
                                int i5 = i4 + 1;
                                pn8 pn8Var5 = pn8VarArr3[i5];
                                double a2 = pn8Var4.a(pn8Var5);
                                int i6 = size2;
                                double d6 = pn8Var5.a - pn8Var4.a;
                                int i7 = i3;
                                double d7 = pn8Var5.b - pn8Var4.b;
                                double d8 = pn8Var5.c;
                                float f10 = f7;
                                double d9 = d8 - pn8Var4.c;
                                pn8 pn8Var6 = new pn8(1.0d, 1.0d, 0.0d);
                                if (Math.abs(hh9Var2.d) > f10) {
                                    pn8[] pn8VarArr4 = pn8VarArr3;
                                    atan2 = hh9Var2.d;
                                    pn8VarArr = pn8VarArr4;
                                    d = d9;
                                    d2 = d6;
                                    d3 = d8;
                                } else {
                                    d = d9;
                                    pn8VarArr = pn8VarArr3;
                                    d2 = d6;
                                    d3 = d8;
                                    atan2 = (float) Math.atan2(d7, d2);
                                }
                                double d10 = d2;
                                float f11 = (float) ((((hh9Var2.a * d3) * hh9Var2.e) * 1.0d) / hh9Var2.f);
                                double max = Math.max(1.0f, hh9Var2.b * f11);
                                if (a2 > 0.0d) {
                                    double d11 = 1.0d / a2;
                                    pn8Var = new pn8(d10 * d11, d7 * d11, d * d11);
                                } else {
                                    pn8Var = pn8Var6;
                                }
                                float min = Math.min(1.0f, hh9Var2.c * 1.15f);
                                boolean z4 = pn8Var4.d;
                                boolean z5 = pn8Var5.d;
                                pn8[] pn8VarArr5 = pn8VarArr;
                                int i8 = hh9Var2.h;
                                hh9Var2.b((int) Math.ceil((a2 - hh9Var2.g) / max));
                                ByteBuffer byteBuffer = hh9Var2.j;
                                if (byteBuffer != null && i8 >= 0) {
                                    f = f11;
                                    if (i8 < hh9Var2.i) {
                                        byteBuffer.position(i8 * 20);
                                    }
                                } else {
                                    f = f11;
                                }
                                double d12 = hh9Var2.g;
                                pn8 pn8Var7 = new pn8(pn8Var4.a + (pn8Var.a * d12), pn8Var4.b + (pn8Var.b * d12), pn8Var4.c + (pn8Var.c * d12));
                                double d13 = d12;
                                pn8 pn8Var8 = pn8Var7;
                                boolean z6 = true;
                                while (true) {
                                    if (d13 <= a2) {
                                        if (z4) {
                                            f4 = min;
                                        } else {
                                            f4 = hh9Var2.c;
                                        }
                                        d4 = d13;
                                        z3 = z5;
                                        pn8Var2 = pn8Var5;
                                        f2 = f;
                                        double d14 = a2;
                                        float f12 = f4;
                                        f3 = atan2;
                                        pn8 pn8Var9 = pn8Var8;
                                        boolean a3 = hh9Var2.a(new PointF((float) pn8Var8.a, (float) pn8Var8.b), f2, f3, f12, -1);
                                        d5 = d14;
                                        if (!a3) {
                                            z6 = a3;
                                            break;
                                        }
                                        pn8 pn8Var10 = new pn8(pn8Var9.a + (pn8Var.a * max), pn8Var9.b + (pn8Var.b * max), pn8Var9.c + (pn8Var.c * max));
                                        z6 = a3;
                                        f = f2;
                                        atan2 = f3;
                                        z5 = z3;
                                        a2 = d5;
                                        pn8Var8 = pn8Var10;
                                        pn8Var5 = pn8Var2;
                                        d13 = d4 + max;
                                        z4 = false;
                                    } else {
                                        d4 = d13;
                                        z3 = z5;
                                        pn8Var2 = pn8Var5;
                                        d5 = a2;
                                        f2 = f;
                                        f3 = atan2;
                                        break;
                                    }
                                }
                                if (z6 && z3) {
                                    hh9Var2.b(1);
                                    hh9Var2.a(new PointF((float) pn8Var2.a, (float) pn8Var2.b), f2, f3, min, -1);
                                }
                                hh9Var2.g = d4 - d5;
                                size2 = i6;
                                i4 = i5;
                                i3 = i7;
                                f7 = f10;
                                pn8VarArr3 = pn8VarArr5;
                            }
                        }
                        float f13 = f7;
                        int i9 = i3;
                        z78Var.a = hh9Var2.g;
                        rectF = new RectF(f13, f13, f13, f13);
                        int i10 = hh9Var2.h;
                        if (i10 <= 0) {
                            i = 0;
                        } else {
                            int i11 = i10 - 1;
                            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                            allocateDirect.order(ByteOrder.nativeOrder());
                            FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                            asFloatBuffer.position(0);
                            ByteBuffer byteBuffer2 = hh9Var2.j;
                            if (byteBuffer2 != null && hh9Var2.i > 0) {
                                byteBuffer2.position(0);
                            }
                            int i12 = 0;
                            for (int i13 = 0; i13 < i10; i13++) {
                                float f14 = hh9Var2.j.getFloat();
                                float f15 = hh9Var2.j.getFloat();
                                float f16 = hh9Var2.j.getFloat();
                                float f17 = hh9Var2.j.getFloat();
                                float f18 = hh9Var2.j.getFloat();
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
            cp8 cp8Var = this.a;
            if (cp8Var != null) {
                cp8Var.Y();
            }
            RectF rectF3 = this.h;
            if (rectF3 != null) {
                rectF3.union(rectF);
            } else {
                this.h = rectF;
            }
        }
    }

    public final jy m(RectF rectF, boolean z) {
        if (rectF == null || !rectF.setIntersect(rectF, f())) {
            return null;
        }
        Object obj = this.a.b;
        jy jyVar = new jy((ByteBuffer) h(rectF, true, z, false).c, z ? 1 : 0, rectF);
        ((ph9) this.a.b).b.b(UUID.randomUUID(), new y38(this, jyVar, (byte) 1));
        return jyVar;
    }

    public final void n(int r19, defpackage.z78 r20, float r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a48.n(int, z78, float):void");
    }

    public final void o(int i, int i2, zja zjaVar, float f) {
        uja ujaVar;
        int currentColor;
        int i3;
        if (zjaVar != null) {
            z11 z11Var = this.i;
            y11 y11Var = zjaVar.a;
            if (y11Var != null && i == this.q) {
                z11Var = y11Var;
            }
            if (z11Var != null && this.f != null && (ujaVar = (uja) this.r.get(z11Var.h(0))) != null) {
                GLES20.glUseProgram(ujaVar.a);
                GLES20.glUniformMatrix4fv(ujaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
                GLES20.glUniform1i(ujaVar.d("texture"), 0);
                GLES20.glUniform1i(ujaVar.d("mask"), 1);
                uja.a(ujaVar.d("color"), qo2.o(this.f.getCurrentColor(), (int) (Color.alpha(currentColor) * f)));
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, i);
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, i2);
                if (z11Var instanceof y11) {
                    GLES20.glUniform1i(ujaVar.d("type"), ((y11) z11Var).n());
                    int d = ujaVar.d("resolution");
                    fua fuaVar = this.g;
                    GLES20.glUniform2f(d, fuaVar.a, fuaVar.b);
                    GLES20.glUniform2f(ujaVar.d("center"), zjaVar.b, zjaVar.c);
                    GLES20.glUniform2f(ujaVar.d("radius"), zjaVar.d, zjaVar.e);
                    GLES20.glUniform1f(ujaVar.d("thickness"), zjaVar.f);
                    GLES20.glUniform1f(ujaVar.d("rounding"), zjaVar.g);
                    GLES20.glUniform2f(ujaVar.d("middle"), zjaVar.i, zjaVar.j);
                    GLES20.glUniform1f(ujaVar.d("rotation"), zjaVar.h);
                    GLES20.glUniform1i(ujaVar.d("fill"), zjaVar.l ? 1 : 0);
                    GLES20.glUniform1f(ujaVar.d("arrowTriangleLength"), zjaVar.k);
                    GLES20.glUniform1i(ujaVar.d("composite"), 0);
                    int d2 = ujaVar.d("clear");
                    if (zjaVar == this.d) {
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
                ebf.a();
            }
        }
    }

    public final void p(jy jyVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        cp8 cp8Var;
        qub qubVar;
        if (jyVar != null) {
            try {
                byte[] bArr = new byte[1024];
                byte[] bArr2 = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream((File) jyVar.d);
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
                if4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (jyVar.b && (qubVar = this.D) != null) {
                j = qubVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) jyVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) jyVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (cp8Var = this.a) != null) {
                cp8Var.Y();
            }
            if (z && (file = (File) jyVar.d) != null) {
                file.delete();
                jyVar.d = null;
            }
        }
    }

    public final void q(z11 z11Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = z11Var;
        if ((z11Var instanceof t11) && (bitmap = this.A) != null && this.F == null) {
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
            ph9 ph9Var = this.f;
            if (ph9Var != null && (c = ph9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            qub qubVar = this.z;
            if (qubVar != null) {
                qubVar.a(false);
            }
            this.z = new qub(this.C);
        }
    }
}
