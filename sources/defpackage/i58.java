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
public final class i58 {
    public final Bitmap A;
    public final int B;
    public Bitmap C;
    public mvb D;
    public boolean E;
    public final bn0 F;
    public boolean H;
    public float I;
    public float J;
    public ValueAnimator K;
    public ValueAnimator L;
    public Paint M;
    public tm4 a;
    public e98 b;
    public uka c;
    public uka d;
    public si9 f;
    public final cva g;
    public RectF h;
    public e21 i;
    public mvb k;
    public mvb l;
    public final ByteBuffer m;
    public final ByteBuffer n;
    public int o;
    public int p;
    public int q;
    public Map r;
    public int s;
    public final ByteBuffer u;
    public boolean v;
    public oy w;
    public final float[] x;
    public float[] y;
    public mvb z;
    public final HashMap j = new HashMap();
    public final int[] t = new int[1];
    public boolean G = false;
    public final ki9 e = new Object();

    public i58(cva cvaVar, Bitmap bitmap, int i, bn0 bn0Var) {
        this.F = bn0Var;
        this.g = cvaVar;
        this.A = bitmap;
        this.B = i;
        this.u = ByteBuffer.allocateDirect((((int) cvaVar.a) * ((int) cvaVar.b)) << 2);
        this.x = swe.b(cvaVar.a, cvaVar.b);
        if (this.m == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
            this.m = allocateDirect;
            allocateDirect.order(ByteOrder.nativeOrder());
        }
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(cvaVar.a);
        this.m.putFloat(0.0f);
        this.m.putFloat(0.0f);
        this.m.putFloat(cvaVar.b);
        this.m.putFloat(cvaVar.a);
        this.m.putFloat(cvaVar.b);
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
        mvb mvbVar = this.k;
        if (mvbVar != null) {
            mvbVar.a(z);
        }
        mvb mvbVar2 = this.D;
        if (mvbVar2 != null) {
            mvbVar2.a(z);
        }
        int i2 = this.p;
        if (i2 != 0) {
            iArr[0] = i2;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.p = 0;
        }
        HashMap hashMap = this.j;
        for (mvb mvbVar3 : hashMap.values()) {
            if (mvbVar3 != null) {
                mvbVar3.a(true);
            }
        }
        hashMap.clear();
        int i3 = this.q;
        if (i3 != 0) {
            iArr[0] = i3;
            GLES20.glDeleteTextures(1, iArr, 0);
            this.q = 0;
        }
        mvb mvbVar4 = this.z;
        if (mvbVar4 != null) {
            mvbVar4.a(true);
        }
        mvb mvbVar5 = this.l;
        if (mvbVar5 != null) {
            mvbVar5.a(true);
        }
        Map map = this.r;
        if (map != null) {
            for (pka pkaVar : map.values()) {
                if (pkaVar.a != 0) {
                    GLES20.glDeleteProgram(0);
                    pkaVar.a = 0;
                }
            }
            this.r = null;
        }
    }

    public final void b() {
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
        zbf.a();
        if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
            cva cvaVar = this.g;
            GLES20.glViewport(0, 0, (int) cvaVar.a, (int) cvaVar.b);
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
        }
        GLES20.glBindFramebuffer(36160, 0);
        tm4 tm4Var = this.a;
        if (tm4Var != null) {
            tm4Var.O();
        }
        ki9 ki9Var = this.e;
        ki9Var.h = 0;
        ki9Var.g = 0.0d;
        ByteBuffer byteBuffer = ki9Var.j;
        if (byteBuffer != null) {
            byteBuffer.position(0);
        }
        this.h = null;
        this.b = null;
        this.J = 0.0f;
    }

    public final void c(e98 e98Var, int i, boolean z, lv5 lv5Var) {
        if (this.r != null && this.i != null) {
            this.f.f(new nm3(this, e98Var, i, z, lv5Var));
        }
    }

    public final defpackage.oy d(defpackage.e98 r27, int r28, android.graphics.RectF r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i58.d(e98, int, android.graphics.RectF):oy");
    }

    public final oy e(uka ukaVar, int i, RectF rectF) {
        boolean z;
        e21 e21Var = ukaVar.a;
        if (e21Var == null) {
            e21Var = this.i;
        }
        if (this.F != null && (e21Var instanceof y11)) {
            z = true;
        } else {
            z = false;
        }
        oy m = m(rectF, z);
        this.s++;
        GLES20.glBindFramebuffer(36160, i());
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, j(), 0);
        cva cvaVar = this.g;
        GLES20.glViewport(0, 0, (int) cvaVar.a, (int) cvaVar.b);
        pka pkaVar = (pka) this.r.get(e21Var.h(1));
        if (pkaVar == null) {
            return null;
        }
        GLES20.glUseProgram(pkaVar.a);
        GLES20.glUniformMatrix4fv(pkaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
        GLES20.glUniform1i(pkaVar.d("texture"), 0);
        GLES20.glUniform1i(pkaVar.d("mask"), 1);
        pka.a(pkaVar.d("color"), i);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(3553, j());
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, g());
        if ((e21Var instanceof y11) && this.z != null) {
            GLES20.glUniform1i(pkaVar.d("blured"), 2);
            GLES20.glActiveTexture(33986);
            GLES20.glBindTexture(3553, this.z.c());
        }
        if (e21Var instanceof d21) {
            GLES20.glUniform1i(pkaVar.d("type"), ukaVar.a.n());
            GLES20.glUniform2f(pkaVar.d("resolution"), cvaVar.a, cvaVar.b);
            GLES20.glUniform2f(pkaVar.d("center"), ukaVar.b, ukaVar.c);
            GLES20.glUniform2f(pkaVar.d("radius"), ukaVar.d, ukaVar.e);
            GLES20.glUniform1f(pkaVar.d("thickness"), ukaVar.f);
            GLES20.glUniform1f(pkaVar.d("rounding"), ukaVar.g);
            GLES20.glUniform2f(pkaVar.d("middle"), ukaVar.i, ukaVar.j);
            GLES20.glUniform1f(pkaVar.d("rotation"), ukaVar.h);
            GLES20.glUniform1i(pkaVar.d("fill"), ukaVar.l ? 1 : 0);
            GLES20.glUniform1f(pkaVar.d("arrowTriangleLength"), ukaVar.k);
            GLES20.glUniform1i(pkaVar.d("composite"), 1);
            GLES20.glUniform1i(pkaVar.d("clear"), 0);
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
        tm4 tm4Var = this.a;
        if (tm4Var != null && this.s <= 0) {
            tm4Var.O();
        }
        this.s--;
        ki9 ki9Var = this.e;
        ki9Var.h = 0;
        ki9Var.g = 0.0d;
        ByteBuffer byteBuffer = ki9Var.j;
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
        cva cvaVar = this.g;
        return new RectF(0.0f, 0.0f, cvaVar.a, cvaVar.b);
    }

    public final int g() {
        int i = this.p;
        if (i == 0) {
            int b = mvb.b(this.g);
            this.p = b;
            return b;
        }
        return i;
    }

    public final dq4 h(RectF rectF, boolean z, boolean z2, boolean z3) {
        String str;
        int j;
        mvb mvbVar;
        dq4 dq4Var;
        pka pkaVar;
        int i;
        int j2;
        mvb mvbVar2;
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
        cva cvaVar = this.g;
        GLES20.glViewport(0, 0, (int) cvaVar.a, (int) cvaVar.b);
        Map map = this.r;
        if (map != null) {
            if (z) {
                str = "nonPremultipliedBlit";
            } else if (this.G) {
                str = "maskingBlit";
            } else {
                str = "blit";
            }
            pka pkaVar2 = (pka) map.get(str);
            if (pkaVar2 != null) {
                GLES20.glUseProgram(pkaVar2.a);
                Matrix matrix = new Matrix();
                matrix.preTranslate(-i2, -i3);
                float[] c = swe.c(this.x, swe.a(matrix));
                GLES20.glUniformMatrix4fv(pkaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                if (!z && this.G) {
                    GLES20.glUniform1i(pkaVar2.d("texture"), 1);
                    GLES20.glUniform1i(pkaVar2.d("mask"), 0);
                    GLES20.glUniform1f(pkaVar2.d("preview"), 0.0f);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (mvbVar2 = this.D) != null) {
                        j2 = mvbVar2.c();
                    } else {
                        j2 = j();
                    }
                    GLES20.glBindTexture(3553, j2);
                    GLES20.glActiveTexture(33985);
                    GLES20.glBindTexture(3553, this.l.c());
                } else {
                    GLES20.glUniform1i(pkaVar2.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    if (z2 && (mvbVar = this.D) != null) {
                        j = mvbVar.c();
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
                if (z3 && !z2 && (pkaVar = (pka) this.r.get("videoBlur")) != null && this.F != null) {
                    GLES20.glUseProgram(pkaVar.a);
                    GLES20.glUniformMatrix4fv(pkaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(c));
                    GLES20.glUniform1f(pkaVar.d("flipy"), 0.0f);
                    GLES20.glUniform1i(pkaVar.d("texture"), 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.D.c());
                    GLES20.glTexParameteri(3553, 10241, 9729);
                    GLES20.glUniform1i(pkaVar.d("blured"), 1);
                    GLES20.glActiveTexture(33985);
                    gn0 gn0Var = this.F.m;
                    if (gn0Var != null) {
                        i = gn0Var.s[2];
                    } else {
                        i = -1;
                    }
                    GLES20.glBindTexture(3553, i);
                    GLES20.glUniform1f(pkaVar.d("eraser"), 0.0f);
                    GLES20.glUniform1i(pkaVar.d("mask"), 2);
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
                    dq4Var = new dq4(null, this.u, (byte) 13);
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(this.u);
                    dq4Var = new dq4(createBitmap, null, (byte) 13);
                }
                this.u.rewind();
                int[] iArr = this.t;
                iArr[0] = i4;
                GLES20.glDeleteFramebuffers(1, iArr, 0);
                int[] iArr2 = this.t;
                iArr2[0] = i5;
                GLES20.glDeleteTextures(1, iArr2, 0);
                return dq4Var;
            }
        }
        return null;
    }

    public final int i() {
        if (this.o == 0) {
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            this.o = iArr[0];
            zbf.a();
        }
        return this.o;
    }

    public final int j() {
        mvb mvbVar = this.k;
        if (mvbVar != null) {
            return mvbVar.c();
        }
        return 0;
    }

    public final void k(uka ukaVar) {
        if (ukaVar == null) {
            return;
        }
        this.f.f(new e58(this, ukaVar, (byte) 0));
    }

    public final void l(e98 e98Var, boolean z, boolean z2) {
        int i;
        int i2;
        float a;
        int size;
        double d;
        wo8[] wo8VarArr;
        double d2;
        double d3;
        float atan2;
        wo8 wo8Var;
        float f;
        double d4;
        boolean z3;
        wo8 wo8Var2;
        double d5;
        float f2;
        float f3;
        float f4;
        float f5;
        char c;
        char c2;
        float f6;
        this.b = e98Var;
        if (e98Var != null) {
            GLES20.glBindFramebuffer(36160, i());
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, g(), 0);
            zbf.a();
            RectF rectF = null;
            if (GLES20.glCheckFramebufferStatus(36160) == 36053) {
                cva cvaVar = this.g;
                GLES20.glViewport(0, 0, (int) cvaVar.a, (int) cvaVar.b);
                float f7 = 0.0f;
                if (z) {
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                }
                Map map = this.r;
                if (map != null) {
                    e21 e21Var = e98Var.e;
                    int i3 = 2;
                    pka pkaVar = (pka) map.get(e21Var.h(2));
                    if (pkaVar == null) {
                        return;
                    }
                    GLES20.glUseProgram(pkaVar.a);
                    mvb mvbVar = (mvb) this.j.get(Integer.valueOf(e21Var.k()));
                    if (mvbVar == null) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inScaled = false;
                        mvbVar = new mvb(BitmapFactory.decodeResource(a.b.getResources(), e21Var.k(), options));
                        this.j.put(Integer.valueOf(e21Var.k()), mvbVar);
                    }
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, mvbVar.c());
                    GLES20.glUniformMatrix4fv(pkaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.x));
                    GLES20.glUniform1i(pkaVar.d("texture"), 0);
                    ki9 ki9Var = this.e;
                    if (!z2) {
                        ki9Var.f = this.f.getScaleX();
                    } else {
                        ki9Var.f = 1.0f;
                    }
                    ki9 ki9Var2 = this.e;
                    ki9Var2.a = e98Var.d;
                    ki9Var2.b = e98Var.e.j();
                    if (z2) {
                        a = 1.0f;
                    } else {
                        a = e98Var.e.a();
                    }
                    ki9Var2.c = a;
                    e98Var.e.getClass();
                    ki9Var2.d = 0.0f;
                    ki9Var2.e = e98Var.e.g();
                    Vector vector = e98Var.b;
                    if (vector == null) {
                        size = 0;
                    } else {
                        size = vector.size();
                    }
                    if (size == 0) {
                        i = 0;
                    } else {
                        Vector vector2 = e98Var.b;
                        if (size == 1) {
                            wo8[] wo8VarArr2 = new wo8[vector2.size()];
                            vector2.toArray(wo8VarArr2);
                            wo8 wo8Var3 = wo8VarArr2[0];
                            float f8 = ((ki9Var2.a * ki9Var2.e) * 1.0f) / ki9Var2.f;
                            wo8Var3.getClass();
                            PointF pointF = new PointF((float) wo8Var3.a, (float) wo8Var3.b);
                            if (Math.abs(ki9Var2.d) > 0.0f) {
                                f6 = ki9Var2.d;
                            } else {
                                f6 = 0.0f;
                            }
                            float f9 = ki9Var2.c;
                            ki9Var2.c();
                            ki9Var2.b(1);
                            ki9Var2.a(pointF, f8, f6, f9, 0);
                        } else {
                            int size2 = vector2.size();
                            wo8[] wo8VarArr3 = new wo8[size2];
                            vector2.toArray(wo8VarArr3);
                            ki9Var2.c();
                            int i4 = 0;
                            while (i4 < size2 - 1) {
                                wo8 wo8Var4 = wo8VarArr3[i4];
                                int i5 = i4 + 1;
                                wo8 wo8Var5 = wo8VarArr3[i5];
                                double a2 = wo8Var4.a(wo8Var5);
                                int i6 = size2;
                                double d6 = wo8Var5.a - wo8Var4.a;
                                int i7 = i3;
                                double d7 = wo8Var5.b - wo8Var4.b;
                                double d8 = wo8Var5.c;
                                float f10 = f7;
                                double d9 = d8 - wo8Var4.c;
                                wo8 wo8Var6 = new wo8(1.0d, 1.0d, 0.0d);
                                if (Math.abs(ki9Var2.d) > f10) {
                                    wo8[] wo8VarArr4 = wo8VarArr3;
                                    atan2 = ki9Var2.d;
                                    wo8VarArr = wo8VarArr4;
                                    d = d9;
                                    d2 = d6;
                                    d3 = d8;
                                } else {
                                    d = d9;
                                    wo8VarArr = wo8VarArr3;
                                    d2 = d6;
                                    d3 = d8;
                                    atan2 = (float) Math.atan2(d7, d2);
                                }
                                double d10 = d2;
                                float f11 = (float) ((((ki9Var2.a * d3) * ki9Var2.e) * 1.0d) / ki9Var2.f);
                                double max = Math.max(1.0f, ki9Var2.b * f11);
                                if (a2 > 0.0d) {
                                    double d11 = 1.0d / a2;
                                    wo8Var = new wo8(d10 * d11, d7 * d11, d * d11);
                                } else {
                                    wo8Var = wo8Var6;
                                }
                                float min = Math.min(1.0f, ki9Var2.c * 1.15f);
                                boolean z4 = wo8Var4.d;
                                boolean z5 = wo8Var5.d;
                                wo8[] wo8VarArr5 = wo8VarArr;
                                int i8 = ki9Var2.h;
                                ki9Var2.b((int) Math.ceil((a2 - ki9Var2.g) / max));
                                ByteBuffer byteBuffer = ki9Var2.j;
                                if (byteBuffer != null && i8 >= 0) {
                                    f = f11;
                                    if (i8 < ki9Var2.i) {
                                        byteBuffer.position(i8 * 20);
                                    }
                                } else {
                                    f = f11;
                                }
                                double d12 = ki9Var2.g;
                                wo8 wo8Var7 = new wo8(wo8Var4.a + (wo8Var.a * d12), wo8Var4.b + (wo8Var.b * d12), wo8Var4.c + (wo8Var.c * d12));
                                double d13 = d12;
                                wo8 wo8Var8 = wo8Var7;
                                boolean z6 = true;
                                while (true) {
                                    if (d13 <= a2) {
                                        if (z4) {
                                            f4 = min;
                                        } else {
                                            f4 = ki9Var2.c;
                                        }
                                        d4 = d13;
                                        z3 = z5;
                                        wo8Var2 = wo8Var5;
                                        f2 = f;
                                        double d14 = a2;
                                        float f12 = f4;
                                        f3 = atan2;
                                        wo8 wo8Var9 = wo8Var8;
                                        boolean a3 = ki9Var2.a(new PointF((float) wo8Var8.a, (float) wo8Var8.b), f2, f3, f12, -1);
                                        d5 = d14;
                                        if (!a3) {
                                            z6 = a3;
                                            break;
                                        }
                                        wo8 wo8Var10 = new wo8(wo8Var9.a + (wo8Var.a * max), wo8Var9.b + (wo8Var.b * max), wo8Var9.c + (wo8Var.c * max));
                                        z6 = a3;
                                        f = f2;
                                        atan2 = f3;
                                        z5 = z3;
                                        a2 = d5;
                                        wo8Var8 = wo8Var10;
                                        wo8Var5 = wo8Var2;
                                        d13 = d4 + max;
                                        z4 = false;
                                    } else {
                                        d4 = d13;
                                        z3 = z5;
                                        wo8Var2 = wo8Var5;
                                        d5 = a2;
                                        f2 = f;
                                        f3 = atan2;
                                        break;
                                    }
                                }
                                if (z6 && z3) {
                                    ki9Var2.b(1);
                                    ki9Var2.a(new PointF((float) wo8Var2.a, (float) wo8Var2.b), f2, f3, min, -1);
                                }
                                ki9Var2.g = d4 - d5;
                                size2 = i6;
                                i4 = i5;
                                i3 = i7;
                                f7 = f10;
                                wo8VarArr3 = wo8VarArr5;
                            }
                        }
                        float f13 = f7;
                        int i9 = i3;
                        e98Var.a = ki9Var2.g;
                        rectF = new RectF(f13, f13, f13, f13);
                        int i10 = ki9Var2.h;
                        if (i10 <= 0) {
                            i = 0;
                        } else {
                            int i11 = i10 - 1;
                            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(((i10 << 2) + (i11 << 1)) * 20);
                            allocateDirect.order(ByteOrder.nativeOrder());
                            FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
                            asFloatBuffer.position(0);
                            ByteBuffer byteBuffer2 = ki9Var2.j;
                            if (byteBuffer2 != null && ki9Var2.i > 0) {
                                byteBuffer2.position(0);
                            }
                            int i12 = 0;
                            for (int i13 = 0; i13 < i10; i13++) {
                                float f14 = ki9Var2.j.getFloat();
                                float f15 = ki9Var2.j.getFloat();
                                float f16 = ki9Var2.j.getFloat();
                                float f17 = ki9Var2.j.getFloat();
                                float f18 = ki9Var2.j.getFloat();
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
            tm4 tm4Var = this.a;
            if (tm4Var != null) {
                tm4Var.O();
            }
            RectF rectF3 = this.h;
            if (rectF3 != null) {
                rectF3.union(rectF);
            } else {
                this.h = rectF;
            }
        }
    }

    public final oy m(RectF rectF, boolean z) {
        if (rectF == null || !rectF.setIntersect(rectF, f())) {
            return null;
        }
        Object obj = this.a.b;
        oy oyVar = new oy((ByteBuffer) h(rectF, true, z, false).c, z ? 1 : 0, rectF);
        ((si9) this.a.b).b.b(UUID.randomUUID(), new g58(this, oyVar, (byte) 1));
        return oyVar;
    }

    public final void n(int r19, defpackage.e98 r20, float r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i58.n(int, e98, float):void");
    }

    public final void o(int i, int i2, uka ukaVar, float f) {
        pka pkaVar;
        int currentColor;
        int i3;
        if (ukaVar != null) {
            e21 e21Var = this.i;
            d21 d21Var = ukaVar.a;
            if (d21Var != null && i == this.q) {
                e21Var = d21Var;
            }
            if (e21Var != null && this.f != null && (pkaVar = (pka) this.r.get(e21Var.h(0))) != null) {
                GLES20.glUseProgram(pkaVar.a);
                GLES20.glUniformMatrix4fv(pkaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(this.y));
                GLES20.glUniform1i(pkaVar.d("texture"), 0);
                GLES20.glUniform1i(pkaVar.d("mask"), 1);
                pka.a(pkaVar.d("color"), vo2.o(this.f.getCurrentColor(), (int) (Color.alpha(currentColor) * f)));
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, i);
                GLES20.glActiveTexture(33985);
                GLES20.glBindTexture(3553, i2);
                if (e21Var instanceof d21) {
                    GLES20.glUniform1i(pkaVar.d("type"), ((d21) e21Var).n());
                    int d = pkaVar.d("resolution");
                    cva cvaVar = this.g;
                    GLES20.glUniform2f(d, cvaVar.a, cvaVar.b);
                    GLES20.glUniform2f(pkaVar.d("center"), ukaVar.b, ukaVar.c);
                    GLES20.glUniform2f(pkaVar.d("radius"), ukaVar.d, ukaVar.e);
                    GLES20.glUniform1f(pkaVar.d("thickness"), ukaVar.f);
                    GLES20.glUniform1f(pkaVar.d("rounding"), ukaVar.g);
                    GLES20.glUniform2f(pkaVar.d("middle"), ukaVar.i, ukaVar.j);
                    GLES20.glUniform1f(pkaVar.d("rotation"), ukaVar.h);
                    GLES20.glUniform1i(pkaVar.d("fill"), ukaVar.l ? 1 : 0);
                    GLES20.glUniform1f(pkaVar.d("arrowTriangleLength"), ukaVar.k);
                    GLES20.glUniform1i(pkaVar.d("composite"), 0);
                    int d2 = pkaVar.d("clear");
                    if (ukaVar == this.d) {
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
                zbf.a();
            }
        }
    }

    public final void p(oy oyVar, boolean z) {
        ByteBuffer byteBuffer;
        File file;
        tm4 tm4Var;
        mvb mvbVar;
        if (oyVar != null) {
            try {
                byte[] bArr = new byte[1024];
                byte[] bArr2 = new byte[1024];
                FileInputStream fileInputStream = new FileInputStream((File) oyVar.d);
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
                mf4.g(e, true);
                byteBuffer = null;
            }
            int j = j();
            if (oyVar.b && (mvbVar = this.D) != null) {
                j = mvbVar.c();
            }
            GLES20.glBindTexture(3553, j);
            RectF rectF = (RectF) oyVar.c;
            GLES20.glTexSubImage2D(3553, 0, (int) rectF.left, (int) rectF.top, (int) rectF.width(), (int) ((RectF) oyVar.c).height(), 6408, 5121, byteBuffer);
            if (this.s <= 0 && (tm4Var = this.a) != null) {
                tm4Var.O();
            }
            if (z && (file = (File) oyVar.d) != null) {
                file.delete();
                oyVar.d = null;
            }
        }
    }

    public final void q(e21 e21Var) {
        Bitmap bitmap;
        Bitmap c;
        this.i = e21Var;
        if ((e21Var instanceof y11) && (bitmap = this.A) != null && this.F == null) {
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
            si9 si9Var = this.f;
            if (si9Var != null && (c = si9Var.c(false, false)) != null) {
                canvas.scale(width / c.getWidth(), height / c.getHeight());
                canvas.drawBitmap(c, 0.0f, 0.0f, this.M);
                c.recycle();
            }
            Utilities.stackBlurBitmap(this.C, 8);
            mvb mvbVar = this.z;
            if (mvbVar != null) {
                mvbVar.a(false);
            }
            this.z = new mvb(this.C);
        }
    }
}
