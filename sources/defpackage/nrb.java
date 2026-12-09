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
public final class nrb extends View {
    public static final zqb U = new zqb((byte) 0);
    public static final zqb V = new zqb((byte) 1);
    public static final zqb W = new zqb((byte) 3);
    public static final zqb a0 = new zqb((byte) 4);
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
    public final mrb Q;
    public final ArrayList R;
    public boolean S;
    public final lrb T;
    public final pub a;
    public int b;
    public final drb c;
    public final drb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public nrb(Context context, mrb mrbVar, pub pubVar) {
        super(context);
        this.c = new drb(this, true);
        this.d = new drb(this, false);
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
        this.a = pubVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = mrbVar;
        lrb lrbVar = new lrb(this, this);
        this.T = lrbVar;
        aqc.l(this, lrbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(irb irbVar, int i, int i2, int i3, int i4) {
        hrb hrbVar = new hrb(i, i2 + i);
        krb krbVar = irbVar.a;
        irbVar.a = new krb(krbVar.a, hrbVar, krbVar.c, krbVar.d);
        hrb hrbVar2 = new hrb(i3, i4 + i3);
        krb krbVar2 = irbVar.b;
        irbVar.b = new krb(krbVar2.a, hrbVar2, krbVar2.c, krbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        grb grbVar = new grb(this, arrayList.size());
        irb irbVar = new irb();
        hrb hrbVar = new hrb(i2, i4 + i2);
        zqb zqbVar = a0;
        irbVar.a = new krb(false, hrbVar, zqbVar, 0.0f);
        irbVar.b = new krb(false, new hrb(i, i3 + i), zqbVar, 0.0f);
        grbVar.a = irbVar;
        grbVar.j = i2;
        arrayList.add(grbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        grb grbVar = new grb(this, arrayList.size());
        grbVar.c = pagetablecell;
        irb irbVar = new irb();
        int i5 = pagetablecell.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        hrb hrbVar = new hrb(i2, i5 + i2);
        zqb zqbVar = a0;
        irbVar.a = new krb(false, hrbVar, zqbVar, 0.0f);
        irbVar.b = new krb(false, new hrb(i, i3 + i), zqbVar, 1.0f);
        grbVar.a = irbVar;
        grbVar.j = i2;
        arrayList.add(grbVar);
        if (pagetablecell.rowspan > 1) {
            this.L.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        drb drbVar;
        krb krbVar;
        krb krbVar2;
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
                drbVar = this.c;
            } else {
                drbVar = this.d;
            }
            int i3 = drbVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    irb irbVar = e(i6).a;
                    if (z) {
                        krbVar = irbVar.a;
                    } else {
                        krbVar = irbVar.b;
                    }
                    hrb hrbVar = krbVar.b;
                    boolean z2 = krbVar.a;
                    int a = hrbVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = hrbVar.a;
                        }
                        if (z) {
                            krbVar2 = irbVar.b;
                        } else {
                            krbVar2 = irbVar.a;
                        }
                        hrb hrbVar2 = krbVar2.b;
                        int a2 = hrbVar2.a();
                        int i7 = hrbVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (hrbVar2.a() <= 1024) {
                                boolean z3 = krbVar2.a;
                                int a3 = hrbVar2.a();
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
                                    l(irbVar, i4, a, i5, a3);
                                } else {
                                    l(irbVar, i5, a3, i4, a);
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
        lrb lrbVar = this.T;
        if (lrbVar != null && lrbVar.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final grb e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.R;
            if (i < arrayList.size()) {
                return (grb) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(grb grbVar, boolean z, boolean z2) {
        drb drbVar;
        int[] iArr;
        krb krbVar;
        int i;
        if (this.h == 1) {
            return g(grbVar, z, z2);
        }
        if (z) {
            drbVar = this.c;
        } else {
            drbVar = this.d;
        }
        if (z2) {
            if (drbVar.j == null) {
                drbVar.j = new int[drbVar.e() + 1];
            }
            if (!drbVar.k) {
                drbVar.b(true);
                drbVar.k = true;
            }
            iArr = drbVar.j;
        } else {
            if (drbVar.l == null) {
                drbVar.l = new int[drbVar.e() + 1];
            }
            if (!drbVar.m) {
                drbVar.b(false);
                drbVar.m = true;
            }
            iArr = drbVar.l;
        }
        irb irbVar = grbVar.a;
        if (z) {
            krbVar = irbVar.b;
        } else {
            krbVar = irbVar.a;
        }
        hrb hrbVar = krbVar.b;
        if (z2) {
            i = hrbVar.a;
        } else {
            i = hrbVar.b;
        }
        return iArr[i];
    }

    public final int g(grb grbVar, boolean z, boolean z2) {
        int i;
        krb krbVar;
        drb drbVar;
        boolean z3;
        irb irbVar = grbVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) irbVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) irbVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) irbVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) irbVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                krbVar = irbVar.b;
                drbVar = this.c;
            } else {
                krbVar = irbVar.a;
                drbVar = this.d;
            }
            hrb hrbVar = krbVar.b;
            if (z && this.J) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            drbVar.e();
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
        drb drbVar = this.c;
        drbVar.k();
        drb drbVar2 = this.d;
        drbVar2.k();
        if (drbVar != null && drbVar2 != null) {
            drbVar.l();
            drbVar2.l();
        }
    }

    public final void j(grb grbVar, int i, int i2, boolean z) {
        grbVar.d(f(grbVar, true, false) + f(grbVar, true, true) + i, f(grbVar, false, false) + f(grbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        krb krbVar;
        drb drbVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        xqb xqbVar;
        mrb mrbVar = this.Q;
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
            xqb[] xqbVarArr = new xqb[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                grb e = e(i9);
                irb irbVar = e.a;
                hrb hrbVar = irbVar.b.b;
                e.e(mrbVar.c(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) irbVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) irbVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) irbVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = hrbVar.a;
                        int a = hrbVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) irbVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        xqbVar = obj;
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
                        xqbVar = f9f.b(charSequence, textPaint, hrbVar.a, hrbVar.a(), i8, max, e.e);
                    }
                    xqbVarArr[i9] = xqbVar;
                    arrayList.add(xqbVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = f9f.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                grb e2 = e(i12);
                xqb xqbVar2 = xqbVarArr[i12];
                if (xqbVar2 != null) {
                    irb irbVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = xqbVar2.e;
                        ((ViewGroup.MarginLayoutParams) irbVar2).width = i6;
                    } else {
                        hrb hrbVar2 = irbVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, hrbVar2.a); max3 < Math.min(this.b, hrbVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(mrbVar.c(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) irbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) irbVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) irbVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            grb e3 = e(i14);
            irb irbVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(mrbVar.c(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) irbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) irbVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) irbVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) irbVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) irbVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) irbVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    krbVar = irbVar3.b;
                } else {
                    krbVar = irbVar3.a;
                }
                krb krbVar2 = krb.e;
                if (krbVar.a(z2) == a0) {
                    hrb hrbVar3 = krbVar.b;
                    if (z2) {
                        drbVar = this.c;
                    } else {
                        drbVar = this.d;
                    }
                    int[] g = drbVar.g();
                    int f = (g[hrbVar3.b] - g[hrbVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        frb frbVar = e3.b;
                        if (frbVar != null) {
                            i2 = frbVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int max5 = Math.max(1, Math.round(f / i2));
                            ((ViewGroup.MarginLayoutParams) irbVar3).height = max5;
                            e3.m = max5;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) irbVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) irbVar3).width, f, false);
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
        int f;
        int i6;
        nrb nrbVar = this;
        nrbVar.d();
        drb drbVar = nrbVar.d;
        drb drbVar2 = nrbVar.c;
        if (drbVar2 != null && drbVar != null) {
            drbVar2.l();
            drbVar.l();
        }
        nrbVar.b = 0;
        int childCount = nrbVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            nrbVar.b = Math.max(nrbVar.b, nrbVar.e(i7).a.b.b.b);
        }
        nrbVar.k(i, true);
        if (nrbVar.e == 0) {
            i3 = drbVar2.i(i);
            if (nrbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                drbVar2.v.a = i3;
                drbVar2.w.a = -i3;
                drbVar2.q = false;
                drbVar2.g();
            }
            nrbVar.k(i, false);
            i4 = drbVar.i(i2);
        } else {
            int i8 = drbVar.i(i2);
            nrbVar.k(i, false);
            i3 = drbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, nrbVar.getSuggestedMinimumHeight());
        nrbVar.setMeasuredDimension(i3, max);
        drbVar2.v.a = i3;
        drbVar2.w.a = -i3;
        drbVar2.q = false;
        drbVar2.g();
        drbVar.v.a = max;
        drbVar.w.a = -max;
        drbVar.q = false;
        drbVar.g();
        int[] g = drbVar2.g();
        int[] g2 = drbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = nrbVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = nrbVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            grb e = nrbVar.e(i11);
            irb irbVar = e.a;
            krb krbVar = irbVar.b;
            krb krbVar2 = irbVar.a;
            hrb hrbVar = krbVar.b;
            hrb hrbVar2 = krbVar2.b;
            int i12 = childCount2;
            int i13 = g[hrbVar.a];
            int i14 = g2[hrbVar2.a];
            int i15 = g[hrbVar.b] - i13;
            int i16 = g2[hrbVar2.b] - i14;
            int i17 = e.k;
            drb drbVar3 = drbVar;
            int i18 = e.l;
            zqb a = krbVar.a(true);
            zqb a2 = krbVar2.a(false);
            kv9 f2 = drbVar2.f();
            erb erbVar = (erb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            kv9 f3 = drbVar3.f();
            drb drbVar4 = drbVar2;
            erb erbVar2 = (erb) ((Object[]) f3.d)[((int[]) f3.b)[i11]];
            int b = a.b(e, i15 - erbVar.d(true));
            int b2 = a2.b(e, i16 - erbVar2.d(true));
            int f4 = nrbVar.f(e, true, true);
            int f5 = nrbVar.f(e, false, true);
            int f6 = nrbVar.f(e, true, false);
            int i19 = f4 + f6;
            int f7 = f5 + nrbVar.f(e, false, false);
            int a3 = erbVar.a(nrbVar, e, a, i17 + i19, true);
            nrbVar = this;
            int a4 = erbVar2.a(nrbVar, e, a2, i18 + f7, false);
            int c = a.c(i17, i15 - i19);
            int c2 = a2.c(i18, i16 - f7);
            int i20 = i13 + b + a3;
            if (!nrbVar.J) {
                f = f4 + i20;
            } else {
                f = bh4.f(i9, c, f6, i20);
            }
            int i21 = f;
            int i22 = i14 + b2 + a4 + f5;
            if (e.c != null) {
                if (c == e.k && c2 == e.l) {
                    i6 = 0;
                } else {
                    i6 = 0;
                    e.d(c, c2, false);
                }
                int i23 = e.m;
                if (i23 != 0 && i23 != c2) {
                    hrb hrbVar3 = e.a.a.b;
                    if (hrbVar3.b - hrbVar3.a <= 1) {
                        ArrayList arrayList2 = nrbVar.L;
                        int size = arrayList2.size();
                        int i24 = i6;
                        while (true) {
                            if (i24 < size) {
                                PointF pointF = (PointF) arrayList2.get(i24);
                                float f8 = pointF.x;
                                float f9 = e.a.a.b.a;
                                if (f8 > f9 || pointF.y <= f9) {
                                    i24++;
                                }
                            } else {
                                arrayList.add(e);
                                break;
                            }
                        }
                    }
                }
            }
            e.p = i21;
            e.q = i22;
            i10 = i11 + 1;
            drbVar = drbVar3;
            childCount2 = i12;
            drbVar2 = drbVar4;
        }
        int size2 = arrayList.size();
        int i25 = 0;
        while (i25 < size2) {
            grb grbVar = (grb) arrayList.get(i25);
            int i26 = grbVar.l;
            int i27 = grbVar.d;
            int i28 = i26 - grbVar.m;
            ArrayList arrayList3 = nrbVar.R;
            int size3 = arrayList3.size();
            for (int i29 = i27 + 1; i29 < size3; i29++) {
                grb grbVar2 = (grb) arrayList3.get(i29);
                if (grbVar.a.a.b.a != grbVar2.a.a.b.a) {
                    break;
                }
                int i30 = grbVar.m;
                int i31 = grbVar2.m;
                if (i30 < i31) {
                    z = true;
                    break;
                }
                int i32 = grbVar2.l - i31;
                if (i32 > 0) {
                    i28 = Math.min(i28, i32);
                }
            }
            z = false;
            if (!z) {
                int i33 = i27 - 1;
                while (true) {
                    if (i33 < 0) {
                        break;
                    }
                    grb grbVar3 = (grb) arrayList3.get(i33);
                    if (grbVar.a.a.b.a != grbVar3.a.a.b.a) {
                        break;
                    }
                    int i34 = grbVar.m;
                    int i35 = grbVar3.m;
                    if (i34 < i35) {
                        z = true;
                        break;
                    }
                    int i36 = grbVar3.l - i35;
                    if (i36 > 0) {
                        i28 = Math.min(i28, i36);
                    }
                    i33--;
                }
            }
            if (!z) {
                grbVar.l = grbVar.m;
                grbVar.g();
                max -= i28;
                int i37 = grbVar.a.a.b.a;
                while (true) {
                    i37++;
                    if (i37 >= copyOf.length) {
                        break;
                    }
                    copyOf[i37] = copyOf[i37] - i28;
                }
                int size4 = arrayList3.size();
                int i38 = size2;
                int i39 = i25;
                int i40 = 0;
                while (i40 < size4) {
                    grb grbVar4 = (grb) arrayList3.get(i40);
                    if (grbVar == grbVar4) {
                        i5 = i40;
                    } else {
                        int i41 = grbVar.a.a.b.a;
                        int i42 = grbVar4.a.a.b.a;
                        if (i41 == i42) {
                            if (grbVar4.m != grbVar4.l) {
                                arrayList.remove(grbVar4);
                                if (grbVar4.d < i27) {
                                    i39--;
                                }
                                i38--;
                            }
                            int i43 = grbVar4.l - i28;
                            grbVar4.l = i43;
                            i5 = i40;
                            grbVar4.d(grbVar4.k, i43, true);
                        } else {
                            i5 = i40;
                            if (i41 < i42) {
                                grbVar4.q -= i28;
                            }
                        }
                    }
                    i40 = i5 + 1;
                }
                i25 = i39;
                size2 = i38;
            }
            i25++;
        }
        int childCount3 = nrbVar.getChildCount();
        for (int i44 = 0; i44 < childCount3; i44++) {
            grb e2 = nrbVar.e(i44);
            nrbVar.Q.k(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        nrbVar.E = i9;
        nrbVar.F = max;
        nrbVar.G = copyOf;
        nrbVar.setMeasuredDimension(i9, max);
    }

    @Override
    public final void requestLayout() {
        drb drbVar;
        super.requestLayout();
        drb drbVar2 = this.c;
        if (drbVar2 != null && (drbVar = this.d) != null) {
            drbVar2.l();
            drbVar.l();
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
        drb drbVar = this.c;
        drbVar.u = z;
        drbVar.k();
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
            grb e = e(i4);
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
                grb e2 = e(i9);
                frb frbVar = e2.b;
                if (frbVar != null) {
                    i2 = frbVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    hrb hrbVar = e2.a.a.b;
                    int max = Math.max(0, hrbVar.a);
                    int min = Math.min(i6, hrbVar.b);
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
                grb e3 = e(i16);
                hrb hrbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, hrbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, hrbVar2.b));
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
        drb drbVar = this.d;
        drbVar.u = z;
        drbVar.k();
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
