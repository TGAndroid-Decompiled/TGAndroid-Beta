package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
public final class il0 extends mi9 implements vp5 {
    public final Rect E;
    public final RectF F;
    public Bitmap G;
    public float[] H;
    public int I;
    public int J;
    public float K;
    public boolean L;
    public zh9 M;
    public float[] N;
    public int[] O;
    public short[] P;
    public int Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public boolean V;
    public boolean W;
    public float X;
    public float Y;
    public float[] Z;
    public final bi9 a;
    public float[] a0;
    public final dqc b;
    public short[] b0;
    public final dqc c;
    public int c0;
    public final gh9 d;
    public int d0;
    public final int e;
    public boolean e0;
    public final float f;
    public float[] f0;
    public int g0;
    public final boolean h;
    public float[] h0;
    public int i0;
    public final Paint n = new Paint(3);
    public final Paint r = new Paint(3);
    public final Paint s = new Paint();
    public final Paint w = new Paint();
    public final Paint x;
    public final RectF y;

    public il0(bi9 bi9Var, dqc dqcVar, dqc dqcVar2, int i, float f, gh9 gh9Var, boolean z, boolean z2, zh9 zh9Var) {
        Paint paint = new Paint();
        this.x = paint;
        this.y = new RectF();
        this.E = new Rect();
        this.F = new RectF();
        this.H = new float[32];
        this.K = -1.0f;
        this.N = new float[128];
        this.O = new int[64];
        this.P = new short[96];
        this.Z = new float[128];
        this.a0 = new float[128];
        this.b0 = new short[96];
        this.f0 = new float[48];
        this.h0 = new float[32];
        this.a = bi9Var;
        this.b = dqcVar;
        this.c = dqcVar2;
        this.e = i;
        this.f = f;
        this.d = gh9Var;
        this.h = z;
        this.L = z2;
        this.M = zh9Var;
        paint.setColor(-1);
    }

    @Override
    public final void a(erb erbVar, RectF rectF) {
        erbVar.b = true;
    }

    @Override
    public final void d(Rect rect, View view, RecyclerView recyclerView, zi9 zi9Var) {
        int b;
        int M;
        if (t(view)) {
            int i = this.e;
            rect.right = i;
            rect.left = i;
            cj9 W = recyclerView.W(view);
            gi9 adapter = recyclerView.getAdapter();
            if (W != null && adapter != null && (b = W.b()) != -1) {
                if (b == 0) {
                    if (this.h) {
                        M = i;
                    } else {
                        M = bm.M(4.0f);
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
            this.V = true;
            o(canvas);
        } finally {
            this.V = false;
            canvas.restore();
        }
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        bi9 bi9Var = this.a;
        if (recyclerView == bi9Var) {
            int sectionsBackgroundColorForDecoration = bi9Var.getSectionsBackgroundColorForDecoration();
            Paint paint = this.s;
            if (paint.getColor() != sectionsBackgroundColorForDecoration) {
                paint.setColor(sectionsBackgroundColorForDecoration);
                this.G = null;
                this.K = -1.0f;
            }
            if (!this.L) {
                o(canvas);
                return;
            }
            int ordinal = this.M.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 3) {
                        l(canvas, 1.0f);
                        o(canvas);
                        return;
                    }
                    this.Q = 0;
                    this.R = 0;
                    this.S = 0;
                    this.T = true;
                    l(canvas, 0.0f);
                    o(canvas);
                    this.T = false;
                    int i = this.Q;
                    if (i == 0) {
                        return;
                    }
                    canvas.drawVertices(Canvas.VertexMode.TRIANGLES, i, this.N, 0, null, 0, this.O, 0, this.P, 0, this.S, this.x);
                    return;
                }
                int q = q(1.0f);
                Paint paint2 = this.w;
                paint2.setColor(q);
                canvas.drawRect(0.0f, 0.0f, bi9Var.getWidth(), bi9Var.getHeight(), paint2);
                l(canvas, 0.0f);
                this.U = true;
                o(canvas);
                this.U = false;
                return;
            }
            canvas.drawRect(0.0f, 0.0f, bi9Var.getWidth(), bi9Var.getHeight(), paint);
            o(canvas);
        }
    }

    @Override
    public final void g(android.graphics.Canvas r22, androidx.recyclerview.widget.RecyclerView r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.il0.g(android.graphics.Canvas, androidx.recyclerview.widget.RecyclerView):void");
    }

    public final void h(float f, float f2, float f3, float f4, int i) {
        if (f3 > f && f4 > f2) {
            int i2 = this.Q;
            int i3 = i2 + 8;
            float[] fArr = this.N;
            if (i3 > fArr.length) {
                float[] fArr2 = new float[fArr.length << 1];
                System.arraycopy(fArr, 0, fArr2, 0, i2);
                this.N = fArr2;
            }
            int i4 = this.R;
            int i5 = i4 + 4;
            int[] iArr = this.O;
            if (i5 > iArr.length) {
                int[] iArr2 = new int[iArr.length << 1];
                System.arraycopy(iArr, 0, iArr2, 0, i4);
                this.O = iArr2;
            }
            int i6 = this.S;
            int i7 = i6 + 6;
            short[] sArr = this.P;
            if (i7 > sArr.length) {
                short[] sArr2 = new short[sArr.length << 1];
                System.arraycopy(sArr, 0, sArr2, 0, i6);
                this.P = sArr2;
                sArr = sArr2;
            }
            int i8 = this.R;
            float[] fArr3 = this.N;
            int i9 = this.Q;
            int i10 = i9 + 1;
            this.Q = i10;
            fArr3[i9] = f;
            int i11 = i9 + 2;
            this.Q = i11;
            fArr3[i10] = f2;
            int i12 = i9 + 3;
            this.Q = i12;
            fArr3[i11] = f3;
            int i13 = i9 + 4;
            this.Q = i13;
            fArr3[i12] = f2;
            int i14 = i9 + 5;
            this.Q = i14;
            fArr3[i13] = f;
            int i15 = i9 + 6;
            this.Q = i15;
            fArr3[i14] = f4;
            int i16 = i9 + 7;
            this.Q = i16;
            fArr3[i15] = f3;
            this.Q = i9 + 8;
            fArr3[i16] = f4;
            int[] iArr3 = this.O;
            int i17 = i8 + 1;
            this.R = i17;
            iArr3[i8] = i;
            int i18 = i8 + 2;
            this.R = i18;
            iArr3[i17] = i;
            int i19 = i8 + 3;
            this.R = i19;
            iArr3[i18] = i;
            this.R = i8 + 4;
            iArr3[i19] = i;
            int i20 = this.S;
            int i21 = i20 + 1;
            this.S = i21;
            sArr[i20] = (short) i8;
            int i22 = i20 + 2;
            this.S = i22;
            short s = (short) i17;
            sArr[i21] = s;
            int i23 = i20 + 3;
            this.S = i23;
            short s2 = (short) i18;
            sArr[i22] = s2;
            int i24 = i20 + 4;
            this.S = i24;
            sArr[i23] = s2;
            int i25 = i20 + 5;
            this.S = i25;
            sArr[i24] = s;
            this.S = i20 + 6;
            sArr[i25] = (short) i19;
        }
    }

    public final void i(float f, float f2, float f3, float f4, Canvas canvas) {
        if (f3 > f && f4 > f2) {
            boolean z = this.T;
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
        float min = Math.min(1.0f, f4) * this.J;
        float f5 = f3 - min;
        k(canvas, 2, f, f5, f + min, f3);
        k(canvas, 3, f2 - min, f5, f2, f3);
    }

    public final void k(Canvas canvas, int i, float f, float f2, float f3, float f4) {
        int i2;
        int i3;
        if ((i & 1) == 0) {
            i2 = 0;
        } else {
            i2 = this.J;
        }
        if (i < 2) {
            i3 = 0;
        } else {
            i3 = this.J;
        }
        boolean z = this.e0;
        int i4 = this.J;
        if (z) {
            float f5 = i2;
            float f6 = i3;
            float f7 = i2 + i4;
            float f8 = i3 + i4;
            int i5 = this.c0;
            int i6 = i5 + 8;
            float[] fArr = this.Z;
            if (i6 > fArr.length) {
                int length = fArr.length << 1;
                float[] fArr2 = new float[length];
                float[] fArr3 = new float[length];
                System.arraycopy(fArr, 0, fArr2, 0, i5);
                System.arraycopy(this.a0, 0, fArr3, 0, this.c0);
                this.Z = fArr2;
                this.a0 = fArr3;
            }
            int i7 = this.d0;
            int i8 = i7 + 6;
            short[] sArr = this.b0;
            if (i8 > sArr.length) {
                short[] sArr2 = new short[sArr.length << 1];
                System.arraycopy(sArr, 0, sArr2, 0, i7);
                this.b0 = sArr2;
                sArr = sArr2;
            }
            int i9 = this.c0;
            int i10 = i9 >> 1;
            float[] fArr4 = this.Z;
            fArr4[i9] = f;
            float[] fArr5 = this.a0;
            int i11 = i9 + 1;
            this.c0 = i11;
            fArr5[i9] = f5;
            fArr4[i11] = f2;
            int i12 = i9 + 2;
            this.c0 = i12;
            fArr5[i11] = f6;
            fArr4[i12] = f3;
            int i13 = i9 + 3;
            this.c0 = i13;
            fArr5[i12] = f7;
            fArr4[i13] = f2;
            int i14 = i9 + 4;
            this.c0 = i14;
            fArr5[i13] = f6;
            fArr4[i14] = f;
            int i15 = i9 + 5;
            this.c0 = i15;
            fArr5[i14] = f5;
            fArr4[i15] = f4;
            int i16 = i9 + 6;
            this.c0 = i16;
            fArr5[i15] = f8;
            fArr4[i16] = f3;
            int i17 = i9 + 7;
            this.c0 = i17;
            fArr5[i16] = f7;
            fArr4[i17] = f4;
            this.c0 = i9 + 8;
            fArr5[i17] = f8;
            int i18 = this.d0;
            int i19 = i18 + 1;
            this.d0 = i19;
            sArr[i18] = (short) i10;
            int i20 = i18 + 2;
            this.d0 = i20;
            short s = (short) (i10 + 1);
            sArr[i19] = s;
            int i21 = i18 + 3;
            this.d0 = i21;
            short s2 = (short) (i10 + 2);
            sArr[i20] = s2;
            int i22 = i18 + 4;
            this.d0 = i22;
            sArr[i21] = s2;
            int i23 = i18 + 5;
            this.d0 = i23;
            sArr[i22] = s;
            this.d0 = i18 + 6;
            sArr[i23] = (short) (i10 + 3);
            return;
        }
        Rect rect = this.E;
        rect.set(i2, i3, i2 + i4, i4 + i3);
        RectF rectF = this.F;
        rectF.set(f, f2, f3, f4);
        canvas.drawBitmap(this.G, rect, rectF, this.n);
    }

    public final void l(Canvas canvas, float f) {
        float f2;
        float f3;
        il0 il0Var;
        float f4;
        float f5;
        bi9 bi9Var = this.a;
        float width = bi9Var.getWidth();
        float height = bi9Var.getHeight();
        int paddingLeft = bi9Var.getPaddingLeft();
        int i = this.e;
        float max = Math.max(0.0f, Math.min(width, paddingLeft + i));
        float max2 = Math.max(max, Math.min(width, (width - bi9Var.getPaddingRight()) - i));
        if (max >= max2) {
            i(0.0f, 0.0f, width, height, canvas);
            return;
        }
        this.I = 0;
        this.X = max;
        this.Y = max2;
        this.W = true;
        try {
            o(canvas);
            this.W = false;
            int i2 = 2;
            for (int i3 = 2; i3 < this.I; i3 += 2) {
                float[] fArr = this.H;
                float f6 = fArr[i3];
                float f7 = fArr[i3 + 1];
                int i4 = i3 - 2;
                while (i4 >= 0) {
                    float[] fArr2 = this.H;
                    float f8 = fArr2[i4];
                    if (f8 > f6) {
                        fArr2[i4 + 2] = f8;
                        fArr2[i4 + 3] = fArr2[i4 + 1];
                        i4 -= 2;
                    }
                }
                float[] fArr3 = this.H;
                fArr3[i4 + 2] = f6;
                fArr3[i4 + 3] = f7;
            }
            int i5 = 0;
            for (int i6 = 0; i6 < this.I; i6 += 2) {
                float max3 = Math.max(0.0f, this.H[i6]);
                float min = Math.min(height, this.H[i6 + 1]);
                if (min > max3) {
                    if (i5 > 0) {
                        float[] fArr4 = this.H;
                        int i7 = i5 - 1;
                        float f9 = fArr4[i7];
                        if (max3 <= f9) {
                            fArr4[i7] = Math.max(f9, min);
                        }
                    }
                    float[] fArr5 = this.H;
                    int i8 = i5 + 1;
                    fArr5[i5] = max3;
                    i5 += 2;
                    fArr5[i8] = min;
                }
            }
            this.I = i5;
            if (i5 == 0) {
                i(0.0f, 0.0f, width, height, canvas);
                return;
            }
            float[] fArr6 = this.H;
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
                il0Var = this;
                il0Var.i(Math.max(0.0f, max2 - f), f2, width, f3, canvas);
            } else {
                il0Var = this;
            }
            while (i2 < il0Var.I) {
                float[] fArr7 = il0Var.H;
                float f12 = fArr7[i2 - 1];
                float f13 = fArr7[i2];
                if (f13 > f12) {
                    float max4 = Math.max(0.0f, f12 - f);
                    float min2 = Math.min(height, f13 + f);
                    f4 = max2;
                    f5 = max;
                    il0Var.i(f5, max4, f4, min2, canvas);
                } else {
                    f4 = max2;
                    f5 = max;
                }
                i2 += 2;
                max = f5;
                max2 = f4;
            }
        } catch (Throwable th) {
            this.W = false;
            throw th;
        }
    }

    public final void m(Canvas canvas, View view, View view2, boolean z, boolean z2) {
        float f;
        float f2;
        if (view != null && view2 != null) {
            float f3 = 0.0f;
            if (view2 instanceof n36) {
                f = ((n36) view2).getBottomInfoMargin();
            } else {
                f = 0.0f;
            }
            float left = view.getLeft();
            float f4 = this.f;
            bi9 bi9Var = this.a;
            float sectionsOverscanTop = (-f4) - bi9Var.getSectionsOverscanTop();
            float D1 = bi9.D1(view);
            if (z) {
                f2 = f4;
            } else {
                f2 = 0.0f;
            }
            float max = Math.max(sectionsOverscanTop, D1 - f2);
            float right = view.getRight();
            float height = bi9Var.getHeight() - (-f4);
            float N0 = bi9.N0(view2);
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
        if (this.W) {
            if (this.L && rectF.left <= this.X && rectF.right >= this.Y) {
                float f2 = rectF.top;
                float f3 = rectF.bottom;
                if (f3 > f2) {
                    int i = this.I;
                    int i2 = i + 2;
                    float[] fArr = this.H;
                    if (i2 > fArr.length) {
                        float[] fArr2 = new float[fArr.length << 1];
                        System.arraycopy(fArr, 0, fArr2, 0, i);
                        this.H = fArr2;
                        fArr = fArr2;
                    }
                    int i3 = this.I;
                    int i4 = i3 + 1;
                    this.I = i4;
                    fArr[i3] = f2;
                    this.I = i3 + 2;
                    fArr[i4] = f3;
                    return;
                }
                return;
            }
            return;
        }
        boolean z = this.V;
        Paint paint = this.w;
        if (z) {
            int sectionColorForDecoration = this.a.getSectionColorForDecoration();
            paint.setColor(fp2.p(sectionColorForDecoration, Math.round(Math.max(0.0f, Math.min(1.0f, f)) * Color.alpha(sectionColorForDecoration))));
            float f4 = this.f;
            canvas.drawRoundRect(rectF, f4, f4, paint);
        } else if (this.L) {
            paint.setColor(q(f));
            if (this.U && f >= 1.0f) {
                return;
            }
            if (this.T) {
                h(rectF.left, rectF.top, rectF.right, rectF.bottom, paint.getColor());
            } else {
                canvas.drawRect(rectF, paint);
            }
        } else {
            this.d.j(canvas, rectF, valueOf, valueOf, Float.valueOf(f));
        }
    }

    public final void o(android.graphics.Canvas r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.il0.o(android.graphics.Canvas):void");
    }

    public final void p(float f, float f2, float f3, float f4, Canvas canvas) {
        if (f4 <= 0.0f) {
            return;
        }
        float min = Math.min(1.0f, f4) * this.J;
        float f5 = f3 + min;
        k(canvas, 0, f, f3, f + min, f5);
        k(canvas, 1, f2 - min, f3, f2, f5);
    }

    public final int q(float f) {
        int sectionColorForDecoration = this.a.getSectionColorForDecoration();
        return fp2.l(fp2.p(sectionColorForDecoration, Math.round(Math.max(0.0f, Math.min(1.0f, f)) * Color.alpha(sectionColorForDecoration))), this.s.getColor());
    }

    public final boolean r(int i, View view) {
        if (view != null && i <= 0) {
            gi9 adapter = this.a.getAdapter();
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
            bi9 bi9Var = this.a;
            if (i >= bi9Var.getChildCount() - 1) {
                gi9 adapter = bi9Var.getAdapter();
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
        bi9 bi9Var = this.a;
        gi9 adapter = bi9Var.getAdapter();
        if (i >= 0 && adapter != null && i < adapter.b()) {
            View b1 = bi9Var.b1(i);
            if (b1 != null) {
                if (t(b1) && !bi9Var.o1(i)) {
                    return true;
                }
                return false;
            }
            if (((Boolean) this.c.a(Integer.valueOf(adapter.d(i)))).booleanValue() && !bi9Var.o1(i)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
