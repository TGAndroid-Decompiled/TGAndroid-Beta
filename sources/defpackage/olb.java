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
public final class olb extends View {
    public static final alb U = new alb((byte) 0);
    public static final alb V = new alb((byte) 1);
    public static final alb W = new alb((byte) 3);
    public static final alb a0 = new alb((byte) 4);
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
    public final nlb Q;
    public final ArrayList R;
    public boolean S;
    public final mlb T;
    public final qob a;
    public int b;
    public final elb c;
    public final elb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public olb(Context context, nlb nlbVar, qob qobVar) {
        super(context);
        this.c = new elb(this, true);
        this.d = new elb(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = gl.M(8.0f);
        this.s = gl.M(9.0f);
        this.w = gl.M(12.0f);
        this.y = true;
        this.G = new int[0];
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new Path();
        this.N = new Path();
        this.O = new RectF();
        this.P = new float[8];
        this.R = new ArrayList();
        this.a = qobVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = nlbVar;
        mlb mlbVar = new mlb(this, this);
        this.T = mlbVar;
        zjc.l(this, mlbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(jlb jlbVar, int i, int i2, int i3, int i4) {
        ilb ilbVar = new ilb(i, i2 + i);
        llb llbVar = jlbVar.a;
        jlbVar.a = new llb(llbVar.a, ilbVar, llbVar.c, llbVar.d);
        ilb ilbVar2 = new ilb(i3, i4 + i3);
        llb llbVar2 = jlbVar.b;
        jlbVar.b = new llb(llbVar2.a, ilbVar2, llbVar2.c, llbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        hlb hlbVar = new hlb(this, arrayList.size());
        jlb jlbVar = new jlb();
        ilb ilbVar = new ilb(i2, i4 + i2);
        alb albVar = a0;
        jlbVar.a = new llb(false, ilbVar, albVar, 0.0f);
        jlbVar.b = new llb(false, new ilb(i, i3 + i), albVar, 0.0f);
        hlbVar.a = jlbVar;
        hlbVar.j = i2;
        arrayList.add(hlbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        hlb hlbVar = new hlb(this, arrayList.size());
        hlbVar.c = pagetablecell;
        jlb jlbVar = new jlb();
        int i5 = pagetablecell.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        ilb ilbVar = new ilb(i2, i5 + i2);
        alb albVar = a0;
        jlbVar.a = new llb(false, ilbVar, albVar, 0.0f);
        jlbVar.b = new llb(false, new ilb(i, i3 + i), albVar, 1.0f);
        hlbVar.a = jlbVar;
        hlbVar.j = i2;
        arrayList.add(hlbVar);
        if (pagetablecell.rowspan > 1) {
            this.L.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        elb elbVar;
        llb llbVar;
        llb llbVar2;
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
                elbVar = this.c;
            } else {
                elbVar = this.d;
            }
            int i3 = elbVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    jlb jlbVar = e(i6).a;
                    if (z) {
                        llbVar = jlbVar.a;
                    } else {
                        llbVar = jlbVar.b;
                    }
                    ilb ilbVar = llbVar.b;
                    boolean z2 = llbVar.a;
                    int a = ilbVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = ilbVar.a;
                        }
                        if (z) {
                            llbVar2 = jlbVar.b;
                        } else {
                            llbVar2 = jlbVar.a;
                        }
                        ilb ilbVar2 = llbVar2.b;
                        int a2 = ilbVar2.a();
                        int i7 = ilbVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (ilbVar2.a() <= 1024) {
                                boolean z3 = llbVar2.a;
                                int a3 = ilbVar2.a();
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
                                    l(jlbVar, i4, a, i5, a3);
                                } else {
                                    l(jlbVar, i5, a3, i4, a);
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
        mlb mlbVar = this.T;
        if (mlbVar != null && mlbVar.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final hlb e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.R;
            if (i < arrayList.size()) {
                return (hlb) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(hlb hlbVar, boolean z, boolean z2) {
        elb elbVar;
        int[] iArr;
        llb llbVar;
        int i;
        if (this.h == 1) {
            return g(hlbVar, z, z2);
        }
        if (z) {
            elbVar = this.c;
        } else {
            elbVar = this.d;
        }
        if (z2) {
            if (elbVar.j == null) {
                elbVar.j = new int[elbVar.e() + 1];
            }
            if (!elbVar.k) {
                elbVar.b(true);
                elbVar.k = true;
            }
            iArr = elbVar.j;
        } else {
            if (elbVar.l == null) {
                elbVar.l = new int[elbVar.e() + 1];
            }
            if (!elbVar.m) {
                elbVar.b(false);
                elbVar.m = true;
            }
            iArr = elbVar.l;
        }
        jlb jlbVar = hlbVar.a;
        if (z) {
            llbVar = jlbVar.b;
        } else {
            llbVar = jlbVar.a;
        }
        ilb ilbVar = llbVar.b;
        if (z2) {
            i = ilbVar.a;
        } else {
            i = ilbVar.b;
        }
        return iArr[i];
    }

    public final int g(hlb hlbVar, boolean z, boolean z2) {
        int i;
        llb llbVar;
        elb elbVar;
        boolean z3;
        jlb jlbVar = hlbVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) jlbVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) jlbVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) jlbVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) jlbVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                llbVar = jlbVar.b;
                elbVar = this.c;
            } else {
                llbVar = jlbVar.a;
                elbVar = this.d;
            }
            ilb ilbVar = llbVar.b;
            if (z && this.J) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            elbVar.e();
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
        elb elbVar = this.c;
        elbVar.k();
        elb elbVar2 = this.d;
        elbVar2.k();
        if (elbVar != null && elbVar2 != null) {
            elbVar.l();
            elbVar2.l();
        }
    }

    public final void j(hlb hlbVar, int i, int i2, boolean z) {
        hlbVar.d(f(hlbVar, true, false) + f(hlbVar, true, true) + i, f(hlbVar, false, false) + f(hlbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        llb llbVar;
        elb elbVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        ykb ykbVar;
        nlb nlbVar = this.Q;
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
            ykb[] ykbVarArr = new ykb[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                hlb e = e(i9);
                jlb jlbVar = e.a;
                ilb ilbVar = jlbVar.b.b;
                e.e(nlbVar.c(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) jlbVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) jlbVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) jlbVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = ilbVar.a;
                        int a = ilbVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) jlbVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        ykbVar = obj;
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
                        ykbVar = q2f.b(charSequence, textPaint, ilbVar.a, ilbVar.a(), i8, max, e.e);
                    }
                    ykbVarArr[i9] = ykbVar;
                    arrayList.add(ykbVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = q2f.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                hlb e2 = e(i12);
                ykb ykbVar2 = ykbVarArr[i12];
                if (ykbVar2 != null) {
                    jlb jlbVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = ykbVar2.e;
                        ((ViewGroup.MarginLayoutParams) jlbVar2).width = i6;
                    } else {
                        ilb ilbVar2 = jlbVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, ilbVar2.a); max3 < Math.min(this.b, ilbVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(nlbVar.c(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) jlbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) jlbVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) jlbVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            hlb e3 = e(i14);
            jlb jlbVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(nlbVar.c(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) jlbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) jlbVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) jlbVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) jlbVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) jlbVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) jlbVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    llbVar = jlbVar3.b;
                } else {
                    llbVar = jlbVar3.a;
                }
                llb llbVar2 = llb.e;
                if (llbVar.a(z2) == a0) {
                    ilb ilbVar3 = llbVar.b;
                    if (z2) {
                        elbVar = this.c;
                    } else {
                        elbVar = this.d;
                    }
                    int[] g = elbVar.g();
                    int f = (g[ilbVar3.b] - g[ilbVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        glb glbVar = e3.b;
                        if (glbVar != null) {
                            i2 = glbVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int max5 = Math.max(1, Math.round(f / i2));
                            ((ViewGroup.MarginLayoutParams) jlbVar3).height = max5;
                            e3.m = max5;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) jlbVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) jlbVar3).width, f, false);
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
        olb olbVar = this;
        olbVar.d();
        elb elbVar = olbVar.d;
        elb elbVar2 = olbVar.c;
        if (elbVar2 != null && elbVar != null) {
            elbVar2.l();
            elbVar.l();
        }
        olbVar.b = 0;
        int childCount = olbVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            olbVar.b = Math.max(olbVar.b, olbVar.e(i7).a.b.b.b);
        }
        olbVar.k(i, true);
        if (olbVar.e == 0) {
            i3 = elbVar2.i(i);
            if (olbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                elbVar2.v.a = i3;
                elbVar2.w.a = -i3;
                elbVar2.q = false;
                elbVar2.g();
            }
            olbVar.k(i, false);
            i4 = elbVar.i(i2);
        } else {
            int i8 = elbVar.i(i2);
            olbVar.k(i, false);
            i3 = elbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, olbVar.getSuggestedMinimumHeight());
        olbVar.setMeasuredDimension(i3, max);
        elbVar2.v.a = i3;
        elbVar2.w.a = -i3;
        elbVar2.q = false;
        elbVar2.g();
        elbVar.v.a = max;
        elbVar.w.a = -max;
        elbVar.q = false;
        elbVar.g();
        int[] g = elbVar2.g();
        int[] g2 = elbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = olbVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = olbVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            hlb e = olbVar.e(i11);
            jlb jlbVar = e.a;
            llb llbVar = jlbVar.b;
            llb llbVar2 = jlbVar.a;
            ilb ilbVar = llbVar.b;
            ilb ilbVar2 = llbVar2.b;
            int i12 = childCount2;
            int i13 = g[ilbVar.a];
            int i14 = g2[ilbVar2.a];
            int i15 = g[ilbVar.b] - i13;
            int i16 = g2[ilbVar2.b] - i14;
            int i17 = e.k;
            elb elbVar3 = elbVar;
            int i18 = e.l;
            alb a = llbVar.a(true);
            alb a2 = llbVar2.a(false);
            uq9 f2 = elbVar2.f();
            flb flbVar = (flb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            uq9 f3 = elbVar3.f();
            elb elbVar4 = elbVar2;
            flb flbVar2 = (flb) ((Object[]) f3.d)[((int[]) f3.b)[i11]];
            int b = a.b(e, i15 - flbVar.d(true));
            int b2 = a2.b(e, i16 - flbVar2.d(true));
            int f4 = olbVar.f(e, true, true);
            int f5 = olbVar.f(e, false, true);
            int f6 = olbVar.f(e, true, false);
            int i19 = f4 + f6;
            int f7 = f5 + olbVar.f(e, false, false);
            int a3 = flbVar.a(olbVar, e, a, i17 + i19, true);
            olbVar = this;
            int a4 = flbVar2.a(olbVar, e, a2, i18 + f7, false);
            int c = a.c(i17, i15 - i19);
            int c2 = a2.c(i18, i16 - f7);
            int i20 = i13 + b + a3;
            if (!olbVar.J) {
                f = f4 + i20;
            } else {
                f = me4.f(i9, c, f6, i20);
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
                    ilb ilbVar3 = e.a.a.b;
                    if (ilbVar3.b - ilbVar3.a <= 1) {
                        ArrayList arrayList2 = olbVar.L;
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
            elbVar = elbVar3;
            childCount2 = i12;
            elbVar2 = elbVar4;
        }
        int size2 = arrayList.size();
        int i25 = 0;
        while (i25 < size2) {
            hlb hlbVar = (hlb) arrayList.get(i25);
            int i26 = hlbVar.l;
            int i27 = hlbVar.d;
            int i28 = i26 - hlbVar.m;
            ArrayList arrayList3 = olbVar.R;
            int size3 = arrayList3.size();
            for (int i29 = i27 + 1; i29 < size3; i29++) {
                hlb hlbVar2 = (hlb) arrayList3.get(i29);
                if (hlbVar.a.a.b.a != hlbVar2.a.a.b.a) {
                    break;
                }
                int i30 = hlbVar.m;
                int i31 = hlbVar2.m;
                if (i30 < i31) {
                    z = true;
                    break;
                }
                int i32 = hlbVar2.l - i31;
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
                    hlb hlbVar3 = (hlb) arrayList3.get(i33);
                    if (hlbVar.a.a.b.a != hlbVar3.a.a.b.a) {
                        break;
                    }
                    int i34 = hlbVar.m;
                    int i35 = hlbVar3.m;
                    if (i34 < i35) {
                        z = true;
                        break;
                    }
                    int i36 = hlbVar3.l - i35;
                    if (i36 > 0) {
                        i28 = Math.min(i28, i36);
                    }
                    i33--;
                }
            }
            if (!z) {
                hlbVar.l = hlbVar.m;
                hlbVar.g();
                max -= i28;
                int i37 = hlbVar.a.a.b.a;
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
                    hlb hlbVar4 = (hlb) arrayList3.get(i40);
                    if (hlbVar == hlbVar4) {
                        i5 = i40;
                    } else {
                        int i41 = hlbVar.a.a.b.a;
                        int i42 = hlbVar4.a.a.b.a;
                        if (i41 == i42) {
                            if (hlbVar4.m != hlbVar4.l) {
                                arrayList.remove(hlbVar4);
                                if (hlbVar4.d < i27) {
                                    i39--;
                                }
                                i38--;
                            }
                            int i43 = hlbVar4.l - i28;
                            hlbVar4.l = i43;
                            i5 = i40;
                            hlbVar4.d(hlbVar4.k, i43, true);
                        } else {
                            i5 = i40;
                            if (i41 < i42) {
                                hlbVar4.q -= i28;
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
        int childCount3 = olbVar.getChildCount();
        for (int i44 = 0; i44 < childCount3; i44++) {
            hlb e2 = olbVar.e(i44);
            olbVar.Q.g(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        olbVar.E = i9;
        olbVar.F = max;
        olbVar.G = copyOf;
        olbVar.setMeasuredDimension(i9, max);
    }

    @Override
    public final void requestLayout() {
        elb elbVar;
        super.requestLayout();
        elb elbVar2 = this.c;
        if (elbVar2 != null && (elbVar = this.d) != null) {
            elbVar2.l();
            elbVar.l();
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
        elb elbVar = this.c;
        elbVar.u = z;
        elbVar.k();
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
            hlb e = e(i4);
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
                hlb e2 = e(i9);
                glb glbVar = e2.b;
                if (glbVar != null) {
                    i2 = glbVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    ilb ilbVar = e2.a.a.b;
                    int max = Math.max(0, ilbVar.a);
                    int min = Math.min(i6, ilbVar.b);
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
                hlb e3 = e(i16);
                ilb ilbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, ilbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, ilbVar2.b));
                int i17 = iArr4[max3];
                int i18 = iArr4[max4];
                e3.q = i17;
                e3.l = Math.max(0, i18 - i17);
                if (e3.c != null) {
                    e3.g();
                }
                this.Q.g(e3.b, e3.c());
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
        elb elbVar = this.d;
        elbVar.u = z;
        elbVar.k();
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
