package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class l68 extends View implements tqb {
    public final wqb a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public k68[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public rfc w;
    public k68 x;

    public l68(int i, int i2, wqb wqbVar, Context context) {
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
        this.a = wqbVar;
    }

    public final void a(int i, boolean z) {
        boolean z2;
        this.s = i;
        if (this.f != null) {
            int i2 = 0;
            while (true) {
                k68[] k68VarArr = this.f;
                if (i2 < k68VarArr.length) {
                    k68 k68Var = k68VarArr[i2];
                    if (k68Var.o == i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    k68Var.m = z2;
                    if (!z) {
                        k68Var.n.f(z2, true);
                    }
                    k68Var.r.invalidate();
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
                k68[] k68VarArr = this.f;
                if (i >= k68VarArr.length) {
                    break;
                }
                k68VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int v0 = brb.v0(brb.d7, this.a);
            Paint paint = this.n;
            paint.setColor(v0);
            canvas.drawRect(hm.L(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - hm.L(21.0f), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l68.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public int getColorId() {
        return this.s;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        pe7 pe7Var;
        int size;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        int size2 = View.MeasureSpec.getSize(i);
        ye7 t1 = ye7.t1(this.d);
        byte b = this.c;
        if (b == 1) {
            pe7Var = t1.F3;
        } else {
            pe7Var = t1.G3;
        }
        if (pe7Var == null) {
            size = 0;
        } else {
            size = pe7Var.c.size();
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
        float min = Math.min(hm.L(54.0f), f / ((f3 * 0.28947f) + f2));
        float min2 = Math.min(0.28947f * min, hm.L(8.0f));
        float min3 = Math.min(0.31578946f * min, hm.L(11.33f));
        boolean z3 = true;
        setMeasuredDimension(size2, (int) (((i3 + 1) * min3) + ((size / i5) * min)));
        k68[] k68VarArr = this.f;
        if (k68VarArr == null || k68VarArr.length != size) {
            this.f = new k68[size];
            int i6 = 0;
            while (i6 < size) {
                this.f[i6] = new k68(this);
                if (b == b2) {
                    k68 k68Var = this.f[i6];
                    int i7 = this.h[i6];
                    k68Var.o = i7;
                    if (i7 < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    k68Var.h = z;
                    if (i7 < 0) {
                        i4 = brb.c8;
                    } else {
                        int[] iArr = brb.r8;
                        i4 = iArr[i7 % iArr.length];
                    }
                    int v0 = brb.v0(i4, this.a);
                    k68Var.g = false;
                    k68Var.f = false;
                    k68Var.a.setColor(v0);
                } else if (pe7Var != null) {
                    ArrayList arrayList = pe7Var.c;
                    if (i6 >= 0 && i6 < arrayList.size()) {
                        this.f[i6].o = ((oe7) arrayList.get(i6)).c;
                        this.f[i6].b((oe7) arrayList.get(i6));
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
                RectF rectF = hm.P;
                rectF.set(f5, f6, f5 + min, f6 + min);
                this.f[i8].p.set(rectF);
                rectF.inset((-min2) / 2.0f, (-min3) / 2.0f);
                this.f[i8].q.set(rectF);
                k68 k68Var2 = this.f[i8];
                if (k68Var2.o == this.s) {
                    z2 = z3;
                } else {
                    z2 = false;
                }
                k68Var2.m = z2;
                boolean z4 = z3;
                k68Var2.n.f(z2, z4);
                k68Var2.r.invalidate();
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

    public void setOnColorClick(rfc rfcVar) {
        this.w = rfcVar;
    }

    @Override
    public final void updateColors() {
        pe7 pe7Var;
        boolean z;
        int i;
        if (this.f == null) {
            return;
        }
        ye7 t1 = ye7.t1(this.d);
        byte b = this.c;
        if (b == 1) {
            pe7Var = t1.F3;
        } else {
            pe7Var = t1.G3;
        }
        int i2 = 0;
        while (true) {
            k68[] k68VarArr = this.f;
            if (i2 < k68VarArr.length) {
                wqb wqbVar = this.a;
                int[] iArr = this.h;
                if (b == 2) {
                    k68 k68Var = k68VarArr[i2];
                    int i3 = iArr[i2];
                    k68Var.o = i3;
                    if (i3 < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    k68Var.h = z;
                    if (i3 < 0) {
                        i = brb.c8;
                    } else {
                        int[] iArr2 = brb.r8;
                        i = iArr2[i3 % iArr2.length];
                    }
                    int v0 = brb.v0(i, wqbVar);
                    k68Var.g = false;
                    k68Var.f = false;
                    k68Var.a.setColor(v0);
                } else if (i2 < 7 && b == 1) {
                    k68 k68Var2 = k68VarArr[i2];
                    int i4 = iArr[i2];
                    k68Var2.o = i4;
                    int v02 = brb.v0(brb.r8[i4], wqbVar);
                    k68Var2.g = false;
                    k68Var2.f = false;
                    k68Var2.a.setColor(v02);
                } else if (pe7Var != null) {
                    ArrayList arrayList = pe7Var.c;
                    if (i2 >= 0 && i2 < arrayList.size()) {
                        this.f[i2].o = ((oe7) arrayList.get(i2)).c;
                        this.f[i2].b((oe7) arrayList.get(i2));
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
