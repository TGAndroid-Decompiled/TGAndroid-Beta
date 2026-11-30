package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class c68 extends View implements hqb {
    public final kqb a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public b68[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public gfc w;
    public b68 x;

    public c68(int i, int i2, kqb kqbVar, Context context) {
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
        this.a = kqbVar;
    }

    public final void a(int i, boolean z) {
        boolean z2;
        this.s = i;
        if (this.f != null) {
            int i2 = 0;
            while (true) {
                b68[] b68VarArr = this.f;
                if (i2 < b68VarArr.length) {
                    b68 b68Var = b68VarArr[i2];
                    if (b68Var.o == i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    b68Var.m = z2;
                    if (!z) {
                        b68Var.n.f(z2, true);
                    }
                    b68Var.r.invalidate();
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
                b68[] b68VarArr = this.f;
                if (i >= b68VarArr.length) {
                    break;
                }
                b68VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int v0 = pqb.v0(pqb.d7, this.a);
            Paint paint = this.n;
            paint.setColor(v0);
            canvas.drawRect(gl.M(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - gl.M(21.0f), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c68.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public int getColorId() {
        return this.s;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        td7 td7Var;
        int size;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        int size2 = View.MeasureSpec.getSize(i);
        ce7 s1 = ce7.s1(this.d);
        byte b = this.c;
        if (b == 1) {
            td7Var = s1.F3;
        } else {
            td7Var = s1.G3;
        }
        if (td7Var == null) {
            size = 0;
        } else {
            size = td7Var.c.size();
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
        float min = Math.min(gl.M(54.0f), f / ((f3 * 0.28947f) + f2));
        float min2 = Math.min(0.28947f * min, gl.M(8.0f));
        float min3 = Math.min(0.31578946f * min, gl.M(11.33f));
        boolean z3 = true;
        setMeasuredDimension(size2, (int) (((i3 + 1) * min3) + ((size / i5) * min)));
        b68[] b68VarArr = this.f;
        if (b68VarArr == null || b68VarArr.length != size) {
            this.f = new b68[size];
            int i6 = 0;
            while (i6 < size) {
                this.f[i6] = new b68(this);
                if (b == b2) {
                    b68 b68Var = this.f[i6];
                    int i7 = this.h[i6];
                    b68Var.o = i7;
                    if (i7 < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    b68Var.h = z;
                    if (i7 < 0) {
                        i4 = pqb.c8;
                    } else {
                        int[] iArr = pqb.r8;
                        i4 = iArr[i7 % iArr.length];
                    }
                    int v0 = pqb.v0(i4, this.a);
                    b68Var.g = false;
                    b68Var.f = false;
                    b68Var.a.setColor(v0);
                } else if (td7Var != null) {
                    ArrayList arrayList = td7Var.c;
                    if (i6 >= 0 && i6 < arrayList.size()) {
                        this.f[i6].o = ((sd7) arrayList.get(i6)).c;
                        this.f[i6].b((sd7) arrayList.get(i6));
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
                RectF rectF = gl.P;
                rectF.set(f5, f6, f5 + min, f6 + min);
                this.f[i8].p.set(rectF);
                rectF.inset((-min2) / 2.0f, (-min3) / 2.0f);
                this.f[i8].q.set(rectF);
                b68 b68Var2 = this.f[i8];
                if (b68Var2.o == this.s) {
                    z2 = z3;
                } else {
                    z2 = false;
                }
                b68Var2.m = z2;
                boolean z4 = z3;
                b68Var2.n.f(z2, z4);
                b68Var2.r.invalidate();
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

    public void setOnColorClick(gfc gfcVar) {
        this.w = gfcVar;
    }

    @Override
    public final void updateColors() {
        td7 td7Var;
        boolean z;
        int i;
        if (this.f == null) {
            return;
        }
        ce7 s1 = ce7.s1(this.d);
        byte b = this.c;
        if (b == 1) {
            td7Var = s1.F3;
        } else {
            td7Var = s1.G3;
        }
        int i2 = 0;
        while (true) {
            b68[] b68VarArr = this.f;
            if (i2 < b68VarArr.length) {
                kqb kqbVar = this.a;
                int[] iArr = this.h;
                if (b == 2) {
                    b68 b68Var = b68VarArr[i2];
                    int i3 = iArr[i2];
                    b68Var.o = i3;
                    if (i3 < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    b68Var.h = z;
                    if (i3 < 0) {
                        i = pqb.c8;
                    } else {
                        int[] iArr2 = pqb.r8;
                        i = iArr2[i3 % iArr2.length];
                    }
                    int v0 = pqb.v0(i, kqbVar);
                    b68Var.g = false;
                    b68Var.f = false;
                    b68Var.a.setColor(v0);
                } else if (i2 < 7 && b == 1) {
                    b68 b68Var2 = b68VarArr[i2];
                    int i4 = iArr[i2];
                    b68Var2.o = i4;
                    int v02 = pqb.v0(pqb.r8[i4], kqbVar);
                    b68Var2.g = false;
                    b68Var2.f = false;
                    b68Var2.a.setColor(v02);
                } else if (td7Var != null) {
                    ArrayList arrayList = td7Var.c;
                    if (i2 >= 0 && i2 < arrayList.size()) {
                        this.f[i2].o = ((sd7) arrayList.get(i2)).c;
                        this.f[i2].b((sd7) arrayList.get(i2));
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
