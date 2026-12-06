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
public final class rqb extends View {
    public static final dqb U = new dqb((byte) 0);
    public static final dqb V = new dqb((byte) 1);
    public static final dqb W = new dqb((byte) 3);
    public static final dqb a0 = new dqb((byte) 4);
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
    public final qqb Q;
    public final ArrayList R;
    public boolean S;
    public final pqb T;
    public final ttb a;
    public int b;
    public final hqb c;
    public final hqb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public rqb(Context context, qqb qqbVar, ttb ttbVar) {
        super(context);
        this.c = new hqb(this, true);
        this.d = new hqb(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = ul.M(8.0f);
        this.s = ul.M(9.0f);
        this.w = ul.M(12.0f);
        this.y = true;
        this.G = new int[0];
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new Path();
        this.N = new Path();
        this.O = new RectF();
        this.P = new float[8];
        this.R = new ArrayList();
        this.a = ttbVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = qqbVar;
        pqb pqbVar = new pqb(this, this);
        this.T = pqbVar;
        gpc.l(this, pqbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(mqb mqbVar, int i, int i2, int i3, int i4) {
        lqb lqbVar = new lqb(i, i2 + i);
        oqb oqbVar = mqbVar.a;
        mqbVar.a = new oqb(oqbVar.a, lqbVar, oqbVar.c, oqbVar.d);
        lqb lqbVar2 = new lqb(i3, i4 + i3);
        oqb oqbVar2 = mqbVar.b;
        mqbVar.b = new oqb(oqbVar2.a, lqbVar2, oqbVar2.c, oqbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        kqb kqbVar = new kqb(this, arrayList.size());
        mqb mqbVar = new mqb();
        lqb lqbVar = new lqb(i2, i4 + i2);
        dqb dqbVar = a0;
        mqbVar.a = new oqb(false, lqbVar, dqbVar, 0.0f);
        mqbVar.b = new oqb(false, new lqb(i, i3 + i), dqbVar, 0.0f);
        kqbVar.a = mqbVar;
        kqbVar.j = i2;
        arrayList.add(kqbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        kqb kqbVar = new kqb(this, arrayList.size());
        kqbVar.c = pagetablecell;
        mqb mqbVar = new mqb();
        int i5 = pagetablecell.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        lqb lqbVar = new lqb(i2, i5 + i2);
        dqb dqbVar = a0;
        mqbVar.a = new oqb(false, lqbVar, dqbVar, 0.0f);
        mqbVar.b = new oqb(false, new lqb(i, i3 + i), dqbVar, 1.0f);
        kqbVar.a = mqbVar;
        kqbVar.j = i2;
        arrayList.add(kqbVar);
        if (pagetablecell.rowspan > 1) {
            this.L.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        hqb hqbVar;
        oqb oqbVar;
        oqb oqbVar2;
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
                hqbVar = this.c;
            } else {
                hqbVar = this.d;
            }
            int i3 = hqbVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    mqb mqbVar = e(i6).a;
                    if (z) {
                        oqbVar = mqbVar.a;
                    } else {
                        oqbVar = mqbVar.b;
                    }
                    lqb lqbVar = oqbVar.b;
                    boolean z2 = oqbVar.a;
                    int a = lqbVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = lqbVar.a;
                        }
                        if (z) {
                            oqbVar2 = mqbVar.b;
                        } else {
                            oqbVar2 = mqbVar.a;
                        }
                        lqb lqbVar2 = oqbVar2.b;
                        int a2 = lqbVar2.a();
                        int i7 = lqbVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (lqbVar2.a() <= 1024) {
                                boolean z3 = oqbVar2.a;
                                int a3 = lqbVar2.a();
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
                                    l(mqbVar, i4, a, i5, a3);
                                } else {
                                    l(mqbVar, i5, a3, i4, a);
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
        pqb pqbVar = this.T;
        if (pqbVar != null && pqbVar.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final kqb e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.R;
            if (i < arrayList.size()) {
                return (kqb) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(kqb kqbVar, boolean z, boolean z2) {
        hqb hqbVar;
        int[] iArr;
        oqb oqbVar;
        int i;
        if (this.h == 1) {
            return g(kqbVar, z, z2);
        }
        if (z) {
            hqbVar = this.c;
        } else {
            hqbVar = this.d;
        }
        if (z2) {
            if (hqbVar.j == null) {
                hqbVar.j = new int[hqbVar.e() + 1];
            }
            if (!hqbVar.k) {
                hqbVar.b(true);
                hqbVar.k = true;
            }
            iArr = hqbVar.j;
        } else {
            if (hqbVar.l == null) {
                hqbVar.l = new int[hqbVar.e() + 1];
            }
            if (!hqbVar.m) {
                hqbVar.b(false);
                hqbVar.m = true;
            }
            iArr = hqbVar.l;
        }
        mqb mqbVar = kqbVar.a;
        if (z) {
            oqbVar = mqbVar.b;
        } else {
            oqbVar = mqbVar.a;
        }
        lqb lqbVar = oqbVar.b;
        if (z2) {
            i = lqbVar.a;
        } else {
            i = lqbVar.b;
        }
        return iArr[i];
    }

    public final int g(kqb kqbVar, boolean z, boolean z2) {
        int i;
        oqb oqbVar;
        hqb hqbVar;
        boolean z3;
        mqb mqbVar = kqbVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) mqbVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) mqbVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) mqbVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) mqbVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                oqbVar = mqbVar.b;
                hqbVar = this.c;
            } else {
                oqbVar = mqbVar.a;
                hqbVar = this.d;
            }
            lqb lqbVar = oqbVar.b;
            if (z && this.J) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            hqbVar.e();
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
        hqb hqbVar = this.c;
        hqbVar.k();
        hqb hqbVar2 = this.d;
        hqbVar2.k();
        if (hqbVar != null && hqbVar2 != null) {
            hqbVar.l();
            hqbVar2.l();
        }
    }

    public final void j(kqb kqbVar, int i, int i2, boolean z) {
        kqbVar.d(f(kqbVar, true, false) + f(kqbVar, true, true) + i, f(kqbVar, false, false) + f(kqbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        oqb oqbVar;
        hqb hqbVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        bqb bqbVar;
        qqb qqbVar = this.Q;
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
            bqb[] bqbVarArr = new bqb[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                kqb e = e(i9);
                mqb mqbVar = e.a;
                lqb lqbVar = mqbVar.b.b;
                e.e(qqbVar.c(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) mqbVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) mqbVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) mqbVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = lqbVar.a;
                        int a = lqbVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) mqbVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        bqbVar = obj;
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
                        bqbVar = k8f.b(charSequence, textPaint, lqbVar.a, lqbVar.a(), i8, max, e.e);
                    }
                    bqbVarArr[i9] = bqbVar;
                    arrayList.add(bqbVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = k8f.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                kqb e2 = e(i12);
                bqb bqbVar2 = bqbVarArr[i12];
                if (bqbVar2 != null) {
                    mqb mqbVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = bqbVar2.e;
                        ((ViewGroup.MarginLayoutParams) mqbVar2).width = i6;
                    } else {
                        lqb lqbVar2 = mqbVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, lqbVar2.a); max3 < Math.min(this.b, lqbVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(qqbVar.c(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) mqbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) mqbVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) mqbVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            kqb e3 = e(i14);
            mqb mqbVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(qqbVar.c(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) mqbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) mqbVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) mqbVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) mqbVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) mqbVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) mqbVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    oqbVar = mqbVar3.b;
                } else {
                    oqbVar = mqbVar3.a;
                }
                oqb oqbVar2 = oqb.e;
                if (oqbVar.a(z2) == a0) {
                    lqb lqbVar3 = oqbVar.b;
                    if (z2) {
                        hqbVar = this.c;
                    } else {
                        hqbVar = this.d;
                    }
                    int[] g = hqbVar.g();
                    int f = (g[lqbVar3.b] - g[lqbVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        jqb jqbVar = e3.b;
                        if (jqbVar != null) {
                            i2 = jqbVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int max5 = Math.max(1, Math.round(f / i2));
                            ((ViewGroup.MarginLayoutParams) mqbVar3).height = max5;
                            e3.m = max5;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) mqbVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) mqbVar3).width, f, false);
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
        rqb rqbVar = this;
        rqbVar.d();
        hqb hqbVar = rqbVar.d;
        hqb hqbVar2 = rqbVar.c;
        if (hqbVar2 != null && hqbVar != null) {
            hqbVar2.l();
            hqbVar.l();
        }
        rqbVar.b = 0;
        int childCount = rqbVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            rqbVar.b = Math.max(rqbVar.b, rqbVar.e(i7).a.b.b.b);
        }
        rqbVar.k(i, true);
        if (rqbVar.e == 0) {
            i3 = hqbVar2.i(i);
            if (rqbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                hqbVar2.v.a = i3;
                hqbVar2.w.a = -i3;
                hqbVar2.q = false;
                hqbVar2.g();
            }
            rqbVar.k(i, false);
            i4 = hqbVar.i(i2);
        } else {
            int i8 = hqbVar.i(i2);
            rqbVar.k(i, false);
            i3 = hqbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, rqbVar.getSuggestedMinimumHeight());
        rqbVar.setMeasuredDimension(i3, max);
        hqbVar2.v.a = i3;
        hqbVar2.w.a = -i3;
        hqbVar2.q = false;
        hqbVar2.g();
        hqbVar.v.a = max;
        hqbVar.w.a = -max;
        hqbVar.q = false;
        hqbVar.g();
        int[] g = hqbVar2.g();
        int[] g2 = hqbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = rqbVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = rqbVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            kqb e = rqbVar.e(i11);
            mqb mqbVar = e.a;
            oqb oqbVar = mqbVar.b;
            oqb oqbVar2 = mqbVar.a;
            lqb lqbVar = oqbVar.b;
            lqb lqbVar2 = oqbVar2.b;
            int i12 = childCount2;
            int i13 = g[lqbVar.a];
            int i14 = g2[lqbVar2.a];
            int i15 = g[lqbVar.b] - i13;
            int i16 = g2[lqbVar2.b] - i14;
            int i17 = e.k;
            hqb hqbVar3 = hqbVar;
            int i18 = e.l;
            dqb a = oqbVar.a(true);
            dqb a2 = oqbVar2.a(false);
            ou9 f2 = hqbVar2.f();
            iqb iqbVar = (iqb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            ou9 f3 = hqbVar3.f();
            hqb hqbVar4 = hqbVar2;
            iqb iqbVar2 = (iqb) ((Object[]) f3.d)[((int[]) f3.b)[i11]];
            int b = a.b(e, i15 - iqbVar.d(true));
            int b2 = a2.b(e, i16 - iqbVar2.d(true));
            int f4 = rqbVar.f(e, true, true);
            int f5 = rqbVar.f(e, false, true);
            int f6 = rqbVar.f(e, true, false);
            int i19 = f4 + f6;
            int f7 = f5 + rqbVar.f(e, false, false);
            int a3 = iqbVar.a(rqbVar, e, a, i17 + i19, true);
            rqbVar = this;
            int a4 = iqbVar2.a(rqbVar, e, a2, i18 + f7, false);
            int c = a.c(i17, i15 - i19);
            int c2 = a2.c(i18, i16 - f7);
            int i20 = i13 + b + a3;
            if (!rqbVar.J) {
                f = f4 + i20;
            } else {
                f = xg4.f(i9, c, f6, i20);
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
                    lqb lqbVar3 = e.a.a.b;
                    if (lqbVar3.b - lqbVar3.a <= 1) {
                        ArrayList arrayList2 = rqbVar.L;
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
            hqbVar = hqbVar3;
            childCount2 = i12;
            hqbVar2 = hqbVar4;
        }
        int size2 = arrayList.size();
        int i25 = 0;
        while (i25 < size2) {
            kqb kqbVar = (kqb) arrayList.get(i25);
            int i26 = kqbVar.l;
            int i27 = kqbVar.d;
            int i28 = i26 - kqbVar.m;
            ArrayList arrayList3 = rqbVar.R;
            int size3 = arrayList3.size();
            for (int i29 = i27 + 1; i29 < size3; i29++) {
                kqb kqbVar2 = (kqb) arrayList3.get(i29);
                if (kqbVar.a.a.b.a != kqbVar2.a.a.b.a) {
                    break;
                }
                int i30 = kqbVar.m;
                int i31 = kqbVar2.m;
                if (i30 < i31) {
                    z = true;
                    break;
                }
                int i32 = kqbVar2.l - i31;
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
                    kqb kqbVar3 = (kqb) arrayList3.get(i33);
                    if (kqbVar.a.a.b.a != kqbVar3.a.a.b.a) {
                        break;
                    }
                    int i34 = kqbVar.m;
                    int i35 = kqbVar3.m;
                    if (i34 < i35) {
                        z = true;
                        break;
                    }
                    int i36 = kqbVar3.l - i35;
                    if (i36 > 0) {
                        i28 = Math.min(i28, i36);
                    }
                    i33--;
                }
            }
            if (!z) {
                kqbVar.l = kqbVar.m;
                kqbVar.g();
                max -= i28;
                int i37 = kqbVar.a.a.b.a;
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
                    kqb kqbVar4 = (kqb) arrayList3.get(i40);
                    if (kqbVar == kqbVar4) {
                        i5 = i40;
                    } else {
                        int i41 = kqbVar.a.a.b.a;
                        int i42 = kqbVar4.a.a.b.a;
                        if (i41 == i42) {
                            if (kqbVar4.m != kqbVar4.l) {
                                arrayList.remove(kqbVar4);
                                if (kqbVar4.d < i27) {
                                    i39--;
                                }
                                i38--;
                            }
                            int i43 = kqbVar4.l - i28;
                            kqbVar4.l = i43;
                            i5 = i40;
                            kqbVar4.d(kqbVar4.k, i43, true);
                        } else {
                            i5 = i40;
                            if (i41 < i42) {
                                kqbVar4.q -= i28;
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
        int childCount3 = rqbVar.getChildCount();
        for (int i44 = 0; i44 < childCount3; i44++) {
            kqb e2 = rqbVar.e(i44);
            rqbVar.Q.k(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        rqbVar.E = i9;
        rqbVar.F = max;
        rqbVar.G = copyOf;
        rqbVar.setMeasuredDimension(i9, max);
    }

    @Override
    public final void requestLayout() {
        hqb hqbVar;
        super.requestLayout();
        hqb hqbVar2 = this.c;
        if (hqbVar2 != null && (hqbVar = this.d) != null) {
            hqbVar2.l();
            hqbVar.l();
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
        hqb hqbVar = this.c;
        hqbVar.u = z;
        hqbVar.k();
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
            kqb e = e(i4);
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
                kqb e2 = e(i9);
                jqb jqbVar = e2.b;
                if (jqbVar != null) {
                    i2 = jqbVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    lqb lqbVar = e2.a.a.b;
                    int max = Math.max(0, lqbVar.a);
                    int min = Math.min(i6, lqbVar.b);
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
                kqb e3 = e(i16);
                lqb lqbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, lqbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, lqbVar2.b));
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
        hqb hqbVar = this.d;
        hqbVar.u = z;
        hqbVar.k();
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
