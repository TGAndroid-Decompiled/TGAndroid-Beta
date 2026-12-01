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
public final class dob extends View {
    public static final pnb U = new pnb((byte) 0);
    public static final pnb V = new pnb((byte) 1);
    public static final pnb W = new pnb((byte) 3);
    public static final pnb a0 = new pnb((byte) 4);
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
    public final cob Q;
    public final ArrayList R;
    public boolean S;
    public final bob T;
    public final grb a;
    public int b;
    public final tnb c;
    public final tnb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public dob(Context context, cob cobVar, grb grbVar) {
        super(context);
        this.c = new tnb(this, true);
        this.d = new tnb(this, false);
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
        this.a = grbVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = cobVar;
        bob bobVar = new bob(this, this);
        this.T = bobVar;
        pmc.l(this, bobVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(ynb ynbVar, int i, int i2, int i3, int i4) {
        xnb xnbVar = new xnb(i, i2 + i);
        aob aobVar = ynbVar.a;
        ynbVar.a = new aob(aobVar.a, xnbVar, aobVar.c, aobVar.d);
        xnb xnbVar2 = new xnb(i3, i4 + i3);
        aob aobVar2 = ynbVar.b;
        ynbVar.b = new aob(aobVar2.a, xnbVar2, aobVar2.c, aobVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        wnb wnbVar = new wnb(this, arrayList.size());
        ynb ynbVar = new ynb();
        xnb xnbVar = new xnb(i2, i4 + i2);
        pnb pnbVar = a0;
        ynbVar.a = new aob(false, xnbVar, pnbVar, 0.0f);
        ynbVar.b = new aob(false, new xnb(i, i3 + i), pnbVar, 0.0f);
        wnbVar.a = ynbVar;
        wnbVar.j = i2;
        arrayList.add(wnbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        wnb wnbVar = new wnb(this, arrayList.size());
        wnbVar.c = pagetablecell;
        ynb ynbVar = new ynb();
        int i5 = pagetablecell.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        xnb xnbVar = new xnb(i2, i5 + i2);
        pnb pnbVar = a0;
        ynbVar.a = new aob(false, xnbVar, pnbVar, 0.0f);
        ynbVar.b = new aob(false, new xnb(i, i3 + i), pnbVar, 1.0f);
        wnbVar.a = ynbVar;
        wnbVar.j = i2;
        arrayList.add(wnbVar);
        if (pagetablecell.rowspan > 1) {
            this.L.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        tnb tnbVar;
        aob aobVar;
        aob aobVar2;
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
                tnbVar = this.c;
            } else {
                tnbVar = this.d;
            }
            int i3 = tnbVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    ynb ynbVar = e(i6).a;
                    if (z) {
                        aobVar = ynbVar.a;
                    } else {
                        aobVar = ynbVar.b;
                    }
                    xnb xnbVar = aobVar.b;
                    boolean z2 = aobVar.a;
                    int a = xnbVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = xnbVar.a;
                        }
                        if (z) {
                            aobVar2 = ynbVar.b;
                        } else {
                            aobVar2 = ynbVar.a;
                        }
                        xnb xnbVar2 = aobVar2.b;
                        int a2 = xnbVar2.a();
                        int i7 = xnbVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (xnbVar2.a() <= 1024) {
                                boolean z3 = aobVar2.a;
                                int a3 = xnbVar2.a();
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
                                    l(ynbVar, i4, a, i5, a3);
                                } else {
                                    l(ynbVar, i5, a3, i4, a);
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
        bob bobVar = this.T;
        if (bobVar != null && bobVar.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final wnb e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.R;
            if (i < arrayList.size()) {
                return (wnb) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(wnb wnbVar, boolean z, boolean z2) {
        tnb tnbVar;
        int[] iArr;
        aob aobVar;
        int i;
        if (this.h == 1) {
            return g(wnbVar, z, z2);
        }
        if (z) {
            tnbVar = this.c;
        } else {
            tnbVar = this.d;
        }
        if (z2) {
            if (tnbVar.j == null) {
                tnbVar.j = new int[tnbVar.e() + 1];
            }
            if (!tnbVar.k) {
                tnbVar.b(true);
                tnbVar.k = true;
            }
            iArr = tnbVar.j;
        } else {
            if (tnbVar.l == null) {
                tnbVar.l = new int[tnbVar.e() + 1];
            }
            if (!tnbVar.m) {
                tnbVar.b(false);
                tnbVar.m = true;
            }
            iArr = tnbVar.l;
        }
        ynb ynbVar = wnbVar.a;
        if (z) {
            aobVar = ynbVar.b;
        } else {
            aobVar = ynbVar.a;
        }
        xnb xnbVar = aobVar.b;
        if (z2) {
            i = xnbVar.a;
        } else {
            i = xnbVar.b;
        }
        return iArr[i];
    }

    public final int g(wnb wnbVar, boolean z, boolean z2) {
        int i;
        aob aobVar;
        tnb tnbVar;
        boolean z3;
        ynb ynbVar = wnbVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) ynbVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) ynbVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) ynbVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) ynbVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                aobVar = ynbVar.b;
                tnbVar = this.c;
            } else {
                aobVar = ynbVar.a;
                tnbVar = this.d;
            }
            xnb xnbVar = aobVar.b;
            if (z && this.J) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            tnbVar.e();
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
        tnb tnbVar = this.c;
        tnbVar.k();
        tnb tnbVar2 = this.d;
        tnbVar2.k();
        if (tnbVar != null && tnbVar2 != null) {
            tnbVar.l();
            tnbVar2.l();
        }
    }

    public final void j(wnb wnbVar, int i, int i2, boolean z) {
        wnbVar.d(f(wnbVar, true, false) + f(wnbVar, true, true) + i, f(wnbVar, false, false) + f(wnbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        aob aobVar;
        tnb tnbVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        nnb nnbVar;
        cob cobVar = this.Q;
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
            nnb[] nnbVarArr = new nnb[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                wnb e = e(i9);
                ynb ynbVar = e.a;
                xnb xnbVar = ynbVar.b.b;
                e.e(cobVar.c(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) ynbVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) ynbVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) ynbVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = xnbVar.a;
                        int a = xnbVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) ynbVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        nnbVar = obj;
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
                        nnbVar = o5f.b(charSequence, textPaint, xnbVar.a, xnbVar.a(), i8, max, e.e);
                    }
                    nnbVarArr[i9] = nnbVar;
                    arrayList.add(nnbVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = o5f.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                wnb e2 = e(i12);
                nnb nnbVar2 = nnbVarArr[i12];
                if (nnbVar2 != null) {
                    ynb ynbVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = nnbVar2.e;
                        ((ViewGroup.MarginLayoutParams) ynbVar2).width = i6;
                    } else {
                        xnb xnbVar2 = ynbVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, xnbVar2.a); max3 < Math.min(this.b, xnbVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(cobVar.c(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) ynbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) ynbVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) ynbVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            wnb e3 = e(i14);
            ynb ynbVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(cobVar.c(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) ynbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) ynbVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) ynbVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) ynbVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) ynbVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) ynbVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    aobVar = ynbVar3.b;
                } else {
                    aobVar = ynbVar3.a;
                }
                aob aobVar2 = aob.e;
                if (aobVar.a(z2) == a0) {
                    xnb xnbVar3 = aobVar.b;
                    if (z2) {
                        tnbVar = this.c;
                    } else {
                        tnbVar = this.d;
                    }
                    int[] g = tnbVar.g();
                    int f = (g[xnbVar3.b] - g[xnbVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        vnb vnbVar = e3.b;
                        if (vnbVar != null) {
                            i2 = vnbVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int max5 = Math.max(1, Math.round(f / i2));
                            ((ViewGroup.MarginLayoutParams) ynbVar3).height = max5;
                            e3.m = max5;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) ynbVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) ynbVar3).width, f, false);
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
        dob dobVar = this;
        dobVar.d();
        tnb tnbVar = dobVar.d;
        tnb tnbVar2 = dobVar.c;
        if (tnbVar2 != null && tnbVar != null) {
            tnbVar2.l();
            tnbVar.l();
        }
        dobVar.b = 0;
        int childCount = dobVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            dobVar.b = Math.max(dobVar.b, dobVar.e(i7).a.b.b.b);
        }
        dobVar.k(i, true);
        if (dobVar.e == 0) {
            i3 = tnbVar2.i(i);
            if (dobVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                tnbVar2.v.a = i3;
                tnbVar2.w.a = -i3;
                tnbVar2.q = false;
                tnbVar2.g();
            }
            dobVar.k(i, false);
            i4 = tnbVar.i(i2);
        } else {
            int i8 = tnbVar.i(i2);
            dobVar.k(i, false);
            i3 = tnbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, dobVar.getSuggestedMinimumHeight());
        dobVar.setMeasuredDimension(i3, max);
        tnbVar2.v.a = i3;
        tnbVar2.w.a = -i3;
        tnbVar2.q = false;
        tnbVar2.g();
        tnbVar.v.a = max;
        tnbVar.w.a = -max;
        tnbVar.q = false;
        tnbVar.g();
        int[] g = tnbVar2.g();
        int[] g2 = tnbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = dobVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = dobVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            wnb e = dobVar.e(i11);
            ynb ynbVar = e.a;
            aob aobVar = ynbVar.b;
            aob aobVar2 = ynbVar.a;
            xnb xnbVar = aobVar.b;
            xnb xnbVar2 = aobVar2.b;
            int i12 = childCount2;
            int i13 = g[xnbVar.a];
            int i14 = g2[xnbVar2.a];
            int i15 = g[xnbVar.b] - i13;
            int i16 = g2[xnbVar2.b] - i14;
            int i17 = e.k;
            tnb tnbVar3 = tnbVar;
            int i18 = e.l;
            pnb a = aobVar.a(true);
            pnb a2 = aobVar2.a(false);
            is9 f2 = tnbVar2.f();
            unb unbVar = (unb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            is9 f3 = tnbVar3.f();
            tnb tnbVar4 = tnbVar2;
            unb unbVar2 = (unb) ((Object[]) f3.d)[((int[]) f3.b)[i11]];
            int b = a.b(e, i15 - unbVar.d(true));
            int b2 = a2.b(e, i16 - unbVar2.d(true));
            int f4 = dobVar.f(e, true, true);
            int f5 = dobVar.f(e, false, true);
            int f6 = dobVar.f(e, true, false);
            int i19 = f4 + f6;
            int f7 = f5 + dobVar.f(e, false, false);
            int a3 = unbVar.a(dobVar, e, a, i17 + i19, true);
            dobVar = this;
            int a4 = unbVar2.a(dobVar, e, a2, i18 + f7, false);
            int c = a.c(i17, i15 - i19);
            int c2 = a2.c(i18, i16 - f7);
            int i20 = i13 + b + a3;
            if (!dobVar.J) {
                f = f4 + i20;
            } else {
                f = nf4.f(i9, c, f6, i20);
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
                    xnb xnbVar3 = e.a.a.b;
                    if (xnbVar3.b - xnbVar3.a <= 1) {
                        ArrayList arrayList2 = dobVar.L;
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
            tnbVar = tnbVar3;
            childCount2 = i12;
            tnbVar2 = tnbVar4;
        }
        int size2 = arrayList.size();
        int i25 = 0;
        while (i25 < size2) {
            wnb wnbVar = (wnb) arrayList.get(i25);
            int i26 = wnbVar.l;
            int i27 = wnbVar.d;
            int i28 = i26 - wnbVar.m;
            ArrayList arrayList3 = dobVar.R;
            int size3 = arrayList3.size();
            for (int i29 = i27 + 1; i29 < size3; i29++) {
                wnb wnbVar2 = (wnb) arrayList3.get(i29);
                if (wnbVar.a.a.b.a != wnbVar2.a.a.b.a) {
                    break;
                }
                int i30 = wnbVar.m;
                int i31 = wnbVar2.m;
                if (i30 < i31) {
                    z = true;
                    break;
                }
                int i32 = wnbVar2.l - i31;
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
                    wnb wnbVar3 = (wnb) arrayList3.get(i33);
                    if (wnbVar.a.a.b.a != wnbVar3.a.a.b.a) {
                        break;
                    }
                    int i34 = wnbVar.m;
                    int i35 = wnbVar3.m;
                    if (i34 < i35) {
                        z = true;
                        break;
                    }
                    int i36 = wnbVar3.l - i35;
                    if (i36 > 0) {
                        i28 = Math.min(i28, i36);
                    }
                    i33--;
                }
            }
            if (!z) {
                wnbVar.l = wnbVar.m;
                wnbVar.g();
                max -= i28;
                int i37 = wnbVar.a.a.b.a;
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
                    wnb wnbVar4 = (wnb) arrayList3.get(i40);
                    if (wnbVar == wnbVar4) {
                        i5 = i40;
                    } else {
                        int i41 = wnbVar.a.a.b.a;
                        int i42 = wnbVar4.a.a.b.a;
                        if (i41 == i42) {
                            if (wnbVar4.m != wnbVar4.l) {
                                arrayList.remove(wnbVar4);
                                if (wnbVar4.d < i27) {
                                    i39--;
                                }
                                i38--;
                            }
                            int i43 = wnbVar4.l - i28;
                            wnbVar4.l = i43;
                            i5 = i40;
                            wnbVar4.d(wnbVar4.k, i43, true);
                        } else {
                            i5 = i40;
                            if (i41 < i42) {
                                wnbVar4.q -= i28;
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
        int childCount3 = dobVar.getChildCount();
        for (int i44 = 0; i44 < childCount3; i44++) {
            wnb e2 = dobVar.e(i44);
            dobVar.Q.j(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        dobVar.E = i9;
        dobVar.F = max;
        dobVar.G = copyOf;
        dobVar.setMeasuredDimension(i9, max);
    }

    @Override
    public final void requestLayout() {
        tnb tnbVar;
        super.requestLayout();
        tnb tnbVar2 = this.c;
        if (tnbVar2 != null && (tnbVar = this.d) != null) {
            tnbVar2.l();
            tnbVar.l();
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
        tnb tnbVar = this.c;
        tnbVar.u = z;
        tnbVar.k();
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
            wnb e = e(i4);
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
                wnb e2 = e(i9);
                vnb vnbVar = e2.b;
                if (vnbVar != null) {
                    i2 = vnbVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    xnb xnbVar = e2.a.a.b;
                    int max = Math.max(0, xnbVar.a);
                    int min = Math.min(i6, xnbVar.b);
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
                wnb e3 = e(i16);
                xnb xnbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, xnbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, xnbVar2.b));
                int i17 = iArr4[max3];
                int i18 = iArr4[max4];
                e3.q = i17;
                e3.l = Math.max(0, i18 - i17);
                if (e3.c != null) {
                    e3.g();
                }
                this.Q.j(e3.b, e3.c());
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
        tnb tnbVar = this.d;
        tnbVar.u = z;
        tnbVar.k();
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
