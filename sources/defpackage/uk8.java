package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class uk8 extends View implements hrd {
    public final krd a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public tk8[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public qhe w;
    public tk8 x;

    public uk8(int i, int i2, krd krdVar, Context context) {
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
        this.a = krdVar;
    }

    public final void a(int i, boolean z) {
        boolean z2;
        this.s = i;
        if (this.f != null) {
            int i2 = 0;
            while (true) {
                tk8[] tk8VarArr = this.f;
                if (i2 < tk8VarArr.length) {
                    tk8 tk8Var = tk8VarArr[i2];
                    if (tk8Var.o == i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    tk8Var.m = z2;
                    if (!z) {
                        tk8Var.n.g(z2, true);
                    }
                    tk8Var.r.invalidate();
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
                tk8[] tk8VarArr = this.f;
                if (i >= tk8VarArr.length) {
                    break;
                }
                tk8VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int u0 = ord.u0(ord.X6, this.a);
            Paint paint = this.n;
            paint.setColor(u0);
            canvas.drawRect(an.M(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - an.M(21.0f), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uk8.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public int getColorId() {
        return this.s;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        bq7 bq7Var;
        int size;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        int size2 = View.MeasureSpec.getSize(i);
        kq7 w1 = kq7.w1(this.d);
        byte b = this.c;
        if (b == 1) {
            bq7Var = w1.K3;
        } else {
            bq7Var = w1.L3;
        }
        if (bq7Var == null) {
            size = 0;
        } else {
            size = bq7Var.c.size();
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
        float min = Math.min(an.M(54.0f), f / ((f3 * 0.28947f) + f2));
        float min2 = Math.min(0.28947f * min, an.M(8.0f));
        float min3 = Math.min(0.31578946f * min, an.M(11.33f));
        boolean z3 = true;
        setMeasuredDimension(size2, (int) (((i3 + 1) * min3) + ((size / i5) * min)));
        tk8[] tk8VarArr = this.f;
        if (tk8VarArr == null || tk8VarArr.length != size) {
            this.f = new tk8[size];
            int i6 = 0;
            while (i6 < size) {
                this.f[i6] = new tk8(this);
                if (b == b2) {
                    tk8 tk8Var = this.f[i6];
                    int i7 = this.h[i6];
                    tk8Var.o = i7;
                    if (i7 < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tk8Var.h = z;
                    if (i7 < 0) {
                        i4 = ord.W7;
                    } else {
                        int[] iArr = ord.l8;
                        i4 = iArr[i7 % iArr.length];
                    }
                    int u0 = ord.u0(i4, this.a);
                    tk8Var.g = false;
                    tk8Var.f = false;
                    tk8Var.a.setColor(u0);
                } else if (bq7Var != null) {
                    ArrayList arrayList = bq7Var.c;
                    if (i6 >= 0 && i6 < arrayList.size()) {
                        this.f[i6].o = ((aq7) arrayList.get(i6)).c;
                        this.f[i6].b((aq7) arrayList.get(i6));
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
                RectF rectF = an.P;
                rectF.set(f5, f6, f5 + min, f6 + min);
                this.f[i8].p.set(rectF);
                rectF.inset((-min2) / 2.0f, (-min3) / 2.0f);
                this.f[i8].q.set(rectF);
                tk8 tk8Var2 = this.f[i8];
                if (tk8Var2.o == this.s) {
                    z2 = z3;
                } else {
                    z2 = false;
                }
                tk8Var2.m = z2;
                boolean z4 = z3;
                tk8Var2.n.g(z2, z4);
                tk8Var2.r.invalidate();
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

    public void setOnColorClick(qhe qheVar) {
        this.w = qheVar;
    }

    @Override
    public final void updateColors() {
        bq7 bq7Var;
        boolean z;
        int i;
        if (this.f == null) {
            return;
        }
        kq7 w1 = kq7.w1(this.d);
        byte b = this.c;
        if (b == 1) {
            bq7Var = w1.K3;
        } else {
            bq7Var = w1.L3;
        }
        int i2 = 0;
        while (true) {
            tk8[] tk8VarArr = this.f;
            if (i2 < tk8VarArr.length) {
                krd krdVar = this.a;
                int[] iArr = this.h;
                if (b == 2) {
                    tk8 tk8Var = tk8VarArr[i2];
                    int i3 = iArr[i2];
                    tk8Var.o = i3;
                    if (i3 < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tk8Var.h = z;
                    if (i3 < 0) {
                        i = ord.W7;
                    } else {
                        int[] iArr2 = ord.l8;
                        i = iArr2[i3 % iArr2.length];
                    }
                    int u0 = ord.u0(i, krdVar);
                    tk8Var.g = false;
                    tk8Var.f = false;
                    tk8Var.a.setColor(u0);
                } else if (i2 < 7 && b == 1) {
                    tk8 tk8Var2 = tk8VarArr[i2];
                    int i4 = iArr[i2];
                    tk8Var2.o = i4;
                    int u02 = ord.u0(ord.l8[i4], krdVar);
                    tk8Var2.g = false;
                    tk8Var2.f = false;
                    tk8Var2.a.setColor(u02);
                } else if (bq7Var != null) {
                    ArrayList arrayList = bq7Var.c;
                    if (i2 >= 0 && i2 < arrayList.size()) {
                        this.f[i2].o = ((aq7) arrayList.get(i2)).c;
                        this.f[i2].b((aq7) arrayList.get(i2));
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
