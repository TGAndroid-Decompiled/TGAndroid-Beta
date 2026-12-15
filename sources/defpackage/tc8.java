package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class tc8 extends View implements vxb {
    public final yxb a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public sc8[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public xmc w;
    public sc8 x;

    public tc8(int i, int i2, yxb yxbVar, Context context) {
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
        this.a = yxbVar;
    }

    public final void a(int i, boolean z) {
        boolean z2;
        this.s = i;
        if (this.f != null) {
            int i2 = 0;
            while (true) {
                sc8[] sc8VarArr = this.f;
                if (i2 < sc8VarArr.length) {
                    sc8 sc8Var = sc8VarArr[i2];
                    if (sc8Var.o == i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sc8Var.m = z2;
                    if (!z) {
                        sc8Var.n.f(z2, true);
                    }
                    sc8Var.r.invalidate();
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
                sc8[] sc8VarArr = this.f;
                if (i >= sc8VarArr.length) {
                    break;
                }
                sc8VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int u0 = cyb.u0(cyb.X6, this.a);
            Paint paint = this.n;
            paint.setColor(u0);
            canvas.drawRect(bm.M(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - bm.M(21.0f), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tc8.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public int getColorId() {
        return this.s;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        bj7 bj7Var;
        int size;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        int size2 = View.MeasureSpec.getSize(i);
        lj7 s1 = lj7.s1(this.d);
        byte b = this.c;
        if (b == 1) {
            bj7Var = s1.H3;
        } else {
            bj7Var = s1.I3;
        }
        if (bj7Var == null) {
            size = 0;
        } else {
            size = bj7Var.c.size();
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
        sc8[] sc8VarArr = this.f;
        if (sc8VarArr == null || sc8VarArr.length != size) {
            this.f = new sc8[size];
            int i6 = 0;
            while (i6 < size) {
                this.f[i6] = new sc8(this);
                if (b == b2) {
                    sc8 sc8Var = this.f[i6];
                    int i7 = this.h[i6];
                    sc8Var.o = i7;
                    if (i7 < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sc8Var.h = z;
                    if (i7 < 0) {
                        i4 = cyb.W7;
                    } else {
                        int[] iArr = cyb.l8;
                        i4 = iArr[i7 % iArr.length];
                    }
                    int u0 = cyb.u0(i4, this.a);
                    sc8Var.g = false;
                    sc8Var.f = false;
                    sc8Var.a.setColor(u0);
                } else if (bj7Var != null) {
                    ArrayList arrayList = bj7Var.c;
                    if (i6 >= 0 && i6 < arrayList.size()) {
                        this.f[i6].o = ((aj7) arrayList.get(i6)).c;
                        this.f[i6].b((aj7) arrayList.get(i6));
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
                sc8 sc8Var2 = this.f[i8];
                if (sc8Var2.o == this.s) {
                    z2 = z3;
                } else {
                    z2 = false;
                }
                sc8Var2.m = z2;
                boolean z4 = z3;
                sc8Var2.n.f(z2, z4);
                sc8Var2.r.invalidate();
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

    public void setOnColorClick(xmc xmcVar) {
        this.w = xmcVar;
    }

    @Override
    public final void updateColors() {
        bj7 bj7Var;
        boolean z;
        int i;
        if (this.f == null) {
            return;
        }
        lj7 s1 = lj7.s1(this.d);
        byte b = this.c;
        if (b == 1) {
            bj7Var = s1.H3;
        } else {
            bj7Var = s1.I3;
        }
        int i2 = 0;
        while (true) {
            sc8[] sc8VarArr = this.f;
            if (i2 < sc8VarArr.length) {
                yxb yxbVar = this.a;
                int[] iArr = this.h;
                if (b == 2) {
                    sc8 sc8Var = sc8VarArr[i2];
                    int i3 = iArr[i2];
                    sc8Var.o = i3;
                    if (i3 < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sc8Var.h = z;
                    if (i3 < 0) {
                        i = cyb.W7;
                    } else {
                        int[] iArr2 = cyb.l8;
                        i = iArr2[i3 % iArr2.length];
                    }
                    int u0 = cyb.u0(i, yxbVar);
                    sc8Var.g = false;
                    sc8Var.f = false;
                    sc8Var.a.setColor(u0);
                } else if (i2 < 7 && b == 1) {
                    sc8 sc8Var2 = sc8VarArr[i2];
                    int i4 = iArr[i2];
                    sc8Var2.o = i4;
                    int u02 = cyb.u0(cyb.l8[i4], yxbVar);
                    sc8Var2.g = false;
                    sc8Var2.f = false;
                    sc8Var2.a.setColor(u02);
                } else if (bj7Var != null) {
                    ArrayList arrayList = bj7Var.c;
                    if (i2 >= 0 && i2 < arrayList.size()) {
                        this.f[i2].o = ((aj7) arrayList.get(i2)).c;
                        this.f[i2].b((aj7) arrayList.get(i2));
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
