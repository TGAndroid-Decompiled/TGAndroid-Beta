package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
public final class n88 extends View implements xsb {
    public final atb a;
    public final Paint b;
    public final byte c;
    public final int d;
    public boolean e;
    public m88[] f;
    public final int[] h;
    public final Paint n;
    public boolean r;
    public int s;
    public vhc w;
    public m88 x;

    public n88(int i, int i2, atb atbVar, Context context) {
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
        this.a = atbVar;
    }

    public final void a(int i, boolean z) {
        boolean z2;
        this.s = i;
        if (this.f != null) {
            int i2 = 0;
            while (true) {
                m88[] m88VarArr = this.f;
                if (i2 < m88VarArr.length) {
                    m88 m88Var = m88VarArr[i2];
                    if (m88Var.o == i) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    m88Var.m = z2;
                    if (!z) {
                        m88Var.n.f(z2, true);
                    }
                    m88Var.r.invalidate();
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
                m88[] m88VarArr = this.f;
                if (i >= m88VarArr.length) {
                    break;
                }
                m88VarArr[i].a(canvas);
                i++;
            }
        }
        if (this.r) {
            int v0 = etb.v0(etb.d7, this.a);
            Paint paint = this.n;
            paint.setColor(v0);
            canvas.drawRect(gl.M(21.0f), getMeasuredHeight() - 1, getMeasuredWidth() - gl.M(21.0f), getMeasuredHeight(), paint);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n88.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public int getColorId() {
        return this.s;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        wf7 wf7Var;
        int size;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        int size2 = View.MeasureSpec.getSize(i);
        fg7 s1 = fg7.s1(this.d);
        byte b = this.c;
        if (b == 1) {
            wf7Var = s1.F3;
        } else {
            wf7Var = s1.G3;
        }
        if (wf7Var == null) {
            size = 0;
        } else {
            size = wf7Var.c.size();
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
        m88[] m88VarArr = this.f;
        if (m88VarArr == null || m88VarArr.length != size) {
            this.f = new m88[size];
            int i6 = 0;
            while (i6 < size) {
                this.f[i6] = new m88(this);
                if (b == b2) {
                    m88 m88Var = this.f[i6];
                    int i7 = this.h[i6];
                    m88Var.o = i7;
                    if (i7 < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    m88Var.h = z;
                    if (i7 < 0) {
                        i4 = etb.c8;
                    } else {
                        int[] iArr = etb.r8;
                        i4 = iArr[i7 % iArr.length];
                    }
                    int v0 = etb.v0(i4, this.a);
                    m88Var.g = false;
                    m88Var.f = false;
                    m88Var.a.setColor(v0);
                } else if (wf7Var != null) {
                    ArrayList arrayList = wf7Var.c;
                    if (i6 >= 0 && i6 < arrayList.size()) {
                        this.f[i6].o = ((vf7) arrayList.get(i6)).c;
                        this.f[i6].b((vf7) arrayList.get(i6));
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
                m88 m88Var2 = this.f[i8];
                if (m88Var2.o == this.s) {
                    z2 = z3;
                } else {
                    z2 = false;
                }
                m88Var2.m = z2;
                boolean z4 = z3;
                m88Var2.n.f(z2, z4);
                m88Var2.r.invalidate();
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

    public void setOnColorClick(vhc vhcVar) {
        this.w = vhcVar;
    }

    @Override
    public final void updateColors() {
        wf7 wf7Var;
        boolean z;
        int i;
        if (this.f == null) {
            return;
        }
        fg7 s1 = fg7.s1(this.d);
        byte b = this.c;
        if (b == 1) {
            wf7Var = s1.F3;
        } else {
            wf7Var = s1.G3;
        }
        int i2 = 0;
        while (true) {
            m88[] m88VarArr = this.f;
            if (i2 < m88VarArr.length) {
                atb atbVar = this.a;
                int[] iArr = this.h;
                if (b == 2) {
                    m88 m88Var = m88VarArr[i2];
                    int i3 = iArr[i2];
                    m88Var.o = i3;
                    if (i3 < 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    m88Var.h = z;
                    if (i3 < 0) {
                        i = etb.c8;
                    } else {
                        int[] iArr2 = etb.r8;
                        i = iArr2[i3 % iArr2.length];
                    }
                    int v0 = etb.v0(i, atbVar);
                    m88Var.g = false;
                    m88Var.f = false;
                    m88Var.a.setColor(v0);
                } else if (i2 < 7 && b == 1) {
                    m88 m88Var2 = m88VarArr[i2];
                    int i4 = iArr[i2];
                    m88Var2.o = i4;
                    int v02 = etb.v0(etb.r8[i4], atbVar);
                    m88Var2.g = false;
                    m88Var2.f = false;
                    m88Var2.a.setColor(v02);
                } else if (wf7Var != null) {
                    ArrayList arrayList = wf7Var.c;
                    if (i2 >= 0 && i2 < arrayList.size()) {
                        this.f[i2].o = ((vf7) arrayList.get(i2)).c;
                        this.f[i2].b((vf7) arrayList.get(i2));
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
