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
public final class i68 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public zhe D;
    public boolean E;
    public final tn0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public p77 a;
    public ca8 b;
    public ala c;
    public ala d;
    public ui9 f;
    public final uua g;
    public RectF h;
    public n21 i;
    public zhe k;
    public zhe l;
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
    public zhe z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final mi9 e = new Object();

    public i68(uua uuaVar, Bitmap bitmap, int i, tn0 tn0Var) {
        this.F = tn0Var;
        this.g = uuaVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) uuaVar.a) * ((int) uuaVar.b)) << 2);
        this.x = fmh.b(uuaVar.a, uuaVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(uuaVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(uuaVar.b);
        this.m.putFloat(uuaVar.a);
        this.m.putFloat(uuaVar.b);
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
        zhe zheVar = this.k;
        if (zheVar != null) {
            zheVar.a(z);
        }
        zhe zheVar2 = this.D;
        if (zheVar2 != null) {
            zheVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (zhe zheVar3 : hashMap.values()) {
            if (zheVar3 != null) {
                zheVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        zhe zheVar4 = this.z;
        if (zheVar4 != null) {
            zheVar4.a(true);
        }
        zhe zheVar5 = this.l;
        if (zheVar5 != null) {
            zheVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (vka vkaVar : map.values()) {
                if (vkaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    vkaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        s1i.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            uua uuaVar = this.g;
            GLES20.glViewport(0, 0, (int) uuaVar.a, (int) uuaVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
        }
        GLES20.glBindFramebuffer(36160, 0);
        p77 p77Var = this.a;
        if (p77Var != null) {
            p77Var.e0();
        }
        mi9 mi9Var = this.e;
        mi9Var.h = 0;
        mi9Var.g = 0.0d;
        ByteBuffer byteBuffer = mi9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(ca8 ca8Var, int i, boolean z, ow5 ow5Var) {
        if (this.r != null && this.i != null) {
            this.f.f(new mn3(this, ca8Var, i, z, ow5Var));
        }
    }

    public final defpackage.cz d(defpackage.ca8 r27, int r28, android.graphics.RectF r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i68.d(ca8, int, android.graphics.RectF):cz");
    }

    public final cz e(ala alaVar, int i, RectF rectF) {
        boolean z;
        n21 n21Var = alaVar.a;
        if (n21Var == null) {
            n21Var = this.i;
        }
        if (this.F != null && (n21Var instanceof h21)) {
            z = true;
        } else {
            z = false;
        }
        cz m = m(rectF, z);
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        uua uuaVar = this.g;
        GLES20.glViewport(0, 0, (int) uuaVar.a, (int) uuaVar.b);
        vka vkaVar = (vka) this.r.get(n21Var.h(1));
        if (vkaVar == null) {
            return null;
        }
        GLES20.glUseProgram(vkaVar.a);
        GLES20.glUniformMatrix4fv(vkaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(vkaVar.d("texture"), 0);
        GLES20.glUniform1i(vkaVar.d("mask"), 1);
        vka.a(vkaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((n21Var instanceof h21) && this.z != null) {
            GLES20.glUniform1i(vkaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (n21Var instanceof m21) {
            GLES20.glUniform1i(vkaVar.d("type"), alaVar.a.n());
            GLES20.glUniform2f(vkaVar.d("resolution"), uuaVar.a, uuaVar.b);
            GLES20.glUniform2f(vkaVar.d("center"), alaVar.b, alaVar.c);
            GLES20.glUniform2f(vkaVar.d("radius"), alaVar.d, alaVar.e);
            GLES20.glUniform1f(vkaVar.d("thickness"), alaVar.f);
            GLES20.glUniform1f(vkaVar.d("rounding"), alaVar.g);
            GLES20.glUniform2f(vkaVar.d("middle"), alaVar.i, alaVar.j);
            GLES20.glUniform1f(vkaVar.d("rotation"), alaVar.h);
            GLES20.glUniform1i(vkaVar.d("fill"), alaVar.l ? 1 : 0);
            GLES20.glUniform1f(vkaVar.d("arrowTriangleLength"), alaVar.k);
            GLES20.glUniform1i(vkaVar.d("composite"), 1);
            GLES20.glUniform1i(vkaVar.d("clear"), 0);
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
        p77 p77Var = this.a;
        if (p77Var != null && this.s <= 0) {
            p77Var.e0();
        }
        this.s--;
        mi9 mi9Var = this.e;
        mi9Var.h = 0;
        mi9Var.g = 0.0d;
        ByteBuffer byteBuffer = mi9Var.j;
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
        uua uuaVar = this.g;
        return new RectF(0.0f, 0.0f, uuaVar.a, uuaVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i == 0) {
            int b = zhe.b(this.g);
            this.p = b;
            return b;
        }
        return i;
    }

    public final dy3 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        String str;
        int j;
        zhe zheVar;
        dy3 dy3Var;
        vka vkaVar;
        int i;
        int j2;
        zhe zheVar2;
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
        uua uuaVar = this.g;
        GLES20.glViewport(0, 0, (int) uuaVar.a, (int) uuaVar.b);
        Map map = this.r;
        if (map != null) {
            if (z) {
                str = "nonPremultipliedBlit";
            } else if (this.G) {
                str = "maskingBlit";
            } else {
                str = "blit";
            }
            vka vkaVar2 = (vka) map.get(str);
            if (vkaVar2 != null) {
                GLES20.glUseProgram(vkaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i2, -i3);
                float[] c = fmh.c(this.x, fmh.a(matrix));
                GLES20.glUniformMatrix4fv(vkaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (!z && this.G) {
                    GLES20.glUniform1i(vkaVar2.d("texture"), 1);
                    GLES20.glUniform1i(vkaVar2.d("mask"), 0);
                    GLES20.glUniform1f(vkaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (zheVar2 = this.D) != null) {
                        j2 = zheVar2.c();
                    } else {
                        j2 = j();
                    }
                    GLES20.glBindTexture(3553, j2);
                    GLES20.glActiveTexture(33985);
                    GLES20.glBindTexture(3553, this.l.c());
                } else {
                    GLES20.glUniform1i(vkaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (zheVar = this.D) != null) {
                        j = zheVar.c();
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
                if (z3 && !z2 && (vkaVar = (vka) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(vkaVar.a);
                    GLES20.glUniformMatrix4fv(vkaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(vkaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(vkaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(vkaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    yn0 yn0Var = this.F.m;
                    if (yn0Var != null) {
                        i = yn0Var.s[2];
                    } else {
                        i = -1;
                    }
                    GLES20.glBindTexture(3553, i);
                    GLES20.glUniform1f(vkaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(vkaVar.d("mask"), 2);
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
                    dy3Var = new dy3((Object) null, this.u, (byte) 22);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    dy3Var = new dy3(createBitmap, (Object) null, (byte) 22);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i4;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i5;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return dy3Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            s1i.a();
        }
        return this.o;
    }

    public final int j() {
        zhe zheVar = this.k;
        if (zheVar != null) {
            return zheVar.c();
        }
        return 0;
    }

    public final void k(ala alaVar) {
        if (alaVar == null) {
            return;
        }
        this.f.f(new e68(this, alaVar, (byte) 0));
    }

    public final void l(ca8 ca8Var, boolean z, boolean z2) {
        int i;
        int i2;
        float a;
        int size;
        double d;
        hp8[] hp8VarArr;
        double d2;
        double d3;
        float atan2;
        hp8 hp8Var;
        float f;
        double d4;
        boolean z3;
        hp8 hp8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        float f5;
        char c;
        char c2;
        float f6;
        this.b = ca8Var;
        if (ca8Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            s1i.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                uua uuaVar = this.g;
                GLES20.glViewport(0, 0, (int) uuaVar.a, (int) uuaVar.b);
                float f7 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                }
                Map map = this.r;
                if (map != null) {
                    n21 n21Var = ca8Var.e;
                    int i3 = 2;
                    vka vkaVar = (vka) map.get(n21Var.h(2));
                    if (vkaVar == null) {
                        return;
                    }
                    GLES20.glUseProgram(vkaVar.a);
                    zhe zheVar = (zhe) this.j.get(Integer.valueOf(n21Var.k()));
                    if (zheVar == null) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inScaled = false;
                        zheVar = new zhe(BitmapFactory.decodeResource(a.b.getResources(), n21Var.k(), options));
                        this.j.put(Integer.valueOf(n21Var.k()), zheVar);
                    }
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, zheVar.c());
                    GLES20.glUniformMatrix4fv(vkaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                    GLES20.glUniform1i(vkaVar.d("texture"), 0);
                    mi9 mi9Var = this.e;
                    if (!z2) {
                        mi9Var.f = this.f.getScaleX();
                    } else {
                        mi9Var.f = 1.0f;
                    }
                    mi9 mi9Var2 = this.e;
                    mi9Var2.a = ca8Var.d;
                    mi9Var2.b = ca8Var.e.j();
                    if (z2) {
                        a = 1.0f;
                    } else {
                        a = ca8Var.e.a();
                    }
                    mi9Var2.c = a;
                    ca8Var.e.getClass();
                    mi9Var2.d = 0.0f;
                    mi9Var2.e = ca8Var.e.g();
                    Vector vector = ca8Var.b;
                    if (vector == null) {
                        size = 0;
                    } else {
                        size = vector.size();
                    }
                    if (size == 0) {
                        i = 0;
                    } else {
                        Vector vector2 = ca8Var.b;
                        if (size == 1) {
                            hp8[] hp8VarArr2 = new hp8[vector2.size()];
                            vector2.toArray(hp8VarArr2);
                            hp8 hp8Var3 = hp8VarArr2[0];
                            float f8 = ((mi9Var2.a * mi9Var2.e) * 1.0f) / mi9Var2.f;
                            hp8Var3.getClass();
                            PointF pointF = new PointF((float) hp8Var3.a, (float) hp8Var3.b);
                            if (Math.abs(mi9Var2.d) > 0.0f) {
                                f6 = mi9Var2.d;
                            } else {
                                f6 = 0.0f;
                            }
                            float f9 = mi9Var2.c;
                            mi9Var2.c();
                            mi9Var2.b(1);
                            mi9Var2.a(pointF, f8, f6, f9, 0);
                        } else {
                            int size2 = vector2.size();
                            hp8[] hp8VarArr3 = new hp8[size2];
                            vector2.toArray(hp8VarArr3);
                            mi9Var2.c();
                            int i4 = 0;
                            while (i4 < size2 - 1) {
                                hp8 hp8Var4 = hp8VarArr3[i4];
                                int i5 = i4 + 1;
                                hp8 hp8Var5 = hp8VarArr3[i5];
                                double a2 = hp8Var4.a(hp8Var5);
                                int i6 = size2;
                                double d6 = hp8Var5.a - hp8Var4.a;
                                int i7 = i3;
                                double d7 = hp8Var5.b - hp8Var4.b;
                                double d8 = hp8Var5.c;
                                float f10 = f7;
                                double d9 = d8 - hp8Var4.c;
                                hp8 hp8Var6 = new hp8(1.0d, 1.0d, 0.0d);
                                if (Math.abs(mi9Var2.d) > f10) {
                                    hp8[] hp8VarArr4 = hp8VarArr3;
                                    atan2 = mi9Var2.d;
                                    hp8VarArr = hp8VarArr4;
                                    d = d9;
                                    d2 = d6;
                                    d3 = d8;
                                } else {
                                    d = d9;
                                    hp8VarArr = hp8VarArr3;
                                    d2 = d6;
                                    d3 = d8;
                                    atan2 = (float) Math.atan2(d7, d2);
                                }
                                double d10 = d2;
                                float f11 = (float) ((((mi9Var2.a * d3) * mi9Var2.e) * 1.0d) / mi9Var2.f);
                                double max = Math.max(1.0f, mi9Var2.b * f11);
                                if (a2 > 0.0d) {
                                    double d11 = 1.0d / a2;
                                    hp8Var = new hp8(d10 * d11, d7 * d11, d * d11);
                                } else {
                                    hp8Var = hp8Var6;
                                }
                                float min = Math.min(1.0f, mi9Var2.c * 1.15f);
                                boolean z4 = hp8Var4.d;
                                boolean z5 = hp8Var5.d;
                                hp8[] hp8VarArr5 = hp8VarArr;
                                int i8 = mi9Var2.h;
                                mi9Var2.b((int) Math.ceil((a2 - mi9Var2.g) / max));
                                ByteBuffer byteBuffer = mi9Var2.j;
                                if (byteBuffer != null && i8 >= 0) {
                                    f = f11;
                                    if (i8 < mi9Var2.i) {
                                        byteBuffer.position(i8 * 20);
                                    }
                                } else {
                                    f = f11;
                                }
                                double d12 = mi9Var2.g;
                                hp8 hp8Var7 = new hp8(hp8Var4.a + (hp8Var.a * d12), hp8Var4.b + (hp8Var.b * d12), hp8Var4.c + (hp8Var.c * d12));
                                double d13 = d12;
                                hp8 hp8Var8 = hp8Var7;
                                boolean z6 = true;
                                while (true) {
                                    if (d13 <= a2) {
                                        if (z4) {
                                            f4 = min;
                                        } else {
                                            f4 = mi9Var2.c;
                                        }
                                        d4 = d13;
                                        z3 = z5;
                                        hp8Var2 = hp8Var5;
                                        f2 = f;
                                        double d14 = a2;
                                        float f12 = f4;
                                        f3 = atan2;
                                        hp8 hp8Var9 = hp8Var8;
                                        boolean a3 = mi9Var2.a(new PointF((float) hp8Var8.a, (float) hp8Var8.b), f2, f3, f12, -1);
                                        d5 = d14;
                                        if (!a3) {
                                            z6 = a3;
                                            break;
                                        }
                                        hp8 hp8Var10 = new hp8(hp8Var9.a + (hp8Var.a * max), hp8Var9.b + (hp8Var.b * max), hp8Var9.c + (hp8Var.c * max));
                                        z6 = a3;
                                        f = f2;
                                        atan2 = f3;
                                        z5 = z3;
                                        a2 = d5;
                                        hp8Var8 = hp8Var10;
                                        hp8Var5 = hp8Var2;
                                        d13 = d4 + max;
                                        z4 = false;
                                    } else {
                                        d4 = d13;
                                        z3 = z5;
                                        hp8Var2 = hp8Var5;
                                        d5 = a2;
                                        f2 = f;
                                        f3 = atan2;
                                        break;
                                    }
                                }
                                if (z6 && z3) {
                                    mi9Var2.b(1);
                                    mi9Var2.a(new PointF((float) hp8Var2.a, (float) hp8Var2.b), f2, f3, min, -1);
                                }
                                mi9Var2.g = d4 - d5;
                                size2 = i6;
                                i4 = i5;
                                i3 = i7;
                                f7 = f10;
                                hp8VarArr3 = hp8VarArr5;
                            }
                        }
                        float f13 = f7;
                        int i9 = i3;
                        ca8Var.a = mi9Var2.g;
                        rectF = new RectF(f13, f13, f13, f13);
                        int i10 = mi9Var2.h;
                        if (i10 <= 0) {
                            i = 0;
                        } else {
                            int i11 = i10 - 1;
                            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                            allocateDirect.order(ByteOrder.nativeOrder());
                            FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                            asFloatBuffer.position(0);
                            ByteBuffer byteBuffer2 = mi9Var2.j;
                            if (byteBuffer2 != null && mi9Var2.i > 0) {
                                byteBuffer2.position(0);
                            }
                            int i12 = 0;
                            for (int i13 = 0; i13 < i10; i13++) {
                                float f14 = mi9Var2.j.getFloat();
                                float f15 = mi9Var2.j.getFloat();
                                float f16 = mi9Var2.j.getFloat();
                                float f17 = mi9Var2.j.getFloat();
                                float f18 = mi9Var2.j.getFloat();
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
            p77 p77Var = this.a;
            if (p77Var != null) {
                p77Var.e0();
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
        ((ui9) this.a.b).b.b(UUID.randomUUID(), new g68(this, czVar, (byte) 1));
        return czVar;
    }

    public final void n(int r19, defpackage.ca8 r20, float r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i68.n(int, ca8, float):void");
    }

    public final void o(int i, int i2, ala alaVar, float f) {
        vka vkaVar;
        int currentColor;
        int i3;
        if (alaVar != null) {
            n21 n21Var = this.i;
            m21 m21Var = alaVar.a;
            if (m21Var != null && i == this.q) {
                n21Var = m21Var;
            }
            if (n21Var != null && this.f != null && (vkaVar = (vka) this.r.get(n21Var.h(0))) != null) {
                GLES20.glUseProgram(vkaVar.a);
                GLES20.glUniformMatrix4fv(vkaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
                GLES20.glUniform1i(vkaVar.d("texture"), 0);
                GLES20.glUniform1i(vkaVar.d("mask"), 1);
                vka.a(vkaVar.d("color"), ro2.p(this.f.getCurrentColor(), (int) (Color.alpha(currentColor) * f)));
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, i);
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, i2);
                if (n21Var instanceof m21) {
                    GLES20.glUniform1i(vkaVar.d("type"), ((m21) n21Var).n());
                    int d = vkaVar.d("resolution");
                    uua uuaVar = this.g;
                    GLES20.glUniform2f(d, uuaVar.a, uuaVar.b);
                    GLES20.glUniform2f(vkaVar.d("center"), alaVar.b, alaVar.c);
                    GLES20.glUniform2f(vkaVar.d("radius"), alaVar.d, alaVar.e);
                    GLES20.glUniform1f(vkaVar.d("thickness"), alaVar.f);
                    GLES20.glUniform1f(vkaVar.d("rounding"), alaVar.g);
                    GLES20.glUniform2f(vkaVar.d("middle"), alaVar.i, alaVar.j);
                    GLES20.glUniform1f(vkaVar.d("rotation"), alaVar.h);
                    GLES20.glUniform1i(vkaVar.d("fill"), alaVar.l ? 1 : 0);
                    GLES20.glUniform1f(vkaVar.d("arrowTriangleLength"), alaVar.k);
                    GLES20.glUniform1i(vkaVar.d("composite"), 0);
                    int d2 = vkaVar.d("clear");
                    if (alaVar == this.d) {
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
                s1i.a();
            }
        }
    }

    public final void p(cz czVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        p77 p77Var;
        zhe zheVar;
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
                tg4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (czVar.b && (zheVar = this.D) != null) {
                j = zheVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) czVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) czVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (p77Var = this.a) != null) {
                p77Var.e0();
            }
            if (z && (file = (File) czVar.d) != null) {
                file.delete();
                czVar.d = null;
            }
        }
    }

    public final void q(n21 n21Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = n21Var;
        if ((n21Var instanceof h21) && (bitmap = this.A) != null && this.F == null) {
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
            ui9 ui9Var = this.f;
            if (ui9Var != null && (c = ui9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            zhe zheVar = this.z;
            if (zheVar != null) {
                zheVar.a(false);
            }
            this.z = new zhe(this.C);
        }
    }
}
