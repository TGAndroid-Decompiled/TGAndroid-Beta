package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class ke8 extends View implements h0c {
    public final k0c a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public je8[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public cqc w;
    public je8 x;

    public ke8(int i, int i2, k0c k0cVar, Context context) {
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
        this.a = k0cVar;
    }

    public final void a(int i, boolean z) {
        boolean z2;
        this.s = i;
        if (this.f != null) {
            int i2 = 0;
            while (true) {
                je8[] je8VarArr = this.f;
                if (i2 < je8VarArr.length) {
                    je8 je8Var = je8VarArr[i2];
                    if (je8Var.o == i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    je8Var.m = z2;
                    if (!z) {
                        je8Var.n.g(z2, true);
                    }
                    je8Var.r.invalidate();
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
                je8[] je8VarArr = this.f;
                if (i >= je8VarArr.length) {
                    break;
                }
                je8VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int u0 = p0c.u0(p0c.X6, this.a);
            Paint paint = this.n;
            paint.setColor(u0);
            canvas.drawRect(bm.M(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - bm.M(21.0f), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ke8.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public int getColorId() {
        return this.s;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        gk7 gk7Var;
        int size;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        int size2 = View.MeasureSpec.getSize(i);
        pk7 u1 = pk7.u1(this.d);
        byte b = this.c;
        if (b == 1) {
            gk7Var = u1.H3;
        } else {
            gk7Var = u1.I3;
        }
        if (gk7Var == null) {
            size = 0;
        } else {
            size = gk7Var.c.size();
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
        je8[] je8VarArr = this.f;
        if (je8VarArr == null || je8VarArr.length != size) {
            this.f = new je8[size];
            int i6 = 0;
            while (i6 < size) {
                this.f[i6] = new je8(this);
                if (b == b2) {
                    je8 je8Var = this.f[i6];
                    int i7 = this.h[i6];
                    je8Var.o = i7;
                    if (i7 < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    je8Var.h = z;
                    if (i7 < 0) {
                        i4 = p0c.W7;
                    } else {
                        int[] iArr = p0c.l8;
                        i4 = iArr[i7 % iArr.length];
                    }
                    int u0 = p0c.u0(i4, this.a);
                    je8Var.g = false;
                    je8Var.f = false;
                    je8Var.a.setColor(u0);
                } else if (gk7Var != null) {
                    ArrayList arrayList = gk7Var.c;
                    if (i6 >= 0 && i6 < arrayList.size()) {
                        this.f[i6].o = ((fk7) arrayList.get(i6)).c;
                        this.f[i6].b((fk7) arrayList.get(i6));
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
                je8 je8Var2 = this.f[i8];
                if (je8Var2.o == this.s) {
                    z2 = z3;
                } else {
                    z2 = false;
                }
                je8Var2.m = z2;
                boolean z4 = z3;
                je8Var2.n.g(z2, z4);
                je8Var2.r.invalidate();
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

    public void setOnColorClick(cqc cqcVar) {
        this.w = cqcVar;
    }

    @Override
    public final void updateColors() {
        gk7 gk7Var;
        boolean z;
        int i;
        if (this.f == null) {
            return;
        }
        pk7 u1 = pk7.u1(this.d);
        byte b = this.c;
        if (b == 1) {
            gk7Var = u1.H3;
        } else {
            gk7Var = u1.I3;
        }
        int i2 = 0;
        while (true) {
            je8[] je8VarArr = this.f;
            if (i2 < je8VarArr.length) {
                k0c k0cVar = this.a;
                int[] iArr = this.h;
                if (b == 2) {
                    je8 je8Var = je8VarArr[i2];
                    int i3 = iArr[i2];
                    je8Var.o = i3;
                    if (i3 < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    je8Var.h = z;
                    if (i3 < 0) {
                        i = p0c.W7;
                    } else {
                        int[] iArr2 = p0c.l8;
                        i = iArr2[i3 % iArr2.length];
                    }
                    int u0 = p0c.u0(i, k0cVar);
                    je8Var.g = false;
                    je8Var.f = false;
                    je8Var.a.setColor(u0);
                } else if (i2 < 7 && b == 1) {
                    je8 je8Var2 = je8VarArr[i2];
                    int i4 = iArr[i2];
                    je8Var2.o = i4;
                    int u02 = p0c.u0(p0c.l8[i4], k0cVar);
                    je8Var2.g = false;
                    je8Var2.f = false;
                    je8Var2.a.setColor(u02);
                } else if (gk7Var != null) {
                    ArrayList arrayList = gk7Var.c;
                    if (i2 >= 0 && i2 < arrayList.size()) {
                        this.f[i2].o = ((fk7) arrayList.get(i2)).c;
                        this.f[i2].b((fk7) arrayList.get(i2));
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
