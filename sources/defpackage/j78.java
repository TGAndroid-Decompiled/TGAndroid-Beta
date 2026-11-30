package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class j78 extends View implements qrb {
    public final trb a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public i78[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public ngc w;
    public i78 x;

    public j78(int i, int i2, trb trbVar, Context context) {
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
        this.a = trbVar;
    }

    public final void a(int i, boolean z) {
        boolean z2;
        this.s = i;
        if (this.f != null) {
            int i2 = 0;
            while (true) {
                i78[] i78VarArr = this.f;
                if (i2 < i78VarArr.length) {
                    i78 i78Var = i78VarArr[i2];
                    if (i78Var.o == i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i78Var.m = z2;
                    if (!z) {
                        i78Var.n.f(z2, true);
                    }
                    i78Var.r.invalidate();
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
                i78[] i78VarArr = this.f;
                if (i >= i78VarArr.length) {
                    break;
                }
                i78VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int v0 = xrb.v0(xrb.d7, this.a);
            Paint paint = this.n;
            paint.setColor(v0);
            canvas.drawRect(hl.M(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - hl.M(21.0f), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j78.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public int getColorId() {
        return this.s;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ve7 ve7Var;
        int size;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        int size2 = View.MeasureSpec.getSize(i);
        ef7 s1 = ef7.s1(this.d);
        byte b = this.c;
        if (b == 1) {
            ve7Var = s1.F3;
        } else {
            ve7Var = s1.G3;
        }
        if (ve7Var == null) {
            size = 0;
        } else {
            size = ve7Var.c.size();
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
        float min = Math.min(hl.M(54.0f), f / ((f3 * 0.28947f) + f2));
        float min2 = Math.min(0.28947f * min, hl.M(8.0f));
        float min3 = Math.min(0.31578946f * min, hl.M(11.33f));
        boolean z3 = true;
        setMeasuredDimension(size2, (int) (((i3 + 1) * min3) + ((size / i5) * min)));
        i78[] i78VarArr = this.f;
        if (i78VarArr == null || i78VarArr.length != size) {
            this.f = new i78[size];
            int i6 = 0;
            while (i6 < size) {
                this.f[i6] = new i78(this);
                if (b == b2) {
                    i78 i78Var = this.f[i6];
                    int i7 = this.h[i6];
                    i78Var.o = i7;
                    if (i7 < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    i78Var.h = z;
                    if (i7 < 0) {
                        i4 = xrb.c8;
                    } else {
                        int[] iArr = xrb.r8;
                        i4 = iArr[i7 % iArr.length];
                    }
                    int v0 = xrb.v0(i4, this.a);
                    i78Var.g = false;
                    i78Var.f = false;
                    i78Var.a.setColor(v0);
                } else if (ve7Var != null) {
                    ArrayList arrayList = ve7Var.c;
                    if (i6 >= 0 && i6 < arrayList.size()) {
                        this.f[i6].o = ((ue7) arrayList.get(i6)).c;
                        this.f[i6].b((ue7) arrayList.get(i6));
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
                RectF rectF = hl.P;
                rectF.set(f5, f6, f5 + min, f6 + min);
                this.f[i8].p.set(rectF);
                rectF.inset((-min2) / 2.0f, (-min3) / 2.0f);
                this.f[i8].q.set(rectF);
                i78 i78Var2 = this.f[i8];
                if (i78Var2.o == this.s) {
                    z2 = z3;
                } else {
                    z2 = false;
                }
                i78Var2.m = z2;
                boolean z4 = z3;
                i78Var2.n.f(z2, z4);
                i78Var2.r.invalidate();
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

    public void setOnColorClick(ngc ngcVar) {
        this.w = ngcVar;
    }

    @Override
    public final void updateColors() {
        ve7 ve7Var;
        boolean z;
        int i;
        if (this.f == null) {
            return;
        }
        ef7 s1 = ef7.s1(this.d);
        byte b = this.c;
        if (b == 1) {
            ve7Var = s1.F3;
        } else {
            ve7Var = s1.G3;
        }
        int i2 = 0;
        while (true) {
            i78[] i78VarArr = this.f;
            if (i2 < i78VarArr.length) {
                trb trbVar = this.a;
                int[] iArr = this.h;
                if (b == 2) {
                    i78 i78Var = i78VarArr[i2];
                    int i3 = iArr[i2];
                    i78Var.o = i3;
                    if (i3 < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    i78Var.h = z;
                    if (i3 < 0) {
                        i = xrb.c8;
                    } else {
                        int[] iArr2 = xrb.r8;
                        i = iArr2[i3 % iArr2.length];
                    }
                    int v0 = xrb.v0(i, trbVar);
                    i78Var.g = false;
                    i78Var.f = false;
                    i78Var.a.setColor(v0);
                } else if (i2 < 7 && b == 1) {
                    i78 i78Var2 = i78VarArr[i2];
                    int i4 = iArr[i2];
                    i78Var2.o = i4;
                    int v02 = xrb.v0(xrb.r8[i4], trbVar);
                    i78Var2.g = false;
                    i78Var2.f = false;
                    i78Var2.a.setColor(v02);
                } else if (ve7Var != null) {
                    ArrayList arrayList = ve7Var.c;
                    if (i2 >= 0 && i2 < arrayList.size()) {
                        this.f[i2].o = ((ue7) arrayList.get(i2)).c;
                        this.f[i2].b((ue7) arrayList.get(i2));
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
