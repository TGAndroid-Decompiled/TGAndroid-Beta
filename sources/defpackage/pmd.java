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
public final class pmd extends View {
    public static final bmd a0 = new bmd((byte) 0);
    public static final bmd b0 = new bmd((byte) 1);
    public static final bmd c0 = new bmd((byte) 3);
    public static final bmd d0 = new bmd((byte) 4);
    public int H;
    public int I;
    public int[] J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final ArrayList N;
    public final ArrayList O;
    private Path P;
    private Path Q;
    public final RectF R;
    public final float[] S;
    public final omd T;
    public final ArrayList U;
    public boolean V;
    public final nmd W;
    public final qpd a;
    public int b;
    public final fmd c;
    public final fmd d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public pmd(Context context, omd omdVar, qpd qpdVar) {
        super(context);
        this.c = new fmd(this, true);
        this.d = new fmd(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = an.M(8.0f);
        this.s = an.M(9.0f);
        this.w = an.M(12.0f);
        this.y = true;
        this.J = new int[0];
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new Path();
        this.Q = new Path();
        this.R = new RectF();
        this.S = new float[8];
        this.U = new ArrayList();
        this.a = qpdVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.T = omdVar;
        nmd nmdVar = new nmd(this, this);
        this.W = nmdVar;
        sne.l(this, nmdVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(kmd kmdVar, int i, int i2, int i3, int i4) {
        jmd jmdVar = new jmd(i, i2 + i);
        mmd mmdVar = kmdVar.a;
        kmdVar.a = new mmd(mmdVar.a, jmdVar, mmdVar.c, mmdVar.d);
        jmd jmdVar2 = new jmd(i3, i4 + i3);
        mmd mmdVar2 = kmdVar.b;
        kmdVar.b = new mmd(mmdVar2.a, jmdVar2, mmdVar2.c, mmdVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.U;
        imd imdVar = new imd(this, arrayList.size());
        kmd kmdVar = new kmd();
        jmd jmdVar = new jmd(i2, i4 + i2);
        bmd bmdVar = d0;
        kmdVar.a = new mmd(false, jmdVar, bmdVar, 0.0f);
        kmdVar.b = new mmd(false, new jmd(i, i3 + i), bmdVar, 0.0f);
        imdVar.a = kmdVar;
        imdVar.j = i2;
        arrayList.add(imdVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.U;
        imd imdVar = new imd(this, arrayList.size());
        imdVar.c = pagetablecell;
        kmd kmdVar = new kmd();
        int i5 = pagetablecell.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        jmd jmdVar = new jmd(i2, i5 + i2);
        bmd bmdVar = d0;
        kmdVar.a = new mmd(false, jmdVar, bmdVar, 0.0f);
        kmdVar.b = new mmd(false, new jmd(i, i3 + i), bmdVar, 1.0f);
        imdVar.a = kmdVar;
        imdVar.j = i2;
        arrayList.add(imdVar);
        if (pagetablecell.rowspan > 1) {
            this.O.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        fmd fmdVar;
        mmd mmdVar;
        mmd mmdVar2;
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
                fmdVar = this.c;
            } else {
                fmdVar = this.d;
            }
            int i3 = fmdVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    kmd kmdVar = e(i6).a;
                    if (z) {
                        mmdVar = kmdVar.a;
                    } else {
                        mmdVar = kmdVar.b;
                    }
                    jmd jmdVar = mmdVar.b;
                    boolean z2 = mmdVar.a;
                    int a = jmdVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = jmdVar.a;
                        }
                        if (z) {
                            mmdVar2 = kmdVar.b;
                        } else {
                            mmdVar2 = kmdVar.a;
                        }
                        jmd jmdVar2 = mmdVar2.b;
                        int a2 = jmdVar2.a();
                        int i7 = jmdVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (jmdVar2.a() <= 1024) {
                                boolean z3 = mmdVar2.a;
                                int a3 = jmdVar2.a();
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
                                    l(kmdVar, i4, a, i5, a3);
                                } else {
                                    l(kmdVar, i5, a3, i4, a);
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
        nmd nmdVar = this.W;
        if (nmdVar != null && nmdVar.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final imd e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.U;
            if (i < arrayList.size()) {
                return (imd) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(imd imdVar, boolean z, boolean z2) {
        fmd fmdVar;
        int[] iArr;
        mmd mmdVar;
        int i;
        if (this.h == 1) {
            return g(imdVar, z, z2);
        }
        if (z) {
            fmdVar = this.c;
        } else {
            fmdVar = this.d;
        }
        if (z2) {
            if (fmdVar.j == null) {
                fmdVar.j = new int[fmdVar.e() + 1];
            }
            if (!fmdVar.k) {
                fmdVar.b(true);
                fmdVar.k = true;
            }
            iArr = fmdVar.j;
        } else {
            if (fmdVar.l == null) {
                fmdVar.l = new int[fmdVar.e() + 1];
            }
            if (!fmdVar.m) {
                fmdVar.b(false);
                fmdVar.m = true;
            }
            iArr = fmdVar.l;
        }
        kmd kmdVar = imdVar.a;
        if (z) {
            mmdVar = kmdVar.b;
        } else {
            mmdVar = kmdVar.a;
        }
        jmd jmdVar = mmdVar.b;
        if (z2) {
            i = jmdVar.a;
        } else {
            i = jmdVar.b;
        }
        return iArr[i];
    }

    public final int g(imd imdVar, boolean z, boolean z2) {
        int i;
        mmd mmdVar;
        fmd fmdVar;
        boolean z3;
        kmd kmdVar = imdVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) kmdVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) kmdVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) kmdVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) kmdVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                mmdVar = kmdVar.b;
                fmdVar = this.c;
            } else {
                mmdVar = kmdVar.a;
                fmdVar = this.d;
            }
            jmd jmdVar = mmdVar.b;
            if (z && this.M) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            fmdVar.e();
            return 0;
        }
        return i;
    }

    public int getAlignmentMode() {
        return this.h;
    }

    public int getChildCount() {
        return this.U.size();
    }

    public int getColumnCount() {
        return this.c.e();
    }

    public int getOrientation() {
        return this.e;
    }

    public int getRenderHeight() {
        return this.I;
    }

    public int getRowCount() {
        return this.d.e();
    }

    public boolean getUseDefaultMargins() {
        return this.f;
    }

    public final void i() {
        this.n = 0;
        fmd fmdVar = this.c;
        fmdVar.k();
        fmd fmdVar2 = this.d;
        fmdVar2.k();
        if (fmdVar != null && fmdVar2 != null) {
            fmdVar.l();
            fmdVar2.l();
        }
    }

    public final void j(imd imdVar, int i, int i2, boolean z) {
        imdVar.d(f(imdVar, true, false) + f(imdVar, true, true) + i, f(imdVar, false, false) + f(imdVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        mmd mmdVar;
        fmd fmdVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        zld zldVar;
        omd omdVar = this.T;
        int i7 = 0;
        if (z && this.V && this.e == 0) {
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
            zld[] zldVarArr = new zld[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                imd e = e(i9);
                kmd kmdVar = e.a;
                jmd jmdVar = kmdVar.b.b;
                e.e(omdVar.c(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) kmdVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) kmdVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) kmdVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = jmdVar.a;
                        int a = jmdVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) kmdVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        zldVar = obj;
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
                        zldVar = v7h.b(charSequence, textPaint, jmdVar.a, jmdVar.a(), i8, max, e.e);
                    }
                    zldVarArr[i9] = zldVar;
                    arrayList.add(zldVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = v7h.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                imd e2 = e(i12);
                zld zldVar2 = zldVarArr[i12];
                if (zldVar2 != null) {
                    kmd kmdVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = zldVar2.e;
                        ((ViewGroup.MarginLayoutParams) kmdVar2).width = i6;
                    } else {
                        jmd jmdVar2 = kmdVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, jmdVar2.a); max3 < Math.min(this.b, jmdVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(omdVar.c(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) kmdVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) kmdVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) kmdVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            imd e3 = e(i14);
            kmd kmdVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(omdVar.c(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) kmdVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) kmdVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) kmdVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) kmdVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) kmdVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) kmdVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    mmdVar = kmdVar3.b;
                } else {
                    mmdVar = kmdVar3.a;
                }
                mmd mmdVar2 = mmd.e;
                if (mmdVar.a(z2) == d0) {
                    jmd jmdVar3 = mmdVar.b;
                    if (z2) {
                        fmdVar = this.c;
                    } else {
                        fmdVar = this.d;
                    }
                    int[] g = fmdVar.g();
                    int f = (g[jmdVar3.b] - g[jmdVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        hmd hmdVar = e3.b;
                        if (hmdVar != null) {
                            i2 = hmdVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int e4 = de9.e(f, i2, 1);
                            ((ViewGroup.MarginLayoutParams) kmdVar3).height = e4;
                            e3.m = e4;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) kmdVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) kmdVar3).width, f, false);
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
        pmd pmdVar = this;
        pmdVar.d();
        fmd fmdVar = pmdVar.d;
        fmd fmdVar2 = pmdVar.c;
        if (fmdVar2 != null && fmdVar != null) {
            fmdVar2.l();
            fmdVar.l();
        }
        pmdVar.b = 0;
        int childCount = pmdVar.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            pmdVar.b = Math.max(pmdVar.b, pmdVar.e(i8).a.b.b.b);
        }
        pmdVar.k(i, true);
        if (pmdVar.e == 0) {
            i3 = fmdVar2.i(i);
            if (pmdVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                fmdVar2.v.a = i3;
                fmdVar2.w.a = -i3;
                fmdVar2.q = false;
                fmdVar2.g();
            }
            pmdVar.k(i, false);
            i4 = fmdVar.i(i2);
        } else {
            int i9 = fmdVar.i(i2);
            pmdVar.k(i, false);
            i3 = fmdVar2.i(i);
            i4 = i9;
        }
        int max = Math.max(i4, pmdVar.getSuggestedMinimumHeight());
        pmdVar.setMeasuredDimension(i3, max);
        fmdVar2.v.a = i3;
        fmdVar2.w.a = -i3;
        fmdVar2.q = false;
        fmdVar2.g();
        fmdVar.v.a = max;
        fmdVar.w.a = -max;
        fmdVar.q = false;
        fmdVar.g();
        int[] g = fmdVar2.g();
        int[] g2 = fmdVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = pmdVar.N;
        arrayList.clear();
        int i10 = g[g.length - 1];
        int childCount2 = pmdVar.getChildCount();
        int i11 = 0;
        while (i11 < childCount2) {
            int i12 = i11;
            imd e = pmdVar.e(i12);
            kmd kmdVar = e.a;
            mmd mmdVar = kmdVar.b;
            mmd mmdVar2 = kmdVar.a;
            jmd jmdVar = mmdVar.b;
            jmd jmdVar2 = mmdVar2.b;
            int i13 = childCount2;
            int i14 = g[jmdVar.a];
            int i15 = g2[jmdVar2.a];
            int i16 = g[jmdVar.b] - i14;
            int i17 = g2[jmdVar2.b] - i15;
            int i18 = e.k;
            fmd fmdVar3 = fmdVar;
            int i19 = e.l;
            bmd a = mmdVar.a(true);
            bmd a2 = mmdVar2.a(false);
            sh8 f = fmdVar2.f();
            gmd gmdVar = (gmd) ((Object[]) f.d)[((int[]) f.b)[i12]];
            sh8 f2 = fmdVar3.f();
            fmd fmdVar4 = fmdVar2;
            gmd gmdVar2 = (gmd) ((Object[]) f2.d)[((int[]) f2.b)[i12]];
            int b = a.b(e, i16 - gmdVar.d(true));
            int b2 = a2.b(e, i17 - gmdVar2.d(true));
            int f3 = pmdVar.f(e, true, true);
            int f4 = pmdVar.f(e, false, true);
            int f5 = pmdVar.f(e, true, false);
            int i20 = f3 + f5;
            int f6 = f4 + pmdVar.f(e, false, false);
            int a3 = gmdVar.a(pmdVar, e, a, i18 + i20, true);
            pmdVar = this;
            int a4 = gmdVar2.a(pmdVar, e, a2, i19 + f6, false);
            int c = a.c(i18, i16 - i20);
            int c2 = a2.c(i19, i17 - f6);
            int i21 = i14 + b + a3;
            if (!pmdVar.M) {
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
                    jmd jmdVar3 = e.a.a.b;
                    if (jmdVar3.b - jmdVar3.a <= 1) {
                        ArrayList arrayList2 = pmdVar.O;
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
            fmdVar = fmdVar3;
            childCount2 = i13;
            fmdVar2 = fmdVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            imd imdVar = (imd) arrayList.get(i26);
            int i27 = imdVar.l;
            int i28 = imdVar.d;
            int i29 = i27 - imdVar.m;
            ArrayList arrayList3 = pmdVar.U;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                imd imdVar2 = (imd) arrayList3.get(i30);
                if (imdVar.a.a.b.a != imdVar2.a.a.b.a) {
                    break;
                }
                int i31 = imdVar.m;
                int i32 = imdVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = imdVar2.l - i32;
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
                    imd imdVar3 = (imd) arrayList3.get(i34);
                    if (imdVar.a.a.b.a != imdVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = imdVar.m;
                    int i36 = imdVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = imdVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                imdVar.l = imdVar.m;
                imdVar.g();
                max -= i29;
                int i38 = imdVar.a.a.b.a;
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
                    imd imdVar4 = (imd) arrayList3.get(i41);
                    if (imdVar == imdVar4) {
                        i5 = i41;
                    } else {
                        int i42 = imdVar.a.a.b.a;
                        int i43 = imdVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (imdVar4.m != imdVar4.l) {
                                arrayList.remove(imdVar4);
                                if (imdVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = imdVar4.l - i29;
                            imdVar4.l = i44;
                            i5 = i41;
                            imdVar4.d(imdVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                imdVar4.q -= i29;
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
        int childCount3 = pmdVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            imd e2 = pmdVar.e(i45);
            pmdVar.T.j(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        pmdVar.H = i10;
        pmdVar.I = max;
        pmdVar.J = copyOf;
        pmdVar.setMeasuredDimension(i10, max);
    }

    @Override
    public final void requestLayout() {
        fmd fmdVar;
        super.requestLayout();
        fmd fmdVar2 = this.c;
        if (fmdVar2 != null && (fmdVar = this.d) != null) {
            fmdVar2.l();
            fmdVar.l();
        }
    }

    public void setAlignmentMode(int i) {
        this.h = i;
        requestLayout();
    }

    public void setBalancedColumns(boolean z) {
        if (this.V == z) {
            return;
        }
        this.V = z;
        requestLayout();
    }

    public void setColumnCount(int i) {
        this.c.n(i);
        i();
        requestLayout();
    }

    public void setColumnOrderPreserved(boolean z) {
        fmd fmdVar = this.c;
        fmdVar.u = z;
        fmdVar.k();
        i();
        requestLayout();
    }

    public void setDrawLines(boolean z) {
        this.K = z;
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
        this.H = Math.max(measuredWidth, i);
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            imd e = e(i4);
            if (measuredWidth > 0 && (i3 = this.H) != measuredWidth) {
                float f = measuredWidth;
                int round = Math.round((e.n * i3) / f);
                int round2 = Math.round(((e.n + e.o) * this.H) / f);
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
        int[] iArr = this.J;
        if (iArr.length < 2) {
            this.I = getMeasuredHeight();
        } else {
            int length = iArr.length;
            int i6 = length - 1;
            int[] iArr2 = new int[i6];
            int i7 = 0;
            while (i7 < i6) {
                int[] iArr3 = this.J;
                int i8 = i7 + 1;
                iArr2[i7] = iArr3[i8] - iArr3[i7];
                i7 = i8;
            }
            for (int i9 = 0; i9 < getChildCount(); i9++) {
                imd e2 = e(i9);
                hmd hmdVar = e2.b;
                if (hmdVar != null) {
                    i2 = hmdVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    jmd jmdVar = e2.a.a.b;
                    int max = Math.max(0, jmdVar.a);
                    int min = Math.min(i6, jmdVar.b);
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
            this.I = iArr4[i6];
            for (int i16 = 0; i16 < getChildCount(); i16++) {
                imd e3 = e(i16);
                jmd jmdVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, jmdVar2.a));
                int max4 = Math.max(max3, Math.min(i6, jmdVar2.b));
                int i17 = iArr4[max3];
                int i18 = iArr4[max4];
                e3.q = i17;
                e3.l = Math.max(0, i18 - i17);
                if (e3.c != null) {
                    e3.g();
                }
                this.T.j(e3.b, e3.c());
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
        fmd fmdVar = this.d;
        fmdVar.u = z;
        fmdVar.k();
        i();
        requestLayout();
    }

    public void setRtl(boolean z) {
        this.M = z;
    }

    public void setStriped(boolean z) {
        this.L = z;
    }

    public void setUseDefaultMargins(boolean z) {
        this.f = z;
        requestLayout();
    }
}
