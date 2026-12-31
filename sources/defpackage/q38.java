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
public final class q38 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public zte D;
    public boolean E;
    public final nn0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public g88 a;
    public e78 b;
    public kga c;
    public kga d;
    public cf9 f;
    public final xpa g;
    public RectF h;
    public c21 i;
    public zte k;
    public zte l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public Map r;
    public int s;
    public final ByteBuffer u;
    public boolean v;
    public yy w;
    public final float[] x;
    public float[] y;
    public zte z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final ue9 e = new Object();

    public q38(xpa xpaVar, Bitmap bitmap, int i, nn0 nn0Var) {
        this.F = nn0Var;
        this.g = xpaVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) xpaVar.a) * ((int) xpaVar.b)) << 2);
        this.x = kyh.b(xpaVar.a, xpaVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(xpaVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(xpaVar.b);
        this.m.putFloat(xpaVar.a);
        this.m.putFloat(xpaVar.b);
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
        zte zteVar = this.k;
        if (zteVar != null) {
            zteVar.a(z);
        }
        zte zteVar2 = this.D;
        if (zteVar2 != null) {
            zteVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (zte zteVar3 : hashMap.values()) {
            if (zteVar3 != null) {
                zteVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        zte zteVar4 = this.z;
        if (zteVar4 != null) {
            zteVar4.a(true);
        }
        zte zteVar5 = this.l;
        if (zteVar5 != null) {
            zteVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (fga fgaVar : map.values()) {
                if (fgaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    fgaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        kei.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            xpa xpaVar = this.g;
            GLES20.glViewport(0, 0, (int) xpaVar.a, (int) xpaVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
        }
        GLES20.glBindFramebuffer(36160, 0);
        g88 g88Var = this.a;
        if (g88Var != null) {
            g88Var.x0();
        }
        ue9 ue9Var = this.e;
        ue9Var.h = 0;
        ue9Var.g = 0.0d;
        ByteBuffer byteBuffer = ue9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(e78 e78Var, int i, boolean z, gt5 gt5Var) {
        if (this.r != null && this.i != null) {
            this.f.f(new wl3(this, e78Var, i, z, gt5Var));
        }
    }

    public final defpackage.yy d(defpackage.e78 r27, int r28, android.graphics.RectF r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q38.d(e78, int, android.graphics.RectF):yy");
    }

    public final yy e(kga kgaVar, int i, RectF rectF) {
        boolean z;
        c21 c21Var = kgaVar.a;
        if (c21Var == null) {
            c21Var = this.i;
        }
        if (this.F != null && (c21Var instanceof w11)) {
            z = true;
        } else {
            z = false;
        }
        yy m = m(rectF, z);
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        xpa xpaVar = this.g;
        GLES20.glViewport(0, 0, (int) xpaVar.a, (int) xpaVar.b);
        fga fgaVar = (fga) this.r.get(c21Var.h(1));
        if (fgaVar == null) {
            return null;
        }
        GLES20.glUseProgram(fgaVar.a);
        GLES20.glUniformMatrix4fv(fgaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(fgaVar.d("texture"), 0);
        GLES20.glUniform1i(fgaVar.d("mask"), 1);
        fga.a(fgaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((c21Var instanceof w11) && this.z != null) {
            GLES20.glUniform1i(fgaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (c21Var instanceof b21) {
            GLES20.glUniform1i(fgaVar.d("type"), kgaVar.a.n());
            GLES20.glUniform2f(fgaVar.d("resolution"), xpaVar.a, xpaVar.b);
            GLES20.glUniform2f(fgaVar.d("center"), kgaVar.b, kgaVar.c);
            GLES20.glUniform2f(fgaVar.d("radius"), kgaVar.d, kgaVar.e);
            GLES20.glUniform1f(fgaVar.d("thickness"), kgaVar.f);
            GLES20.glUniform1f(fgaVar.d("rounding"), kgaVar.g);
            GLES20.glUniform2f(fgaVar.d("middle"), kgaVar.i, kgaVar.j);
            GLES20.glUniform1f(fgaVar.d("rotation"), kgaVar.h);
            GLES20.glUniform1i(fgaVar.d("fill"), kgaVar.l ? 1 : 0);
            GLES20.glUniform1f(fgaVar.d("arrowTriangleLength"), kgaVar.k);
            GLES20.glUniform1i(fgaVar.d("composite"), 1);
            GLES20.glUniform1i(fgaVar.d("clear"), 0);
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
        g88 g88Var = this.a;
        if (g88Var != null && this.s <= 0) {
            g88Var.x0();
        }
        this.s--;
        ue9 ue9Var = this.e;
        ue9Var.h = 0;
        ue9Var.g = 0.0d;
        ByteBuffer byteBuffer = ue9Var.j;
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
        xpa xpaVar = this.g;
        return new RectF(0.0f, 0.0f, xpaVar.a, xpaVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i == 0) {
            int b = zte.b(this.g);
            this.p = b;
            return b;
        }
        return i;
    }

    public final oj3 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        String str;
        int j;
        zte zteVar;
        oj3 oj3Var;
        fga fgaVar;
        int i;
        int j2;
        zte zteVar2;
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
        xpa xpaVar = this.g;
        GLES20.glViewport(0, 0, (int) xpaVar.a, (int) xpaVar.b);
        Map map = this.r;
        if (map != null) {
            if (z) {
                str = "nonPremultipliedBlit";
            } else if (this.G) {
                str = "maskingBlit";
            } else {
                str = "blit";
            }
            fga fgaVar2 = (fga) map.get(str);
            if (fgaVar2 != null) {
                GLES20.glUseProgram(fgaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i2, -i3);
                float[] c = kyh.c(this.x, kyh.a(matrix));
                GLES20.glUniformMatrix4fv(fgaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (!z && this.G) {
                    GLES20.glUniform1i(fgaVar2.d("texture"), 1);
                    GLES20.glUniform1i(fgaVar2.d("mask"), 0);
                    GLES20.glUniform1f(fgaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (zteVar2 = this.D) != null) {
                        j2 = zteVar2.c();
                    } else {
                        j2 = j();
                    }
                    GLES20.glBindTexture(3553, j2);
                    GLES20.glActiveTexture(33985);
                    GLES20.glBindTexture(3553, this.l.c());
                } else {
                    GLES20.glUniform1i(fgaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (zteVar = this.D) != null) {
                        j = zteVar.c();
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
                if (z3 && !z2 && (fgaVar = (fga) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(fgaVar.a);
                    GLES20.glUniformMatrix4fv(fgaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(fgaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(fgaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(fgaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    sn0 sn0Var = this.F.m;
                    if (sn0Var != null) {
                        i = sn0Var.s[2];
                    } else {
                        i = -1;
                    }
                    GLES20.glBindTexture(3553, i);
                    GLES20.glUniform1f(fgaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(fgaVar.d("mask"), 2);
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
                    oj3Var = new oj3(null, this.u, false, (byte) 24);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    oj3Var = new oj3(createBitmap, null, false, (byte) 24);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i4;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i5;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return oj3Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            kei.a();
        }
        return this.o;
    }

    public final int j() {
        zte zteVar = this.k;
        if (zteVar != null) {
            return zteVar.c();
        }
        return 0;
    }

    public final void k(kga kgaVar) {
        if (kgaVar == null) {
            return;
        }
        this.f.f(new m38(this, kgaVar, (byte) 0));
    }

    public final void l(e78 e78Var, boolean z, boolean z2) {
        int i;
        int i2;
        float a;
        int size;
        double d;
        fm8[] fm8VarArr;
        double d2;
        double d3;
        float atan2;
        fm8 fm8Var;
        float f;
        double d4;
        boolean z3;
        fm8 fm8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        float f5;
        char c;
        char c2;
        float f6;
        this.b = e78Var;
        if (e78Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            kei.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                xpa xpaVar = this.g;
                GLES20.glViewport(0, 0, (int) xpaVar.a, (int) xpaVar.b);
                float f7 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                }
                Map map = this.r;
                if (map != null) {
                    c21 c21Var = e78Var.e;
                    int i3 = 2;
                    fga fgaVar = (fga) map.get(c21Var.h(2));
                    if (fgaVar == null) {
                        return;
                    }
                    GLES20.glUseProgram(fgaVar.a);
                    zte zteVar = (zte) this.j.get(Integer.valueOf(c21Var.k()));
                    if (zteVar == null) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inScaled = false;
                        zteVar = new zte(BitmapFactory.decodeResource(a.b.getResources(), c21Var.k(), options));
                        this.j.put(Integer.valueOf(c21Var.k()), zteVar);
                    }
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, zteVar.c());
                    GLES20.glUniformMatrix4fv(fgaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                    GLES20.glUniform1i(fgaVar.d("texture"), 0);
                    ue9 ue9Var = this.e;
                    if (!z2) {
                        ue9Var.f = this.f.getScaleX();
                    } else {
                        ue9Var.f = 1.0f;
                    }
                    ue9 ue9Var2 = this.e;
                    ue9Var2.a = e78Var.d;
                    ue9Var2.b = e78Var.e.j();
                    if (z2) {
                        a = 1.0f;
                    } else {
                        a = e78Var.e.a();
                    }
                    ue9Var2.c = a;
                    e78Var.e.getClass();
                    ue9Var2.d = 0.0f;
                    ue9Var2.e = e78Var.e.g();
                    Vector vector = e78Var.b;
                    if (vector == null) {
                        size = 0;
                    } else {
                        size = vector.size();
                    }
                    if (size == 0) {
                        i = 0;
                    } else {
                        Vector vector2 = e78Var.b;
                        if (size == 1) {
                            fm8[] fm8VarArr2 = new fm8[vector2.size()];
                            vector2.toArray(fm8VarArr2);
                            fm8 fm8Var3 = fm8VarArr2[0];
                            float f8 = ((ue9Var2.a * ue9Var2.e) * 1.0f) / ue9Var2.f;
                            fm8Var3.getClass();
                            PointF pointF = new PointF((float) fm8Var3.a, (float) fm8Var3.b);
                            if (Math.abs(ue9Var2.d) > 0.0f) {
                                f6 = ue9Var2.d;
                            } else {
                                f6 = 0.0f;
                            }
                            float f9 = ue9Var2.c;
                            ue9Var2.c();
                            ue9Var2.b(1);
                            ue9Var2.a(pointF, f8, f6, f9, 0);
                        } else {
                            int size2 = vector2.size();
                            fm8[] fm8VarArr3 = new fm8[size2];
                            vector2.toArray(fm8VarArr3);
                            ue9Var2.c();
                            int i4 = 0;
                            while (i4 < size2 - 1) {
                                fm8 fm8Var4 = fm8VarArr3[i4];
                                int i5 = i4 + 1;
                                fm8 fm8Var5 = fm8VarArr3[i5];
                                double a2 = fm8Var4.a(fm8Var5);
                                int i6 = size2;
                                double d6 = fm8Var5.a - fm8Var4.a;
                                int i7 = i3;
                                double d7 = fm8Var5.b - fm8Var4.b;
                                double d8 = fm8Var5.c;
                                float f10 = f7;
                                double d9 = d8 - fm8Var4.c;
                                fm8 fm8Var6 = new fm8(1.0d, 1.0d, 0.0d);
                                if (Math.abs(ue9Var2.d) > f10) {
                                    fm8[] fm8VarArr4 = fm8VarArr3;
                                    atan2 = ue9Var2.d;
                                    fm8VarArr = fm8VarArr4;
                                    d = d9;
                                    d2 = d6;
                                    d3 = d8;
                                } else {
                                    d = d9;
                                    fm8VarArr = fm8VarArr3;
                                    d2 = d6;
                                    d3 = d8;
                                    atan2 = (float) Math.atan2(d7, d2);
                                }
                                double d10 = d2;
                                float f11 = (float) ((((ue9Var2.a * d3) * ue9Var2.e) * 1.0d) / ue9Var2.f);
                                double max = Math.max(1.0f, ue9Var2.b * f11);
                                if (a2 > 0.0d) {
                                    double d11 = 1.0d / a2;
                                    fm8Var = new fm8(d10 * d11, d7 * d11, d * d11);
                                } else {
                                    fm8Var = fm8Var6;
                                }
                                float min = Math.min(1.0f, ue9Var2.c * 1.15f);
                                boolean z4 = fm8Var4.d;
                                boolean z5 = fm8Var5.d;
                                fm8[] fm8VarArr5 = fm8VarArr;
                                int i8 = ue9Var2.h;
                                ue9Var2.b((int) Math.ceil((a2 - ue9Var2.g) / max));
                                ByteBuffer byteBuffer = ue9Var2.j;
                                if (byteBuffer != null && i8 >= 0) {
                                    f = f11;
                                    if (i8 < ue9Var2.i) {
                                        byteBuffer.position(i8 * 20);
                                    }
                                } else {
                                    f = f11;
                                }
                                double d12 = ue9Var2.g;
                                fm8 fm8Var7 = new fm8(fm8Var4.a + (fm8Var.a * d12), fm8Var4.b + (fm8Var.b * d12), fm8Var4.c + (fm8Var.c * d12));
                                double d13 = d12;
                                fm8 fm8Var8 = fm8Var7;
                                boolean z6 = true;
                                while (true) {
                                    if (d13 <= a2) {
                                        if (z4) {
                                            f4 = min;
                                        } else {
                                            f4 = ue9Var2.c;
                                        }
                                        d4 = d13;
                                        z3 = z5;
                                        fm8Var2 = fm8Var5;
                                        f2 = f;
                                        double d14 = a2;
                                        float f12 = f4;
                                        f3 = atan2;
                                        fm8 fm8Var9 = fm8Var8;
                                        boolean a3 = ue9Var2.a(new PointF((float) fm8Var8.a, (float) fm8Var8.b), f2, f3, f12, -1);
                                        d5 = d14;
                                        if (!a3) {
                                            z6 = a3;
                                            break;
                                        }
                                        fm8 fm8Var10 = new fm8(fm8Var9.a + (fm8Var.a * max), fm8Var9.b + (fm8Var.b * max), fm8Var9.c + (fm8Var.c * max));
                                        z6 = a3;
                                        f = f2;
                                        atan2 = f3;
                                        z5 = z3;
                                        a2 = d5;
                                        fm8Var8 = fm8Var10;
                                        fm8Var5 = fm8Var2;
                                        d13 = d4 + max;
                                        z4 = false;
                                    } else {
                                        d4 = d13;
                                        z3 = z5;
                                        fm8Var2 = fm8Var5;
                                        d5 = a2;
                                        f2 = f;
                                        f3 = atan2;
                                        break;
                                    }
                                }
                                if (z6 && z3) {
                                    ue9Var2.b(1);
                                    ue9Var2.a(new PointF((float) fm8Var2.a, (float) fm8Var2.b), f2, f3, min, -1);
                                }
                                ue9Var2.g = d4 - d5;
                                size2 = i6;
                                i4 = i5;
                                i3 = i7;
                                f7 = f10;
                                fm8VarArr3 = fm8VarArr5;
                            }
                        }
                        float f13 = f7;
                        int i9 = i3;
                        e78Var.a = ue9Var2.g;
                        rectF = new RectF(f13, f13, f13, f13);
                        int i10 = ue9Var2.h;
                        if (i10 <= 0) {
                            i = 0;
                        } else {
                            int i11 = i10 - 1;
                            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                            allocateDirect.order(ByteOrder.nativeOrder());
                            FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                            asFloatBuffer.position(0);
                            ByteBuffer byteBuffer2 = ue9Var2.j;
                            if (byteBuffer2 != null && ue9Var2.i > 0) {
                                byteBuffer2.position(0);
                            }
                            int i12 = 0;
                            for (int i13 = 0; i13 < i10; i13++) {
                                float f14 = ue9Var2.j.getFloat();
                                float f15 = ue9Var2.j.getFloat();
                                float f16 = ue9Var2.j.getFloat();
                                float f17 = ue9Var2.j.getFloat();
                                float f18 = ue9Var2.j.getFloat();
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
            g88 g88Var = this.a;
            if (g88Var != null) {
                g88Var.x0();
            }
            RectF rectF3 = this.h;
            if (rectF3 != null) {
                rectF3.union(rectF);
            } else {
                this.h = rectF;
            }
        }
    }

    public final yy m(RectF rectF, boolean z) {
        if (rectF == null || !rectF.setIntersect(rectF, f())) {
            return null;
        }
        Object obj = this.a.b;
        yy yyVar = new yy((ByteBuffer) h(rectF, true, z, false).c, z ? 1 : 0, rectF);
        ((cf9) this.a.b).b.b(UUID.randomUUID(), new o38(this, yyVar, (byte) 1));
        return yyVar;
    }

    public final void n(int r19, defpackage.e78 r20, float r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q38.n(int, e78, float):void");
    }

    public final void o(int i, int i2, kga kgaVar, float f) {
        fga fgaVar;
        int currentColor;
        int i3;
        if (kgaVar != null) {
            c21 c21Var = this.i;
            b21 b21Var = kgaVar.a;
            if (b21Var != null && i == this.q) {
                c21Var = b21Var;
            }
            if (c21Var != null && this.f != null && (fgaVar = (fga) this.r.get(c21Var.h(0))) != null) {
                GLES20.glUseProgram(fgaVar.a);
                GLES20.glUniformMatrix4fv(fgaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
                GLES20.glUniform1i(fgaVar.d("texture"), 0);
                GLES20.glUniform1i(fgaVar.d("mask"), 1);
                fga.a(fgaVar.d("color"), en2.p(this.f.getCurrentColor(), (int) (Color.alpha(currentColor) * f)));
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, i);
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, i2);
                if (c21Var instanceof b21) {
                    GLES20.glUniform1i(fgaVar.d("type"), ((b21) c21Var).n());
                    int d = fgaVar.d("resolution");
                    xpa xpaVar = this.g;
                    GLES20.glUniform2f(d, xpaVar.a, xpaVar.b);
                    GLES20.glUniform2f(fgaVar.d("center"), kgaVar.b, kgaVar.c);
                    GLES20.glUniform2f(fgaVar.d("radius"), kgaVar.d, kgaVar.e);
                    GLES20.glUniform1f(fgaVar.d("thickness"), kgaVar.f);
                    GLES20.glUniform1f(fgaVar.d("rounding"), kgaVar.g);
                    GLES20.glUniform2f(fgaVar.d("middle"), kgaVar.i, kgaVar.j);
                    GLES20.glUniform1f(fgaVar.d("rotation"), kgaVar.h);
                    GLES20.glUniform1i(fgaVar.d("fill"), kgaVar.l ? 1 : 0);
                    GLES20.glUniform1f(fgaVar.d("arrowTriangleLength"), kgaVar.k);
                    GLES20.glUniform1i(fgaVar.d("composite"), 0);
                    int d2 = fgaVar.d("clear");
                    if (kgaVar == this.d) {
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
                kei.a();
            }
        }
    }

    public final void p(yy yyVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        g88 g88Var;
        zte zteVar;
        if (yyVar != null) {
            try {
                byte[] bArr = new byte[1024];
                byte[] bArr2 = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream((File) yyVar.d);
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
                qe4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (yyVar.b && (zteVar = this.D) != null) {
                j = zteVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) yyVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) yyVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (g88Var = this.a) != null) {
                g88Var.x0();
            }
            if (z && (file = (File) yyVar.d) != null) {
                file.delete();
                yyVar.d = null;
            }
        }
    }

    public final void q(c21 c21Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = c21Var;
        if ((c21Var instanceof w11) && (bitmap = this.A) != null && this.F == null) {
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
            cf9 cf9Var = this.f;
            if (cf9Var != null && (c = cf9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            zte zteVar = this.z;
            if (zteVar != null) {
                zteVar.a(false);
            }
            this.z = new zte(this.C);
        }
    }
}
