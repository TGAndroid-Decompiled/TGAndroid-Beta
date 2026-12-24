package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class vm0 extends fp9 implements jv5 {
    public final Rect H;
    public final RectF I;
    public Bitmap J;
    public float[] K;
    public int L;
    public int M;
    public float N;
    public boolean O;
    public so9 P;
    public float[] Q;
    public int[] R;
    public short[] S;
    public int T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;
    public final uo9 a;
    public float a0;
    public final lyc b;
    public float b0;
    public final lyc c;
    public float[] c0;
    public final jk9 d;
    public float[] d0;
    public final int e;
    public short[] e0;
    public final float f;
    public int f0;
    public int g0;
    public final boolean h;
    public boolean h0;
    public float[] i0;
    public int j0;
    public float[] k0;
    public int l0;
    public final Paint n = new Paint(3);
    public final Paint r = new Paint(3);
    public final Paint s = new Paint();
    public final Paint w = new Paint();
    public final Paint x;
    public final RectF y;

    public vm0(uo9 uo9Var, lyc lycVar, lyc lycVar2, int i, float f, jk9 jk9Var, boolean z, boolean z2, so9 so9Var) {
        Paint paint = new Paint();
        this.x = paint;
        this.y = new RectF();
        this.H = new Rect();
        this.I = new RectF();
        this.K = new float[32];
        this.N = -1.0f;
        this.Q = new float[128];
        this.R = new int[64];
        this.S = new short[96];
        this.c0 = new float[128];
        this.d0 = new float[128];
        this.e0 = new short[96];
        this.i0 = new float[48];
        this.k0 = new float[32];
        this.a = uo9Var;
        this.b = lycVar;
        this.c = lycVar2;
        this.e = i;
        this.f = f;
        this.d = jk9Var;
        this.h = z;
        this.O = z2;
        this.P = so9Var;
        paint.setColor(-1);
    }

    @Override
    public final void a(zyb zybVar, RectF rectF) {
        zybVar.b = true;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, sp9 sp9Var) {
        int b;
        int M;
        if (t(view)) {
            int i = this.e;
            rect.right = i;
            rect.left = i;
            vp9 W = recyclerView.W(view);
            zo9 adapter = recyclerView.getAdapter();
            if (W != null && adapter != null && (b = W.b()) != -1) {
                if (b == 0) {
                    if (this.h) {
                        M = i;
                    } else {
                        M = cn.M(4.0f);
                    }
                    rect.top = M;
                }
                if (b == adapter.b() - 1) {
                    rect.bottom = i;
                }
            }
        }
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        canvas.save();
        try {
            canvas.clipRect(rectF);
            this.Y = true;
            o(canvas);
        } finally {
            this.Y = false;
            canvas.restore();
        }
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        uo9 uo9Var = this.a;
        if (recyclerView == uo9Var) {
            int sectionsBackgroundColorForDecoration = uo9Var.getSectionsBackgroundColorForDecoration();
            Paint paint = this.s;
            if (paint.getColor() != sectionsBackgroundColorForDecoration) {
                paint.setColor(sectionsBackgroundColorForDecoration);
                this.J = null;
                this.N = -1.0f;
            }
            if (!this.O) {
                o(canvas);
                return;
            }
            int ordinal = this.P.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 3) {
                        l(canvas, 1.0f);
                        o(canvas);
                        return;
                    }
                    this.T = 0;
                    this.U = 0;
                    this.V = 0;
                    this.W = true;
                    l(canvas, 0.0f);
                    o(canvas);
                    this.W = false;
                    int i = this.T;
                    if (i == 0) {
                        return;
                    }
                    canvas.drawVertices(Canvas.VertexMode.TRIANGLES, i, this.Q, 0, null, 0, this.R, 0, this.S, 0, this.V, this.x);
                    return;
                }
                int q = q(1.0f);
                Paint paint2 = this.w;
                paint2.setColor(q);
                canvas.drawRect(0.0f, 0.0f, uo9Var.getWidth(), uo9Var.getHeight(), paint2);
                l(canvas, 0.0f);
                this.X = true;
                o(canvas);
                this.X = false;
                return;
            }
            canvas.drawRect(0.0f, 0.0f, uo9Var.getWidth(), uo9Var.getHeight(), paint);
            o(canvas);
        }
    }

    @Override
    public final void g(android.graphics.Canvas r22, androidx.recyclerview.widget.RecyclerView r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vm0.g(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView):void");
    }

    public final void h(float f, float f2, float f3, float f4, int i) {
        if (f3 > f && f4 > f2) {
            int i2 = this.T;
            int i3 = i2 + 8;
            float[] fArr = this.Q;
            if (i3 > fArr.length) {
                float[] fArr2 = new float[fArr.length << 1];
                System.arraycopy(fArr, 0, fArr2, 0, i2);
                this.Q = fArr2;
            }
            int i4 = this.U;
            int i5 = i4 + 4;
            int[] iArr = this.R;
            if (i5 > iArr.length) {
                int[] iArr2 = new int[iArr.length << 1];
                System.arraycopy(iArr, 0, iArr2, 0, i4);
                this.R = iArr2;
            }
            int i6 = this.V;
            int i7 = i6 + 6;
            short[] sArr = this.S;
            if (i7 > sArr.length) {
                short[] sArr2 = new short[sArr.length << 1];
                System.arraycopy(sArr, 0, sArr2, 0, i6);
                this.S = sArr2;
                sArr = sArr2;
            }
            int i8 = this.U;
            float[] fArr3 = this.Q;
            int i9 = this.T;
            int i10 = i9 + 1;
            this.T = i10;
            fArr3[i9] = f;
            int i11 = i9 + 2;
            this.T = i11;
            fArr3[i10] = f2;
            int i12 = i9 + 3;
            this.T = i12;
            fArr3[i11] = f3;
            int i13 = i9 + 4;
            this.T = i13;
            fArr3[i12] = f2;
            int i14 = i9 + 5;
            this.T = i14;
            fArr3[i13] = f;
            int i15 = i9 + 6;
            this.T = i15;
            fArr3[i14] = f4;
            int i16 = i9 + 7;
            this.T = i16;
            fArr3[i15] = f3;
            this.T = i9 + 8;
            fArr3[i16] = f4;
            int[] iArr3 = this.R;
            int i17 = i8 + 1;
            this.U = i17;
            iArr3[i8] = i;
            int i18 = i8 + 2;
            this.U = i18;
            iArr3[i17] = i;
            int i19 = i8 + 3;
            this.U = i19;
            iArr3[i18] = i;
            this.U = i8 + 4;
            iArr3[i19] = i;
            int i20 = this.V;
            int i21 = i20 + 1;
            this.V = i21;
            sArr[i20] = (short) i8;
            int i22 = i20 + 2;
            this.V = i22;
            short s = (short) i17;
            sArr[i21] = s;
            int i23 = i20 + 3;
            this.V = i23;
            short s2 = (short) i18;
            sArr[i22] = s2;
            int i24 = i20 + 4;
            this.V = i24;
            sArr[i23] = s2;
            int i25 = i20 + 5;
            this.V = i25;
            sArr[i24] = s;
            this.V = i20 + 6;
            sArr[i25] = (short) i19;
        }
    }

    public final void i(float f, float f2, float f3, float f4, Canvas canvas) {
        if (f3 > f && f4 > f2) {
            boolean z = this.W;
            Paint paint = this.s;
            if (z) {
                h(f, f2, f3, f4, paint.getColor());
            } else {
                canvas.drawRect(f, f2, f3, f4, paint);
            }
        }
    }

    public final void j(float f, float f2, float f3, float f4, Canvas canvas) {
        if (f4 <= 0.0f) {
            return;
        }
        float min = Math.min(1.0f, f4) * this.M;
        float f5 = f3 - min;
        k(f, f5, f + min, f3, 2, canvas);
        k(f2 - min, f5, f2, f3, 3, canvas);
    }

    public final void k(float f, float f2, float f3, float f4, int i, Canvas canvas) {
        int i2;
        int i3;
        if ((i & 1) == 0) {
            i2 = 0;
        } else {
            i2 = this.M;
        }
        if (i < 2) {
            i3 = 0;
        } else {
            i3 = this.M;
        }
        boolean z = this.h0;
        int i4 = this.M;
        if (z) {
            float f5 = i2;
            float f6 = i3;
            float f7 = i2 + i4;
            float f8 = i3 + i4;
            int i5 = this.f0;
            int i6 = i5 + 8;
            float[] fArr = this.c0;
            if (i6 > fArr.length) {
                int length = fArr.length << 1;
                float[] fArr2 = new float[length];
                float[] fArr3 = new float[length];
                System.arraycopy(fArr, 0, fArr2, 0, i5);
                System.arraycopy(this.d0, 0, fArr3, 0, this.f0);
                this.c0 = fArr2;
                this.d0 = fArr3;
            }
            int i7 = this.g0;
            int i8 = i7 + 6;
            short[] sArr = this.e0;
            if (i8 > sArr.length) {
                short[] sArr2 = new short[sArr.length << 1];
                System.arraycopy(sArr, 0, sArr2, 0, i7);
                this.e0 = sArr2;
                sArr = sArr2;
            }
            int i9 = this.f0;
            int i10 = i9 >> 1;
            float[] fArr4 = this.c0;
            fArr4[i9] = f;
            float[] fArr5 = this.d0;
            int i11 = i9 + 1;
            this.f0 = i11;
            fArr5[i9] = f5;
            fArr4[i11] = f2;
            int i12 = i9 + 2;
            this.f0 = i12;
            fArr5[i11] = f6;
            fArr4[i12] = f3;
            int i13 = i9 + 3;
            this.f0 = i13;
            fArr5[i12] = f7;
            fArr4[i13] = f2;
            int i14 = i9 + 4;
            this.f0 = i14;
            fArr5[i13] = f6;
            fArr4[i14] = f;
            int i15 = i9 + 5;
            this.f0 = i15;
            fArr5[i14] = f5;
            fArr4[i15] = f4;
            int i16 = i9 + 6;
            this.f0 = i16;
            fArr5[i15] = f8;
            fArr4[i16] = f3;
            int i17 = i9 + 7;
            this.f0 = i17;
            fArr5[i16] = f7;
            fArr4[i17] = f4;
            this.f0 = i9 + 8;
            fArr5[i17] = f8;
            int i18 = this.g0;
            int i19 = i18 + 1;
            this.g0 = i19;
            sArr[i18] = (short) i10;
            int i20 = i18 + 2;
            this.g0 = i20;
            short s = (short) (i10 + 1);
            sArr[i19] = s;
            int i21 = i18 + 3;
            this.g0 = i21;
            short s2 = (short) (i10 + 2);
            sArr[i20] = s2;
            int i22 = i18 + 4;
            this.g0 = i22;
            sArr[i21] = s2;
            int i23 = i18 + 5;
            this.g0 = i23;
            sArr[i22] = s;
            this.g0 = i18 + 6;
            sArr[i23] = (short) (i10 + 3);
            return;
        }
        Rect rect = this.H;
        rect.set(i2, i3, i2 + i4, i4 + i3);
        RectF rectF = this.I;
        rectF.set(f, f2, f3, f4);
        canvas.drawBitmap(this.J, rect, rectF, this.n);
    }

    public final void l(Canvas canvas, float f) {
        float f2;
        float f3;
        vm0 vm0Var;
        float f4;
        float f5;
        uo9 uo9Var = this.a;
        float width = uo9Var.getWidth();
        float height = uo9Var.getHeight();
        int paddingLeft = uo9Var.getPaddingLeft();
        int i = this.e;
        float max = Math.max(0.0f, Math.min(width, paddingLeft + i));
        float z = xyb.z(width - uo9Var.getPaddingRight(), i, width, max);
        if (max >= z) {
            i(0.0f, 0.0f, width, height, canvas);
            return;
        }
        this.L = 0;
        this.a0 = max;
        this.b0 = z;
        this.Z = true;
        try {
            o(canvas);
            this.Z = false;
            int i2 = 2;
            for (int i3 = 2; i3 < this.L; i3 += 2) {
                float[] fArr = this.K;
                float f6 = fArr[i3];
                float f7 = fArr[i3 + 1];
                int i4 = i3 - 2;
                while (i4 >= 0) {
                    float[] fArr2 = this.K;
                    float f8 = fArr2[i4];
                    if (f8 > f6) {
                        fArr2[i4 + 2] = f8;
                        fArr2[i4 + 3] = fArr2[i4 + 1];
                        i4 -= 2;
                    }
                }
                float[] fArr3 = this.K;
                fArr3[i4 + 2] = f6;
                fArr3[i4 + 3] = f7;
            }
            int i5 = 0;
            for (int i6 = 0; i6 < this.L; i6 += 2) {
                float max2 = Math.max(0.0f, this.K[i6]);
                float min = Math.min(height, this.K[i6 + 1]);
                if (min > max2) {
                    if (i5 > 0) {
                        float[] fArr4 = this.K;
                        int i7 = i5 - 1;
                        float f9 = fArr4[i7];
                        if (max2 <= f9) {
                            fArr4[i7] = Math.max(f9, min);
                        }
                    }
                    float[] fArr5 = this.K;
                    int i8 = i5 + 1;
                    fArr5[i5] = max2;
                    i5 += 2;
                    fArr5[i8] = min;
                }
            }
            this.L = i5;
            if (i5 == 0) {
                i(0.0f, 0.0f, width, height, canvas);
                return;
            }
            float[] fArr6 = this.K;
            float f10 = fArr6[0];
            float f11 = fArr6[i5 - 1];
            int i9 = (f10 > 0.0f ? 1 : (f10 == 0.0f ? 0 : -1));
            if (i9 > 0) {
                i(0.0f, 0.0f, width, Math.min(height, f10 + f), canvas);
            }
            int i10 = (f11 > height ? 1 : (f11 == height ? 0 : -1));
            if (i10 < 0) {
                i(0.0f, Math.max(0.0f, f11 - f), width, height, canvas);
            }
            if (i9 > 0) {
                f2 = f10;
            } else {
                f2 = 0.0f;
            }
            if (i10 < 0) {
                f3 = f11;
            } else {
                f3 = height;
            }
            if (f3 > f2) {
                i(0.0f, f2, Math.min(width, max + f), f3, canvas);
                vm0Var = this;
                vm0Var.i(Math.max(0.0f, z - f), f2, width, f3, canvas);
            } else {
                vm0Var = this;
            }
            while (i2 < vm0Var.L) {
                float[] fArr7 = vm0Var.K;
                float f12 = fArr7[i2 - 1];
                float f13 = fArr7[i2];
                if (f13 > f12) {
                    float max3 = Math.max(0.0f, f12 - f);
                    float min2 = Math.min(height, f13 + f);
                    f4 = z;
                    f5 = max;
                    vm0Var.i(f5, max3, f4, min2, canvas);
                } else {
                    f4 = z;
                    f5 = max;
                }
                i2 += 2;
                max = f5;
                z = f4;
            }
        } catch (Throwable th) {
            this.Z = false;
            throw th;
        }
    }

    public final void m(Canvas canvas, View view, View view2, boolean z, boolean z2) {
        float f;
        float f2;
        if (view != null && view2 != null) {
            float f3 = 0.0f;
            if (view2 instanceof p96) {
                f = ((p96) view2).getBottomInfoMargin();
            } else {
                f = 0.0f;
            }
            float left = view.getLeft();
            float f4 = this.f;
            uo9 uo9Var = this.a;
            float sectionsOverscanTop = (-f4) - uo9Var.getSectionsOverscanTop();
            float D1 = uo9.D1(view);
            if (z) {
                f2 = f4;
            } else {
                f2 = 0.0f;
            }
            float max = Math.max(sectionsOverscanTop, D1 - f2);
            float right = view.getRight();
            float height = uo9Var.getHeight() - (-f4);
            float N0 = uo9.N0(view2);
            if (z2) {
                f3 = f4;
            }
            float min = Math.min(height, (N0 + f3) - f);
            RectF rectF = this.y;
            rectF.set(left, max, right, min);
            if (rectF.bottom >= rectF.top) {
                n(canvas, rectF, view.getAlpha());
            }
        }
    }

    public final void n(Canvas canvas, RectF rectF, float f) {
        Float valueOf = Float.valueOf(0.0f);
        if (this.Z) {
            if (this.O && rectF.left <= this.a0 && rectF.right >= this.b0) {
                float f2 = rectF.top;
                float f3 = rectF.bottom;
                if (f3 > f2) {
                    int i = this.L;
                    int i2 = i + 2;
                    float[] fArr = this.K;
                    if (i2 > fArr.length) {
                        float[] fArr2 = new float[fArr.length << 1];
                        System.arraycopy(fArr, 0, fArr2, 0, i);
                        this.K = fArr2;
                        fArr = fArr2;
                    }
                    int i3 = this.L;
                    int i4 = i3 + 1;
                    this.L = i4;
                    fArr[i3] = f2;
                    this.L = i3 + 2;
                    fArr[i4] = f3;
                    return;
                }
                return;
            }
            return;
        }
        boolean z = this.Y;
        Paint paint = this.w;
        if (z) {
            int sectionColorForDecoration = this.a.getSectionColorForDecoration();
            paint.setColor(or2.p(sectionColorForDecoration, Math.round(Math.max(0.0f, Math.min(1.0f, f)) * Color.alpha(sectionColorForDecoration))));
            float f4 = this.f;
            canvas.drawRoundRect(rectF, f4, f4, paint);
        } else if (this.O) {
            paint.setColor(q(f));
            if (this.X && f >= 1.0f) {
                return;
            }
            if (this.W) {
                h(rectF.left, rectF.top, rectF.right, rectF.bottom, paint.getColor());
            } else {
                canvas.drawRect(rectF, paint);
            }
        } else {
            this.d.m(canvas, rectF, valueOf, valueOf, Float.valueOf(f));
        }
    }

    public final void o(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vm0.o(android.graphics.Canvas):void");
    }

    public final void p(float f, float f2, float f3, float f4, Canvas canvas) {
        if (f4 <= 0.0f) {
            return;
        }
        float min = Math.min(1.0f, f4) * this.M;
        float f5 = f3 + min;
        k(f, f3, f + min, f5, 0, canvas);
        k(f2 - min, f3, f2, f5, 1, canvas);
    }

    public final int q(float f) {
        int sectionColorForDecoration = this.a.getSectionColorForDecoration();
        return or2.l(or2.p(sectionColorForDecoration, Math.round(Math.max(0.0f, Math.min(1.0f, f)) * Color.alpha(sectionColorForDecoration))), this.s.getColor());
    }

    public final boolean r(int i, View view) {
        if (view != null && i <= 0) {
            zo9 adapter = this.a.getAdapter();
            int U = RecyclerView.U(view);
            if (adapter != null && U > 0) {
                if (((Boolean) this.c.a(Integer.valueOf(adapter.d(U - 1)))).booleanValue()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean s(int i, View view) {
        if (view != null) {
            uo9 uo9Var = this.a;
            if (i >= uo9Var.getChildCount() - 1) {
                zo9 adapter = uo9Var.getAdapter();
                int U = RecyclerView.U(view);
                if (adapter != null && U >= 0 && U < adapter.b() - 1) {
                    if (((Boolean) this.c.a(Integer.valueOf(adapter.d(U + 1)))).booleanValue()) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final boolean t(View view) {
        return ((Boolean) this.b.a(view)).booleanValue();
    }

    public final boolean u(int i) {
        uo9 uo9Var = this.a;
        zo9 adapter = uo9Var.getAdapter();
        if (i >= 0 && adapter != null && i < adapter.b()) {
            View b1 = uo9Var.b1(i);
            if (b1 != null) {
                if (t(b1) && !uo9Var.o1(i)) {
                    return true;
                }
                return false;
            }
            if (((Boolean) this.c.a(Integer.valueOf(adapter.d(i)))).booleanValue() && !uo9Var.o1(i)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
