package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class c98 extends View implements otb {
    public final rtb a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public b98[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public pic w;
    public b98 x;

    public c98(int i, int i2, rtb rtbVar, Context context) {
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
        this.a = rtbVar;
    }

    public final void a(int i, boolean z) {
        boolean z2;
        this.s = i;
        if (this.f != null) {
            int i2 = 0;
            while (true) {
                b98[] b98VarArr = this.f;
                if (i2 < b98VarArr.length) {
                    b98 b98Var = b98VarArr[i2];
                    if (b98Var.o == i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    b98Var.m = z2;
                    if (!z) {
                        b98Var.n.f(z2, true);
                    }
                    b98Var.r.invalidate();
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
                b98[] b98VarArr = this.f;
                if (i >= b98VarArr.length) {
                    break;
                }
                b98VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int v0 = wtb.v0(wtb.d7, this.a);
            Paint paint = this.n;
            paint.setColor(v0);
            canvas.drawRect(ol.M(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - ol.M(21.0f), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c98.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public int getColorId() {
        return this.s;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        pg7 pg7Var;
        int size;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        int size2 = View.MeasureSpec.getSize(i);
        yg7 s1 = yg7.s1(this.d);
        byte b = this.c;
        if (b == 1) {
            pg7Var = s1.F3;
        } else {
            pg7Var = s1.G3;
        }
        if (pg7Var == null) {
            size = 0;
        } else {
            size = pg7Var.c.size();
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
        float min = Math.min(ol.M(54.0f), f / ((f3 * 0.28947f) + f2));
        float min2 = Math.min(0.28947f * min, ol.M(8.0f));
        float min3 = Math.min(0.31578946f * min, ol.M(11.33f));
        boolean z3 = true;
        setMeasuredDimension(size2, (int) (((i3 + 1) * min3) + ((size / i5) * min)));
        b98[] b98VarArr = this.f;
        if (b98VarArr == null || b98VarArr.length != size) {
            this.f = new b98[size];
            int i6 = 0;
            while (i6 < size) {
                this.f[i6] = new b98(this);
                if (b == b2) {
                    b98 b98Var = this.f[i6];
                    int i7 = this.h[i6];
                    b98Var.o = i7;
                    if (i7 < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    b98Var.h = z;
                    if (i7 < 0) {
                        i4 = wtb.c8;
                    } else {
                        int[] iArr = wtb.r8;
                        i4 = iArr[i7 % iArr.length];
                    }
                    int v0 = wtb.v0(i4, this.a);
                    b98Var.g = false;
                    b98Var.f = false;
                    b98Var.a.setColor(v0);
                } else if (pg7Var != null) {
                    ArrayList arrayList = pg7Var.c;
                    if (i6 >= 0 && i6 < arrayList.size()) {
                        this.f[i6].o = ((og7) arrayList.get(i6)).c;
                        this.f[i6].b((og7) arrayList.get(i6));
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
                RectF rectF = ol.P;
                rectF.set(f5, f6, f5 + min, f6 + min);
                this.f[i8].p.set(rectF);
                rectF.inset((-min2) / 2.0f, (-min3) / 2.0f);
                this.f[i8].q.set(rectF);
                b98 b98Var2 = this.f[i8];
                if (b98Var2.o == this.s) {
                    z2 = z3;
                } else {
                    z2 = false;
                }
                b98Var2.m = z2;
                boolean z4 = z3;
                b98Var2.n.f(z2, z4);
                b98Var2.r.invalidate();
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

    public void setOnColorClick(pic picVar) {
        this.w = picVar;
    }

    @Override
    public final void updateColors() {
        pg7 pg7Var;
        boolean z;
        int i;
        if (this.f == null) {
            return;
        }
        yg7 s1 = yg7.s1(this.d);
        byte b = this.c;
        if (b == 1) {
            pg7Var = s1.F3;
        } else {
            pg7Var = s1.G3;
        }
        int i2 = 0;
        while (true) {
            b98[] b98VarArr = this.f;
            if (i2 < b98VarArr.length) {
                rtb rtbVar = this.a;
                int[] iArr = this.h;
                if (b == 2) {
                    b98 b98Var = b98VarArr[i2];
                    int i3 = iArr[i2];
                    b98Var.o = i3;
                    if (i3 < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    b98Var.h = z;
                    if (i3 < 0) {
                        i = wtb.c8;
                    } else {
                        int[] iArr2 = wtb.r8;
                        i = iArr2[i3 % iArr2.length];
                    }
                    int v0 = wtb.v0(i, rtbVar);
                    b98Var.g = false;
                    b98Var.f = false;
                    b98Var.a.setColor(v0);
                } else if (i2 < 7 && b == 1) {
                    b98 b98Var2 = b98VarArr[i2];
                    int i4 = iArr[i2];
                    b98Var2.o = i4;
                    int v02 = wtb.v0(wtb.r8[i4], rtbVar);
                    b98Var2.g = false;
                    b98Var2.f = false;
                    b98Var2.a.setColor(v02);
                } else if (pg7Var != null) {
                    ArrayList arrayList = pg7Var.c;
                    if (i2 >= 0 && i2 < arrayList.size()) {
                        this.f[i2].o = ((og7) arrayList.get(i2)).c;
                        this.f[i2].b((og7) arrayList.get(i2));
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
