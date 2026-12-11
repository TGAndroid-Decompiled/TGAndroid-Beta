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
public final class jrb extends View {
    public static final vqb U = new vqb((byte) 0);
    public static final vqb V = new vqb((byte) 1);
    public static final vqb W = new vqb((byte) 3);
    public static final vqb a0 = new vqb((byte) 4);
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
    public final irb Q;
    public final ArrayList R;
    public boolean S;
    public final hrb T;
    public final lub a;
    public int b;
    public final zqb c;
    public final zqb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public jrb(Context context, irb irbVar, lub lubVar) {
        super(context);
        this.c = new zqb(this, true);
        this.d = new zqb(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = am.M(8.0f);
        this.s = am.M(9.0f);
        this.w = am.M(12.0f);
        this.y = true;
        this.G = new int[0];
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new Path();
        this.N = new Path();
        this.O = new RectF();
        this.P = new float[8];
        this.R = new ArrayList();
        this.a = lubVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = irbVar;
        hrb hrbVar = new hrb(this, this);
        this.T = hrbVar;
        qpc.l(this, hrbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(erb erbVar, int i, int i2, int i3, int i4) {
        drb drbVar = new drb(i, i2 + i);
        grb grbVar = erbVar.a;
        erbVar.a = new grb(grbVar.a, drbVar, grbVar.c, grbVar.d);
        drb drbVar2 = new drb(i3, i4 + i3);
        grb grbVar2 = erbVar.b;
        erbVar.b = new grb(grbVar2.a, drbVar2, grbVar2.c, grbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        crb crbVar = new crb(this, arrayList.size());
        erb erbVar = new erb();
        drb drbVar = new drb(i2, i4 + i2);
        vqb vqbVar = a0;
        erbVar.a = new grb(false, drbVar, vqbVar, 0.0f);
        erbVar.b = new grb(false, new drb(i, i3 + i), vqbVar, 0.0f);
        crbVar.a = erbVar;
        crbVar.j = i2;
        arrayList.add(crbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        crb crbVar = new crb(this, arrayList.size());
        crbVar.c = pagetablecell;
        erb erbVar = new erb();
        int i5 = pagetablecell.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        drb drbVar = new drb(i2, i5 + i2);
        vqb vqbVar = a0;
        erbVar.a = new grb(false, drbVar, vqbVar, 0.0f);
        erbVar.b = new grb(false, new drb(i, i3 + i), vqbVar, 1.0f);
        crbVar.a = erbVar;
        crbVar.j = i2;
        arrayList.add(crbVar);
        if (pagetablecell.rowspan > 1) {
            this.L.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        zqb zqbVar;
        grb grbVar;
        grb grbVar2;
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
                zqbVar = this.c;
            } else {
                zqbVar = this.d;
            }
            int i3 = zqbVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    erb erbVar = e(i6).a;
                    if (z) {
                        grbVar = erbVar.a;
                    } else {
                        grbVar = erbVar.b;
                    }
                    drb drbVar = grbVar.b;
                    boolean z2 = grbVar.a;
                    int a = drbVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = drbVar.a;
                        }
                        if (z) {
                            grbVar2 = erbVar.b;
                        } else {
                            grbVar2 = erbVar.a;
                        }
                        drb drbVar2 = grbVar2.b;
                        int a2 = drbVar2.a();
                        int i7 = drbVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (drbVar2.a() <= 1024) {
                                boolean z3 = grbVar2.a;
                                int a3 = drbVar2.a();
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
                                    l(erbVar, i4, a, i5, a3);
                                } else {
                                    l(erbVar, i5, a3, i4, a);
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
        hrb hrbVar = this.T;
        if (hrbVar != null && hrbVar.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final crb e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.R;
            if (i < arrayList.size()) {
                return (crb) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(crb crbVar, boolean z, boolean z2) {
        zqb zqbVar;
        int[] iArr;
        grb grbVar;
        int i;
        if (this.h == 1) {
            return g(crbVar, z, z2);
        }
        if (z) {
            zqbVar = this.c;
        } else {
            zqbVar = this.d;
        }
        if (z2) {
            if (zqbVar.j == null) {
                zqbVar.j = new int[zqbVar.e() + 1];
            }
            if (!zqbVar.k) {
                zqbVar.b(true);
                zqbVar.k = true;
            }
            iArr = zqbVar.j;
        } else {
            if (zqbVar.l == null) {
                zqbVar.l = new int[zqbVar.e() + 1];
            }
            if (!zqbVar.m) {
                zqbVar.b(false);
                zqbVar.m = true;
            }
            iArr = zqbVar.l;
        }
        erb erbVar = crbVar.a;
        if (z) {
            grbVar = erbVar.b;
        } else {
            grbVar = erbVar.a;
        }
        drb drbVar = grbVar.b;
        if (z2) {
            i = drbVar.a;
        } else {
            i = drbVar.b;
        }
        return iArr[i];
    }

    public final int g(crb crbVar, boolean z, boolean z2) {
        int i;
        grb grbVar;
        zqb zqbVar;
        boolean z3;
        erb erbVar = crbVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) erbVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) erbVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) erbVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) erbVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                grbVar = erbVar.b;
                zqbVar = this.c;
            } else {
                grbVar = erbVar.a;
                zqbVar = this.d;
            }
            drb drbVar = grbVar.b;
            if (z && this.J) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            zqbVar.e();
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
        zqb zqbVar = this.c;
        zqbVar.k();
        zqb zqbVar2 = this.d;
        zqbVar2.k();
        if (zqbVar != null && zqbVar2 != null) {
            zqbVar.l();
            zqbVar2.l();
        }
    }

    public final void j(crb crbVar, int i, int i2, boolean z) {
        crbVar.d(f(crbVar, true, false) + f(crbVar, true, true) + i, f(crbVar, false, false) + f(crbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        grb grbVar;
        zqb zqbVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        tqb tqbVar;
        irb irbVar = this.Q;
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
            tqb[] tqbVarArr = new tqb[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                crb e = e(i9);
                erb erbVar = e.a;
                drb drbVar = erbVar.b.b;
                e.e(irbVar.c(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) erbVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) erbVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) erbVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = drbVar.a;
                        int a = drbVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) erbVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        tqbVar = obj;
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
                        tqbVar = w8f.b(charSequence, textPaint, drbVar.a, drbVar.a(), i8, max, e.e);
                    }
                    tqbVarArr[i9] = tqbVar;
                    arrayList.add(tqbVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = w8f.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                crb e2 = e(i12);
                tqb tqbVar2 = tqbVarArr[i12];
                if (tqbVar2 != null) {
                    erb erbVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = tqbVar2.e;
                        ((ViewGroup.MarginLayoutParams) erbVar2).width = i6;
                    } else {
                        drb drbVar2 = erbVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, drbVar2.a); max3 < Math.min(this.b, drbVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(irbVar.c(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) erbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) erbVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) erbVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            crb e3 = e(i14);
            erb erbVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(irbVar.c(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) erbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) erbVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) erbVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) erbVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) erbVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) erbVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    grbVar = erbVar3.b;
                } else {
                    grbVar = erbVar3.a;
                }
                grb grbVar2 = grb.e;
                if (grbVar.a(z2) == a0) {
                    drb drbVar3 = grbVar.b;
                    if (z2) {
                        zqbVar = this.c;
                    } else {
                        zqbVar = this.d;
                    }
                    int[] g = zqbVar.g();
                    int f = (g[drbVar3.b] - g[drbVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        brb brbVar = e3.b;
                        if (brbVar != null) {
                            i2 = brbVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int max5 = Math.max(1, Math.round(f / i2));
                            ((ViewGroup.MarginLayoutParams) erbVar3).height = max5;
                            e3.m = max5;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) erbVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) erbVar3).width, f, false);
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
        jrb jrbVar = this;
        jrbVar.d();
        zqb zqbVar = jrbVar.d;
        zqb zqbVar2 = jrbVar.c;
        if (zqbVar2 != null && zqbVar != null) {
            zqbVar2.l();
            zqbVar.l();
        }
        jrbVar.b = 0;
        int childCount = jrbVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            jrbVar.b = Math.max(jrbVar.b, jrbVar.e(i7).a.b.b.b);
        }
        jrbVar.k(i, true);
        if (jrbVar.e == 0) {
            i3 = zqbVar2.i(i);
            if (jrbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                zqbVar2.v.a = i3;
                zqbVar2.w.a = -i3;
                zqbVar2.q = false;
                zqbVar2.g();
            }
            jrbVar.k(i, false);
            i4 = zqbVar.i(i2);
        } else {
            int i8 = zqbVar.i(i2);
            jrbVar.k(i, false);
            i3 = zqbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, jrbVar.getSuggestedMinimumHeight());
        jrbVar.setMeasuredDimension(i3, max);
        zqbVar2.v.a = i3;
        zqbVar2.w.a = -i3;
        zqbVar2.q = false;
        zqbVar2.g();
        zqbVar.v.a = max;
        zqbVar.w.a = -max;
        zqbVar.q = false;
        zqbVar.g();
        int[] g = zqbVar2.g();
        int[] g2 = zqbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = jrbVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = jrbVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            crb e = jrbVar.e(i11);
            erb erbVar = e.a;
            grb grbVar = erbVar.b;
            grb grbVar2 = erbVar.a;
            drb drbVar = grbVar.b;
            drb drbVar2 = grbVar2.b;
            int i12 = childCount2;
            int i13 = g[drbVar.a];
            int i14 = g2[drbVar2.a];
            int i15 = g[drbVar.b] - i13;
            int i16 = g2[drbVar2.b] - i14;
            int i17 = e.k;
            zqb zqbVar3 = zqbVar;
            int i18 = e.l;
            vqb a = grbVar.a(true);
            vqb a2 = grbVar2.a(false);
            op9 f2 = zqbVar2.f();
            arb arbVar = (arb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            op9 f3 = zqbVar3.f();
            zqb zqbVar4 = zqbVar2;
            arb arbVar2 = (arb) ((Object[]) f3.d)[((int[]) f3.b)[i11]];
            int b = a.b(e, i15 - arbVar.d(true));
            int b2 = a2.b(e, i16 - arbVar2.d(true));
            int f4 = jrbVar.f(e, true, true);
            int f5 = jrbVar.f(e, false, true);
            int f6 = jrbVar.f(e, true, false);
            int i19 = f4 + f6;
            int f7 = f5 + jrbVar.f(e, false, false);
            int a3 = arbVar.a(jrbVar, e, a, i17 + i19, true);
            jrbVar = this;
            int a4 = arbVar2.a(jrbVar, e, a2, i18 + f7, false);
            int c = a.c(i17, i15 - i19);
            int c2 = a2.c(i18, i16 - f7);
            int i20 = i13 + b + a3;
            if (!jrbVar.J) {
                f = f4 + i20;
            } else {
                f = ah4.f(i9, c, f6, i20);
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
                    drb drbVar3 = e.a.a.b;
                    if (drbVar3.b - drbVar3.a <= 1) {
                        ArrayList arrayList2 = jrbVar.L;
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
            zqbVar = zqbVar3;
            childCount2 = i12;
            zqbVar2 = zqbVar4;
        }
        int size2 = arrayList.size();
        int i25 = 0;
        while (i25 < size2) {
            crb crbVar = (crb) arrayList.get(i25);
            int i26 = crbVar.l;
            int i27 = crbVar.d;
            int i28 = i26 - crbVar.m;
            ArrayList arrayList3 = jrbVar.R;
            int size3 = arrayList3.size();
            for (int i29 = i27 + 1; i29 < size3; i29++) {
                crb crbVar2 = (crb) arrayList3.get(i29);
                if (crbVar.a.a.b.a != crbVar2.a.a.b.a) {
                    break;
                }
                int i30 = crbVar.m;
                int i31 = crbVar2.m;
                if (i30 < i31) {
                    z = true;
                    break;
                }
                int i32 = crbVar2.l - i31;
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
                    crb crbVar3 = (crb) arrayList3.get(i33);
                    if (crbVar.a.a.b.a != crbVar3.a.a.b.a) {
                        break;
                    }
                    int i34 = crbVar.m;
                    int i35 = crbVar3.m;
                    if (i34 < i35) {
                        z = true;
                        break;
                    }
                    int i36 = crbVar3.l - i35;
                    if (i36 > 0) {
                        i28 = Math.min(i28, i36);
                    }
                    i33--;
                }
            }
            if (!z) {
                crbVar.l = crbVar.m;
                crbVar.g();
                max -= i28;
                int i37 = crbVar.a.a.b.a;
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
                    crb crbVar4 = (crb) arrayList3.get(i40);
                    if (crbVar == crbVar4) {
                        i5 = i40;
                    } else {
                        int i41 = crbVar.a.a.b.a;
                        int i42 = crbVar4.a.a.b.a;
                        if (i41 == i42) {
                            if (crbVar4.m != crbVar4.l) {
                                arrayList.remove(crbVar4);
                                if (crbVar4.d < i27) {
                                    i39--;
                                }
                                i38--;
                            }
                            int i43 = crbVar4.l - i28;
                            crbVar4.l = i43;
                            i5 = i40;
                            crbVar4.d(crbVar4.k, i43, true);
                        } else {
                            i5 = i40;
                            if (i41 < i42) {
                                crbVar4.q -= i28;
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
        int childCount3 = jrbVar.getChildCount();
        for (int i44 = 0; i44 < childCount3; i44++) {
            crb e2 = jrbVar.e(i44);
            jrbVar.Q.k(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        jrbVar.E = i9;
        jrbVar.F = max;
        jrbVar.G = copyOf;
        jrbVar.setMeasuredDimension(i9, max);
    }

    @Override
    public final void requestLayout() {
        zqb zqbVar;
        super.requestLayout();
        zqb zqbVar2 = this.c;
        if (zqbVar2 != null && (zqbVar = this.d) != null) {
            zqbVar2.l();
            zqbVar.l();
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
        zqb zqbVar = this.c;
        zqbVar.u = z;
        zqbVar.k();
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
            crb e = e(i4);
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
                crb e2 = e(i9);
                brb brbVar = e2.b;
                if (brbVar != null) {
                    i2 = brbVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    drb drbVar = e2.a.a.b;
                    int max = Math.max(0, drbVar.a);
                    int min = Math.min(i6, drbVar.b);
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
                crb e3 = e(i16);
                drb drbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, drbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, drbVar2.b));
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
        zqb zqbVar = this.d;
        zqbVar.u = z;
        zqbVar.k();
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
