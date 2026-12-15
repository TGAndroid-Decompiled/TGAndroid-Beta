package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class uc8 extends View implements xxb {
    public final ayb a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public tc8[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public zmc w;
    public tc8 x;

    public uc8(int i, int i2, ayb aybVar, Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.h = new int[]{5, 3, 1, 0, 2, 4, 6, -1};
        this.n = new Paint(1);
        this.r = true;
        this.s = 0;
        this.c = i;
        this.d = i2;
        this.a = aybVar;
    }

    public final void a(int i, boolean z) {
        boolean z2;
        this.s = i;
        if (this.f != null) {
            int i2 = 0;
            while (true) {
                tc8[] tc8VarArr = this.f;
                if (i2 < tc8VarArr.length) {
                    tc8 tc8Var = tc8VarArr[i2];
                    if (tc8Var.o == i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    tc8Var.m = z2;
                    if (!z) {
                        tc8Var.n.f(z2, true);
                    }
                    tc8Var.r.invalidate();
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.f != null) {
            int i = 0;
            while (true) {
                tc8[] tc8VarArr = this.f;
                if (i >= tc8VarArr.length) {
                    break;
                }
                tc8VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int u0 = eyb.u0(eyb.X6, this.a);
            Paint paint = this.n;
            paint.setColor(u0);
            canvas.drawRect(bm.M(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - bm.M(21.0f), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uc8.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public int getColorId() {
        return this.s;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        cj7 cj7Var;
        int size;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        int size2 = View.MeasureSpec.getSize(i);
        mj7 s1 = mj7.s1(this.d);
        byte b = this.c;
        if (b == 1) {
            cj7Var = s1.H3;
        } else {
            cj7Var = s1.I3;
        }
        if (cj7Var == null) {
            size = 0;
        } else {
            size = cj7Var.c.size();
        }
        int i5 = 8;
        byte b2 = 2;
        if (b == 2) {
            size = 8;
        }
        if (b != 2 && b == 1) {
            i5 = 7;
        }
        float f = size2;
        float f2 = i5;
        float f3 = i5 + 1;
        float min = Math.min(bm.M(54.0f), f / ((f3 * 0.28947f) + f2));
        float min2 = Math.min(0.28947f * min, bm.M(8.0f));
        float min3 = Math.min(0.31578946f * min, bm.M(11.33f));
        boolean z3 = true;
        setMeasuredDimension(size2, (int) (((i3 + 1) * min3) + ((size / i5) * min)));
        tc8[] tc8VarArr = this.f;
        if (tc8VarArr == null || tc8VarArr.length != size) {
            this.f = new tc8[size];
            int i6 = 0;
            while (i6 < size) {
                this.f[i6] = new tc8(this);
                if (b == b2) {
                    tc8 tc8Var = this.f[i6];
                    int i7 = this.h[i6];
                    tc8Var.o = i7;
                    if (i7 < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tc8Var.h = z;
                    if (i7 < 0) {
                        i4 = eyb.W7;
                    } else {
                        int[] iArr = eyb.l8;
                        i4 = iArr[i7 % iArr.length];
                    }
                    int u0 = eyb.u0(i4, this.a);
                    tc8Var.g = false;
                    tc8Var.f = false;
                    tc8Var.a.setColor(u0);
                } else if (cj7Var != null) {
                    ArrayList arrayList = cj7Var.c;
                    if (i6 >= 0 && i6 < arrayList.size()) {
                        this.f[i6].o = ((bj7) arrayList.get(i6)).c;
                        this.f[i6].b((bj7) arrayList.get(i6));
                    }
                }
                i6++;
                b2 = 2;
            }
        }
        float f4 = ((f - ((f3 * min2) + (f2 * min))) / 2.0f) + min2;
        if (this.f != null) {
            int i8 = 0;
            float f5 = f4;
            float f6 = min3;
            while (i8 < this.f.length) {
                RectF rectF = bm.P;
                rectF.set(f5, f6, f5 + min, f6 + min);
                this.f[i8].p.set(rectF);
                rectF.inset((-min2) / 2.0f, (-min3) / 2.0f);
                this.f[i8].q.set(rectF);
                tc8 tc8Var2 = this.f[i8];
                if (tc8Var2.o == this.s) {
                    z2 = z3;
                } else {
                    z2 = false;
                }
                tc8Var2.m = z2;
                boolean z4 = z3;
                tc8Var2.n.f(z2, z4);
                tc8Var2.r.invalidate();
                if (i8 % i5 == i5 - 1) {
                    f6 += min + min3;
                    f5 = f4;
                } else {
                    f5 = min + min2 + f5;
                }
                i8++;
                z3 = z4;
            }
        }
    }

    public void setCloseAsLock(boolean z) {
        this.e = z;
    }

    public void setDivider(boolean z) {
        this.r = z;
        invalidate();
    }

    public void setOnColorClick(zmc zmcVar) {
        this.w = zmcVar;
    }

    @Override
    public final void updateColors() {
        cj7 cj7Var;
        boolean z;
        int i;
        if (this.f == null) {
            return;
        }
        mj7 s1 = mj7.s1(this.d);
        byte b = this.c;
        if (b == 1) {
            cj7Var = s1.H3;
        } else {
            cj7Var = s1.I3;
        }
        int i2 = 0;
        while (true) {
            tc8[] tc8VarArr = this.f;
            if (i2 < tc8VarArr.length) {
                ayb aybVar = this.a;
                int[] iArr = this.h;
                if (b == 2) {
                    tc8 tc8Var = tc8VarArr[i2];
                    int i3 = iArr[i2];
                    tc8Var.o = i3;
                    if (i3 < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tc8Var.h = z;
                    if (i3 < 0) {
                        i = eyb.W7;
                    } else {
                        int[] iArr2 = eyb.l8;
                        i = iArr2[i3 % iArr2.length];
                    }
                    int u0 = eyb.u0(i, aybVar);
                    tc8Var.g = false;
                    tc8Var.f = false;
                    tc8Var.a.setColor(u0);
                } else if (i2 < 7 && b == 1) {
                    tc8 tc8Var2 = tc8VarArr[i2];
                    int i4 = iArr[i2];
                    tc8Var2.o = i4;
                    int u02 = eyb.u0(eyb.l8[i4], aybVar);
                    tc8Var2.g = false;
                    tc8Var2.f = false;
                    tc8Var2.a.setColor(u02);
                } else if (cj7Var != null) {
                    ArrayList arrayList = cj7Var.c;
                    if (i2 >= 0 && i2 < arrayList.size()) {
                        this.f[i2].o = ((bj7) arrayList.get(i2)).c;
                        this.f[i2].b((bj7) arrayList.get(i2));
                    }
                }
                i2++;
            } else {
                invalidate();
                return;
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
