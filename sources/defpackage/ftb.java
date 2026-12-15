package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.text.Layout;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.tl.TL_iv;
public final class ftb extends View {
    public static final rsb U = new rsb((byte) 0);
    public static final rsb V = new rsb((byte) 1);
    public static final rsb W = new rsb((byte) 3);
    public static final rsb a0 = new rsb((byte) 4);
    public int E;
    public int F;
    public int[] G;
    public boolean H;
    public boolean I;
    public boolean J;
    public final ArrayList K;
    public final ArrayList L;
    private Path M;
    private Path N;
    public final RectF O;
    public final float[] P;
    public final etb Q;
    public final ArrayList R;
    public boolean S;
    public final dtb T;
    public final hwb a;
    public int b;
    public final vsb c;
    public final vsb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public ftb(Context context, etb etbVar, hwb hwbVar) {
        super(context);
        this.c = new vsb(this, true);
        this.d = new vsb(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = bm.M(8.0f);
        this.s = bm.M(9.0f);
        this.w = bm.M(12.0f);
        this.y = true;
        this.G = new int[0];
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new Path();
        this.N = new Path();
        this.O = new RectF();
        this.P = new float[8];
        this.R = new ArrayList();
        this.a = hwbVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = etbVar;
        dtb dtbVar = new dtb(this, this);
        this.T = dtbVar;
        trc.l(this, dtbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(atb atbVar, int i, int i2, int i3, int i4) {
        zsb zsbVar = new zsb(i, i2 + i);
        ctb ctbVar = atbVar.a;
        atbVar.a = new ctb(ctbVar.a, zsbVar, ctbVar.c, ctbVar.d);
        zsb zsbVar2 = new zsb(i3, i4 + i3);
        ctb ctbVar2 = atbVar.b;
        atbVar.b = new ctb(ctbVar2.a, zsbVar2, ctbVar2.c, ctbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        ysb ysbVar = new ysb(this, arrayList.size());
        atb atbVar = new atb();
        zsb zsbVar = new zsb(i2, i4 + i2);
        rsb rsbVar = a0;
        atbVar.a = new ctb(false, zsbVar, rsbVar, 0.0f);
        atbVar.b = new ctb(false, new zsb(i, i3 + i), rsbVar, 0.0f);
        ysbVar.a = atbVar;
        ysbVar.j = i2;
        arrayList.add(ysbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        ysb ysbVar = new ysb(this, arrayList.size());
        ysbVar.c = pagetablecell;
        atb atbVar = new atb();
        int i5 = pagetablecell.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        zsb zsbVar = new zsb(i2, i5 + i2);
        rsb rsbVar = a0;
        atbVar.a = new ctb(false, zsbVar, rsbVar, 0.0f);
        atbVar.b = new ctb(false, new zsb(i, i3 + i), rsbVar, 1.0f);
        ysbVar.a = atbVar;
        ysbVar.j = i2;
        arrayList.add(ysbVar);
        if (pagetablecell.rowspan > 1) {
            this.L.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        vsb vsbVar;
        ctb ctbVar;
        ctb ctbVar2;
        Throwable th;
        int i;
        int i2 = this.n;
        if (i2 == 0) {
            if (this.e == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                vsbVar = this.c;
            } else {
                vsbVar = this.d;
            }
            int i3 = vsbVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    atb atbVar = e(i6).a;
                    if (z) {
                        ctbVar = atbVar.a;
                    } else {
                        ctbVar = atbVar.b;
                    }
                    zsb zsbVar = ctbVar.b;
                    boolean z2 = ctbVar.a;
                    int a = zsbVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = zsbVar.a;
                        }
                        if (z) {
                            ctbVar2 = atbVar.b;
                        } else {
                            ctbVar2 = atbVar.a;
                        }
                        zsb zsbVar2 = ctbVar2.b;
                        int a2 = zsbVar2.a();
                        int i7 = zsbVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (zsbVar2.a() <= 1024) {
                                boolean z3 = ctbVar2.a;
                                int a3 = zsbVar2.a();
                                if (i3 != 0) {
                                    if (z3) {
                                        i = Math.min(i7, i3);
                                    } else {
                                        i = 0;
                                    }
                                    a3 = Math.min(a3, i3 - i);
                                }
                                if (z3) {
                                    i5 = i7;
                                }
                                if (i3 != 0) {
                                    if (!z2 || !z3) {
                                        while (true) {
                                            int i8 = i5 + a3;
                                            if (i8 <= i3) {
                                                for (int i9 = i5; i9 < i8; i9++) {
                                                    if (iArr[i9] <= i4) {
                                                    }
                                                }
                                                break;
                                            }
                                            if (z3) {
                                                i4++;
                                            } else if (i8 <= i3) {
                                                i5++;
                                            } else {
                                                i4++;
                                                i5 = 0;
                                            }
                                        }
                                    }
                                    Arrays.fill(iArr, Math.min(i5, i3), Math.min(i5 + a3, i3), i4 + a);
                                }
                                if (z) {
                                    l(atbVar, i4, a, i5, a3);
                                } else {
                                    l(atbVar, i5, a3, i4, a);
                                }
                                i5 += a3;
                            }
                        } else {
                            th = null;
                        }
                        h("Table row or column span out of bounds");
                        throw th;
                    }
                    h("Table row or column span out of bounds");
                    throw null;
                }
                int childCount2 = getChildCount();
                int i10 = 1;
                for (int i11 = 0; i11 < childCount2; i11++) {
                    i10 = (i10 * 31) + e(i11).a.hashCode();
                }
                this.n = i10;
                return;
            }
            h("Table grid count out of bounds");
            throw null;
        }
        int childCount3 = getChildCount();
        int i12 = 1;
        for (int i13 = 0; i13 < childCount3; i13++) {
            i12 = (i12 * 31) + e(i13).a.hashCode();
        }
        if (i2 != i12) {
            i();
            d();
        }
    }

    @Override
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        dtb dtbVar = this.T;
        if (dtbVar != null && dtbVar.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final ysb e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.R;
            if (i < arrayList.size()) {
                return (ysb) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(ysb ysbVar, boolean z, boolean z2) {
        vsb vsbVar;
        int[] iArr;
        ctb ctbVar;
        int i;
        if (this.h == 1) {
            return g(ysbVar, z, z2);
        }
        if (z) {
            vsbVar = this.c;
        } else {
            vsbVar = this.d;
        }
        if (z2) {
            if (vsbVar.j == null) {
                vsbVar.j = new int[vsbVar.e() + 1];
            }
            if (!vsbVar.k) {
                vsbVar.b(true);
                vsbVar.k = true;
            }
            iArr = vsbVar.j;
        } else {
            if (vsbVar.l == null) {
                vsbVar.l = new int[vsbVar.e() + 1];
            }
            if (!vsbVar.m) {
                vsbVar.b(false);
                vsbVar.m = true;
            }
            iArr = vsbVar.l;
        }
        atb atbVar = ysbVar.a;
        if (z) {
            ctbVar = atbVar.b;
        } else {
            ctbVar = atbVar.a;
        }
        zsb zsbVar = ctbVar.b;
        if (z2) {
            i = zsbVar.a;
        } else {
            i = zsbVar.b;
        }
        return iArr[i];
    }

    public final int g(ysb ysbVar, boolean z, boolean z2) {
        int i;
        ctb ctbVar;
        vsb vsbVar;
        boolean z3;
        atb atbVar = ysbVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) atbVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) atbVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) atbVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) atbVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                ctbVar = atbVar.b;
                vsbVar = this.c;
            } else {
                ctbVar = atbVar.a;
                vsbVar = this.d;
            }
            zsb zsbVar = ctbVar.b;
            if (z && this.J) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            vsbVar.e();
            return 0;
        }
        return i;
    }

    public int getAlignmentMode() {
        return this.h;
    }

    public int getChildCount() {
        return this.R.size();
    }

    public int getColumnCount() {
        return this.c.e();
    }

    public int getOrientation() {
        return this.e;
    }

    public int getRenderHeight() {
        return this.F;
    }

    public int getRowCount() {
        return this.d.e();
    }

    public boolean getUseDefaultMargins() {
        return this.f;
    }

    public final void i() {
        this.n = 0;
        vsb vsbVar = this.c;
        vsbVar.k();
        vsb vsbVar2 = this.d;
        vsbVar2.k();
        if (vsbVar != null && vsbVar2 != null) {
            vsbVar.l();
            vsbVar2.l();
        }
    }

    public final void j(ysb ysbVar, int i, int i2, boolean z) {
        ysbVar.d(f(ysbVar, true, false) + f(ysbVar, true, true) + i, f(ysbVar, false, false) + f(ysbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        ctb ctbVar;
        vsb vsbVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        psb psbVar;
        etb etbVar = this.Q;
        int i7 = 0;
        if (z && this.S && this.e == 0) {
            int childCount = getChildCount();
            int size = View.MeasureSpec.getSize(i);
            int i8 = this.w << 1;
            if (this.b > 1) {
                i5 = Math.round(size * 0.8f);
            } else {
                i5 = size;
            }
            int max = Math.max(1, i5 - i8);
            ArrayList arrayList = new ArrayList(childCount);
            psb[] psbVarArr = new psb[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                ysb e = e(i9);
                atb atbVar = e.a;
                zsb zsbVar = atbVar.b.b;
                e.e(etbVar.c(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) atbVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) atbVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) atbVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = zsbVar.a;
                        int a = zsbVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) atbVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        psbVar = obj;
                    } else {
                        Layout a2 = e.b.a();
                        if (a2 != null) {
                            CharSequence text = a2.getText();
                            textPaint = a2.getPaint();
                            charSequence = text;
                        } else {
                            textPaint = null;
                            charSequence = null;
                        }
                        psbVar = dbf.b(charSequence, textPaint, zsbVar.a, zsbVar.a(), i8, max, e.e);
                    }
                    psbVarArr[i9] = psbVar;
                    arrayList.add(psbVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = dbf.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                ysb e2 = e(i12);
                psb psbVar2 = psbVarArr[i12];
                if (psbVar2 != null) {
                    atb atbVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = psbVar2.e;
                        ((ViewGroup.MarginLayoutParams) atbVar2).width = i6;
                    } else {
                        zsb zsbVar2 = atbVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, zsbVar2.a); max3 < Math.min(this.b, zsbVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(etbVar.c(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) atbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) atbVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) atbVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            ysb e3 = e(i14);
            atb atbVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(etbVar.c(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) atbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) atbVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) atbVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) atbVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) atbVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) atbVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    ctbVar = atbVar3.b;
                } else {
                    ctbVar = atbVar3.a;
                }
                ctb ctbVar2 = ctb.e;
                if (ctbVar.a(z2) == a0) {
                    zsb zsbVar3 = ctbVar.b;
                    if (z2) {
                        vsbVar = this.c;
                    } else {
                        vsbVar = this.d;
                    }
                    int[] g = vsbVar.g();
                    int f = (g[zsbVar3.b] - g[zsbVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        xsb xsbVar = e3.b;
                        if (xsbVar != null) {
                            i2 = xsbVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int max5 = Math.max(1, Math.round(f / i2));
                            ((ViewGroup.MarginLayoutParams) atbVar3).height = max5;
                            e3.m = max5;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) atbVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) atbVar3).width, f, false);
                    }
                }
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            e(i).a(canvas, this, true);
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        d();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        int i7;
        ftb ftbVar = this;
        ftbVar.d();
        vsb vsbVar = ftbVar.d;
        vsb vsbVar2 = ftbVar.c;
        if (vsbVar2 != null && vsbVar != null) {
            vsbVar2.l();
            vsbVar.l();
        }
        ftbVar.b = 0;
        int childCount = ftbVar.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            ftbVar.b = Math.max(ftbVar.b, ftbVar.e(i8).a.b.b.b);
        }
        ftbVar.k(i, true);
        if (ftbVar.e == 0) {
            i3 = vsbVar2.i(i);
            if (ftbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                vsbVar2.v.a = i3;
                vsbVar2.w.a = -i3;
                vsbVar2.q = false;
                vsbVar2.g();
            }
            ftbVar.k(i, false);
            i4 = vsbVar.i(i2);
        } else {
            int i9 = vsbVar.i(i2);
            ftbVar.k(i, false);
            i3 = vsbVar2.i(i);
            i4 = i9;
        }
        int max = Math.max(i4, ftbVar.getSuggestedMinimumHeight());
        ftbVar.setMeasuredDimension(i3, max);
        vsbVar2.v.a = i3;
        vsbVar2.w.a = -i3;
        vsbVar2.q = false;
        vsbVar2.g();
        vsbVar.v.a = max;
        vsbVar.w.a = -max;
        vsbVar.q = false;
        vsbVar.g();
        int[] g = vsbVar2.g();
        int[] g2 = vsbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = ftbVar.K;
        arrayList.clear();
        int i10 = g[g.length - 1];
        int childCount2 = ftbVar.getChildCount();
        int i11 = 0;
        while (i11 < childCount2) {
            int i12 = i11;
            ysb e = ftbVar.e(i12);
            atb atbVar = e.a;
            ctb ctbVar = atbVar.b;
            ctb ctbVar2 = atbVar.a;
            zsb zsbVar = ctbVar.b;
            zsb zsbVar2 = ctbVar2.b;
            int i13 = childCount2;
            int i14 = g[zsbVar.a];
            int i15 = g2[zsbVar2.a];
            int i16 = g[zsbVar.b] - i14;
            int i17 = g2[zsbVar2.b] - i15;
            int i18 = e.k;
            vsb vsbVar3 = vsbVar;
            int i19 = e.l;
            rsb a = ctbVar.a(true);
            rsb a2 = ctbVar2.a(false);
            cn9 f = vsbVar2.f();
            wsb wsbVar = (wsb) ((Object[]) f.d)[((int[]) f.b)[i12]];
            cn9 f2 = vsbVar3.f();
            vsb vsbVar4 = vsbVar2;
            wsb wsbVar2 = (wsb) ((Object[]) f2.d)[((int[]) f2.b)[i12]];
            int b = a.b(e, i16 - wsbVar.d(true));
            int b2 = a2.b(e, i17 - wsbVar2.d(true));
            int f3 = ftbVar.f(e, true, true);
            int f4 = ftbVar.f(e, false, true);
            int f5 = ftbVar.f(e, true, false);
            int i20 = f3 + f5;
            int f6 = f4 + ftbVar.f(e, false, false);
            int a3 = wsbVar.a(ftbVar, e, a, i18 + i20, true);
            ftbVar = this;
            int a4 = wsbVar2.a(ftbVar, e, a2, i19 + f6, false);
            int c = a.c(i18, i16 - i20);
            int c2 = a2.c(i19, i17 - f6);
            int i21 = i14 + b + a3;
            if (!ftbVar.J) {
                i6 = f3 + i21;
            } else {
                i6 = ((i10 - c) - f5) - i21;
            }
            int i22 = i6;
            int i23 = i15 + b2 + a4 + f4;
            if (e.c != null) {
                if (c == e.k && c2 == e.l) {
                    i7 = 0;
                } else {
                    i7 = 0;
                    e.d(c, c2, false);
                }
                int i24 = e.m;
                if (i24 != 0 && i24 != c2) {
                    zsb zsbVar3 = e.a.a.b;
                    if (zsbVar3.b - zsbVar3.a <= 1) {
                        ArrayList arrayList2 = ftbVar.L;
                        int size = arrayList2.size();
                        int i25 = i7;
                        while (true) {
                            if (i25 < size) {
                                PointF pointF = (PointF) arrayList2.get(i25);
                                float f7 = pointF.x;
                                float f8 = e.a.a.b.a;
                                if (f7 > f8 || pointF.y <= f8) {
                                    i25++;
                                }
                            } else {
                                arrayList.add(e);
                                break;
                            }
                        }
                    }
                }
            }
            e.p = i22;
            e.q = i23;
            i11 = i12 + 1;
            vsbVar = vsbVar3;
            childCount2 = i13;
            vsbVar2 = vsbVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            ysb ysbVar = (ysb) arrayList.get(i26);
            int i27 = ysbVar.l;
            int i28 = ysbVar.d;
            int i29 = i27 - ysbVar.m;
            ArrayList arrayList3 = ftbVar.R;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                ysb ysbVar2 = (ysb) arrayList3.get(i30);
                if (ysbVar.a.a.b.a != ysbVar2.a.a.b.a) {
                    break;
                }
                int i31 = ysbVar.m;
                int i32 = ysbVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = ysbVar2.l - i32;
                if (i33 > 0) {
                    i29 = Math.min(i29, i33);
                }
            }
            z = false;
            if (!z) {
                int i34 = i28 - 1;
                while (true) {
                    if (i34 < 0) {
                        break;
                    }
                    ysb ysbVar3 = (ysb) arrayList3.get(i34);
                    if (ysbVar.a.a.b.a != ysbVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = ysbVar.m;
                    int i36 = ysbVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = ysbVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                ysbVar.l = ysbVar.m;
                ysbVar.g();
                max -= i29;
                int i38 = ysbVar.a.a.b.a;
                while (true) {
                    i38++;
                    if (i38 >= copyOf.length) {
                        break;
                    }
                    copyOf[i38] = copyOf[i38] - i29;
                }
                int size4 = arrayList3.size();
                int i39 = size2;
                int i40 = i26;
                int i41 = 0;
                while (i41 < size4) {
                    ysb ysbVar4 = (ysb) arrayList3.get(i41);
                    if (ysbVar == ysbVar4) {
                        i5 = i41;
                    } else {
                        int i42 = ysbVar.a.a.b.a;
                        int i43 = ysbVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (ysbVar4.m != ysbVar4.l) {
                                arrayList.remove(ysbVar4);
                                if (ysbVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = ysbVar4.l - i29;
                            ysbVar4.l = i44;
                            i5 = i41;
                            ysbVar4.d(ysbVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                ysbVar4.q -= i29;
                            }
                        }
                    }
                    i41 = i5 + 1;
                }
                i26 = i40;
                size2 = i39;
            }
            i26++;
        }
        int childCount3 = ftbVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            ysb e2 = ftbVar.e(i45);
            ftbVar.Q.k(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        ftbVar.E = i10;
        ftbVar.F = max;
        ftbVar.G = copyOf;
        ftbVar.setMeasuredDimension(i10, max);
    }

    @Override
    public final void requestLayout() {
        vsb vsbVar;
        super.requestLayout();
        vsb vsbVar2 = this.c;
        if (vsbVar2 != null && (vsbVar = this.d) != null) {
            vsbVar2.l();
            vsbVar.l();
        }
    }

    public void setAlignmentMode(int i) {
        this.h = i;
        requestLayout();
    }

    public void setBalancedColumns(boolean z) {
        if (this.S == z) {
            return;
        }
        this.S = z;
        requestLayout();
    }

    public void setColumnCount(int i) {
        this.c.n(i);
        i();
        requestLayout();
    }

    public void setColumnOrderPreserved(boolean z) {
        vsb vsbVar = this.c;
        vsbVar.u = z;
        vsbVar.k();
        i();
        requestLayout();
    }

    public void setDrawLines(boolean z) {
        this.H = z;
    }

    public void setFillWidth(boolean z) {
        if (this.y == z) {
            return;
        }
        this.y = z;
        requestLayout();
    }

    public void setMinimumCellHeight(int i) {
        this.x = i;
        requestLayout();
    }

    public void setOrientation(int i) {
        if (this.e != i) {
            this.e = i;
            i();
            requestLayout();
        }
    }

    public void setRenderWidth(int i) {
        int i2;
        int i3;
        int measuredWidth = getMeasuredWidth();
        this.E = Math.max(measuredWidth, i);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            ysb e = e(i4);
            if (measuredWidth > 0 && (i3 = this.E) != measuredWidth) {
                float f = measuredWidth;
                int round = Math.round((e.n * i3) / f);
                int round2 = Math.round(((e.n + e.o) * this.E) / f);
                e.p = round;
                e.k = Math.max(0, round2 - round);
                if (e.c != null && e.b != null) {
                    e.f();
                }
            } else {
                int i5 = e.n;
                e.p = i5;
                e.k = Math.max(0, (e.o + i5) - i5);
                if (e.c != null && e.b != null) {
                    e.f();
                }
            }
        }
        int[] iArr = this.G;
        if (iArr.length < 2) {
            this.F = getMeasuredHeight();
        } else {
            int length = iArr.length;
            int i6 = length - 1;
            int[] iArr2 = new int[i6];
            int i7 = 0;
            while (i7 < i6) {
                int[] iArr3 = this.G;
                int i8 = i7 + 1;
                iArr2[i7] = iArr3[i8] - iArr3[i7];
                i7 = i8;
            }
            for (int i9 = 0; i9 < getChildCount(); i9++) {
                ysb e2 = e(i9);
                xsb xsbVar = e2.b;
                if (xsbVar != null) {
                    i2 = xsbVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    zsb zsbVar = e2.a.a.b;
                    int max = Math.max(0, zsbVar.a);
                    int min = Math.min(i6, zsbVar.b);
                    if (max < min) {
                        int i10 = 0;
                        for (int i11 = max; i11 < min; i11++) {
                            i10 += iArr2[i11];
                        }
                        int max2 = Math.max(1, Math.round(e2.k / i2)) - i10;
                        while (max < min && max2 > 0) {
                            int i12 = min - max;
                            int i13 = ((max2 + i12) - 1) / i12;
                            iArr2[max] = iArr2[max] + i13;
                            max2 -= i13;
                            max++;
                        }
                    }
                }
            }
            int[] iArr4 = new int[length];
            int i14 = 0;
            while (i14 < i6) {
                int i15 = i14 + 1;
                iArr4[i15] = iArr4[i14] + iArr2[i14];
                i14 = i15;
            }
            this.F = iArr4[i6];
            for (int i16 = 0; i16 < getChildCount(); i16++) {
                ysb e3 = e(i16);
                zsb zsbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, zsbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, zsbVar2.b));
                int i17 = iArr4[max3];
                int i18 = iArr4[max4];
                e3.q = i17;
                e3.l = Math.max(0, i18 - i17);
                if (e3.c != null) {
                    e3.g();
                }
                this.Q.k(e3.b, e3.c());
            }
        }
        invalidate();
    }

    public void setRowCount(int i) {
        this.d.n(i);
        i();
        requestLayout();
    }

    public void setRowOrderPreserved(boolean z) {
        vsb vsbVar = this.d;
        vsbVar.u = z;
        vsbVar.k();
        i();
        requestLayout();
    }

    public void setRtl(boolean z) {
        this.J = z;
    }

    public void setStriped(boolean z) {
        this.I = z;
    }

    public void setUseDefaultMargins(boolean z) {
        this.f = z;
        requestLayout();
    }
}
