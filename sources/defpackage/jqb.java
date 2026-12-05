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
public final class jqb extends View {
    public static final vpb U = new vpb((byte) 0);
    public static final vpb V = new vpb((byte) 1);
    public static final vpb W = new vpb((byte) 3);
    public static final vpb a0 = new vpb((byte) 4);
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
    public final iqb Q;
    public final ArrayList R;
    public boolean S;
    public final hqb T;
    public final mtb a;
    public int b;
    public final zpb c;
    public final zpb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public jqb(Context context, iqb iqbVar, mtb mtbVar) {
        super(context);
        this.c = new zpb(this, true);
        this.d = new zpb(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = pl.M(8.0f);
        this.s = pl.M(9.0f);
        this.w = pl.M(12.0f);
        this.y = true;
        this.G = new int[0];
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new Path();
        this.N = new Path();
        this.O = new RectF();
        this.P = new float[8];
        this.R = new ArrayList();
        this.a = mtbVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = iqbVar;
        hqb hqbVar = new hqb(this, this);
        this.T = hqbVar;
        zoc.l(this, hqbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(eqb eqbVar, int i, int i2, int i3, int i4) {
        dqb dqbVar = new dqb(i, i2 + i);
        gqb gqbVar = eqbVar.a;
        eqbVar.a = new gqb(gqbVar.a, dqbVar, gqbVar.c, gqbVar.d);
        dqb dqbVar2 = new dqb(i3, i4 + i3);
        gqb gqbVar2 = eqbVar.b;
        eqbVar.b = new gqb(gqbVar2.a, dqbVar2, gqbVar2.c, gqbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        cqb cqbVar = new cqb(this, arrayList.size());
        eqb eqbVar = new eqb();
        dqb dqbVar = new dqb(i2, i4 + i2);
        vpb vpbVar = a0;
        eqbVar.a = new gqb(false, dqbVar, vpbVar, 0.0f);
        eqbVar.b = new gqb(false, new dqb(i, i3 + i), vpbVar, 0.0f);
        cqbVar.a = eqbVar;
        cqbVar.j = i2;
        arrayList.add(cqbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        cqb cqbVar = new cqb(this, arrayList.size());
        cqbVar.c = pagetablecell;
        eqb eqbVar = new eqb();
        int i5 = pagetablecell.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        dqb dqbVar = new dqb(i2, i5 + i2);
        vpb vpbVar = a0;
        eqbVar.a = new gqb(false, dqbVar, vpbVar, 0.0f);
        eqbVar.b = new gqb(false, new dqb(i, i3 + i), vpbVar, 1.0f);
        cqbVar.a = eqbVar;
        cqbVar.j = i2;
        arrayList.add(cqbVar);
        if (pagetablecell.rowspan > 1) {
            this.L.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        zpb zpbVar;
        gqb gqbVar;
        gqb gqbVar2;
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
                zpbVar = this.c;
            } else {
                zpbVar = this.d;
            }
            int i3 = zpbVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    eqb eqbVar = e(i6).a;
                    if (z) {
                        gqbVar = eqbVar.a;
                    } else {
                        gqbVar = eqbVar.b;
                    }
                    dqb dqbVar = gqbVar.b;
                    boolean z2 = gqbVar.a;
                    int a = dqbVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = dqbVar.a;
                        }
                        if (z) {
                            gqbVar2 = eqbVar.b;
                        } else {
                            gqbVar2 = eqbVar.a;
                        }
                        dqb dqbVar2 = gqbVar2.b;
                        int a2 = dqbVar2.a();
                        int i7 = dqbVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (dqbVar2.a() <= 1024) {
                                boolean z3 = gqbVar2.a;
                                int a3 = dqbVar2.a();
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
                                    l(eqbVar, i4, a, i5, a3);
                                } else {
                                    l(eqbVar, i5, a3, i4, a);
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
        hqb hqbVar = this.T;
        if (hqbVar != null && hqbVar.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final cqb e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.R;
            if (i < arrayList.size()) {
                return (cqb) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(cqb cqbVar, boolean z, boolean z2) {
        zpb zpbVar;
        int[] iArr;
        gqb gqbVar;
        int i;
        if (this.h == 1) {
            return g(cqbVar, z, z2);
        }
        if (z) {
            zpbVar = this.c;
        } else {
            zpbVar = this.d;
        }
        if (z2) {
            if (zpbVar.j == null) {
                zpbVar.j = new int[zpbVar.e() + 1];
            }
            if (!zpbVar.k) {
                zpbVar.b(true);
                zpbVar.k = true;
            }
            iArr = zpbVar.j;
        } else {
            if (zpbVar.l == null) {
                zpbVar.l = new int[zpbVar.e() + 1];
            }
            if (!zpbVar.m) {
                zpbVar.b(false);
                zpbVar.m = true;
            }
            iArr = zpbVar.l;
        }
        eqb eqbVar = cqbVar.a;
        if (z) {
            gqbVar = eqbVar.b;
        } else {
            gqbVar = eqbVar.a;
        }
        dqb dqbVar = gqbVar.b;
        if (z2) {
            i = dqbVar.a;
        } else {
            i = dqbVar.b;
        }
        return iArr[i];
    }

    public final int g(cqb cqbVar, boolean z, boolean z2) {
        int i;
        gqb gqbVar;
        zpb zpbVar;
        boolean z3;
        eqb eqbVar = cqbVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) eqbVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) eqbVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) eqbVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) eqbVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                gqbVar = eqbVar.b;
                zpbVar = this.c;
            } else {
                gqbVar = eqbVar.a;
                zpbVar = this.d;
            }
            dqb dqbVar = gqbVar.b;
            if (z && this.J) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            zpbVar.e();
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
        zpb zpbVar = this.c;
        zpbVar.k();
        zpb zpbVar2 = this.d;
        zpbVar2.k();
        if (zpbVar != null && zpbVar2 != null) {
            zpbVar.l();
            zpbVar2.l();
        }
    }

    public final void j(cqb cqbVar, int i, int i2, boolean z) {
        cqbVar.d(f(cqbVar, true, false) + f(cqbVar, true, true) + i, f(cqbVar, false, false) + f(cqbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        gqb gqbVar;
        zpb zpbVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        tpb tpbVar;
        iqb iqbVar = this.Q;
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
            tpb[] tpbVarArr = new tpb[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                cqb e = e(i9);
                eqb eqbVar = e.a;
                dqb dqbVar = eqbVar.b.b;
                e.e(iqbVar.c(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) eqbVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) eqbVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) eqbVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = dqbVar.a;
                        int a = dqbVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) eqbVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        tpbVar = obj;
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
                        tpbVar = f8f.b(charSequence, textPaint, dqbVar.a, dqbVar.a(), i8, max, e.e);
                    }
                    tpbVarArr[i9] = tpbVar;
                    arrayList.add(tpbVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = f8f.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                cqb e2 = e(i12);
                tpb tpbVar2 = tpbVarArr[i12];
                if (tpbVar2 != null) {
                    eqb eqbVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = tpbVar2.e;
                        ((ViewGroup.MarginLayoutParams) eqbVar2).width = i6;
                    } else {
                        dqb dqbVar2 = eqbVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, dqbVar2.a); max3 < Math.min(this.b, dqbVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(iqbVar.c(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) eqbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) eqbVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) eqbVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            cqb e3 = e(i14);
            eqb eqbVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(iqbVar.c(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) eqbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) eqbVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) eqbVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) eqbVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) eqbVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) eqbVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    gqbVar = eqbVar3.b;
                } else {
                    gqbVar = eqbVar3.a;
                }
                gqb gqbVar2 = gqb.e;
                if (gqbVar.a(z2) == a0) {
                    dqb dqbVar3 = gqbVar.b;
                    if (z2) {
                        zpbVar = this.c;
                    } else {
                        zpbVar = this.d;
                    }
                    int[] g = zpbVar.g();
                    int f = (g[dqbVar3.b] - g[dqbVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        bqb bqbVar = e3.b;
                        if (bqbVar != null) {
                            i2 = bqbVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int max5 = Math.max(1, Math.round(f / i2));
                            ((ViewGroup.MarginLayoutParams) eqbVar3).height = max5;
                            e3.m = max5;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) eqbVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) eqbVar3).width, f, false);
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
        jqb jqbVar = this;
        jqbVar.d();
        zpb zpbVar = jqbVar.d;
        zpb zpbVar2 = jqbVar.c;
        if (zpbVar2 != null && zpbVar != null) {
            zpbVar2.l();
            zpbVar.l();
        }
        jqbVar.b = 0;
        int childCount = jqbVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            jqbVar.b = Math.max(jqbVar.b, jqbVar.e(i7).a.b.b.b);
        }
        jqbVar.k(i, true);
        if (jqbVar.e == 0) {
            i3 = zpbVar2.i(i);
            if (jqbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                zpbVar2.v.a = i3;
                zpbVar2.w.a = -i3;
                zpbVar2.q = false;
                zpbVar2.g();
            }
            jqbVar.k(i, false);
            i4 = zpbVar.i(i2);
        } else {
            int i8 = zpbVar.i(i2);
            jqbVar.k(i, false);
            i3 = zpbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, jqbVar.getSuggestedMinimumHeight());
        jqbVar.setMeasuredDimension(i3, max);
        zpbVar2.v.a = i3;
        zpbVar2.w.a = -i3;
        zpbVar2.q = false;
        zpbVar2.g();
        zpbVar.v.a = max;
        zpbVar.w.a = -max;
        zpbVar.q = false;
        zpbVar.g();
        int[] g = zpbVar2.g();
        int[] g2 = zpbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = jqbVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = jqbVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            cqb e = jqbVar.e(i11);
            eqb eqbVar = e.a;
            gqb gqbVar = eqbVar.b;
            gqb gqbVar2 = eqbVar.a;
            dqb dqbVar = gqbVar.b;
            dqb dqbVar2 = gqbVar2.b;
            int i12 = childCount2;
            int i13 = g[dqbVar.a];
            int i14 = g2[dqbVar2.a];
            int i15 = g[dqbVar.b] - i13;
            int i16 = g2[dqbVar2.b] - i14;
            int i17 = e.k;
            zpb zpbVar3 = zpbVar;
            int i18 = e.l;
            vpb a = gqbVar.a(true);
            vpb a2 = gqbVar2.a(false);
            du9 f2 = zpbVar2.f();
            aqb aqbVar = (aqb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            du9 f3 = zpbVar3.f();
            zpb zpbVar4 = zpbVar2;
            aqb aqbVar2 = (aqb) ((Object[]) f3.d)[((int[]) f3.b)[i11]];
            int b = a.b(e, i15 - aqbVar.d(true));
            int b2 = a2.b(e, i16 - aqbVar2.d(true));
            int f4 = jqbVar.f(e, true, true);
            int f5 = jqbVar.f(e, false, true);
            int f6 = jqbVar.f(e, true, false);
            int i19 = f4 + f6;
            int f7 = f5 + jqbVar.f(e, false, false);
            int a3 = aqbVar.a(jqbVar, e, a, i17 + i19, true);
            jqbVar = this;
            int a4 = aqbVar2.a(jqbVar, e, a2, i18 + f7, false);
            int c = a.c(i17, i15 - i19);
            int c2 = a2.c(i18, i16 - f7);
            int i20 = i13 + b + a3;
            if (!jqbVar.J) {
                f = f4 + i20;
            } else {
                f = tg4.f(i9, c, f6, i20);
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
                    dqb dqbVar3 = e.a.a.b;
                    if (dqbVar3.b - dqbVar3.a <= 1) {
                        ArrayList arrayList2 = jqbVar.L;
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
            zpbVar = zpbVar3;
            childCount2 = i12;
            zpbVar2 = zpbVar4;
        }
        int size2 = arrayList.size();
        int i25 = 0;
        while (i25 < size2) {
            cqb cqbVar = (cqb) arrayList.get(i25);
            int i26 = cqbVar.l;
            int i27 = cqbVar.d;
            int i28 = i26 - cqbVar.m;
            ArrayList arrayList3 = jqbVar.R;
            int size3 = arrayList3.size();
            for (int i29 = i27 + 1; i29 < size3; i29++) {
                cqb cqbVar2 = (cqb) arrayList3.get(i29);
                if (cqbVar.a.a.b.a != cqbVar2.a.a.b.a) {
                    break;
                }
                int i30 = cqbVar.m;
                int i31 = cqbVar2.m;
                if (i30 < i31) {
                    z = true;
                    break;
                }
                int i32 = cqbVar2.l - i31;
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
                    cqb cqbVar3 = (cqb) arrayList3.get(i33);
                    if (cqbVar.a.a.b.a != cqbVar3.a.a.b.a) {
                        break;
                    }
                    int i34 = cqbVar.m;
                    int i35 = cqbVar3.m;
                    if (i34 < i35) {
                        z = true;
                        break;
                    }
                    int i36 = cqbVar3.l - i35;
                    if (i36 > 0) {
                        i28 = Math.min(i28, i36);
                    }
                    i33--;
                }
            }
            if (!z) {
                cqbVar.l = cqbVar.m;
                cqbVar.g();
                max -= i28;
                int i37 = cqbVar.a.a.b.a;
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
                    cqb cqbVar4 = (cqb) arrayList3.get(i40);
                    if (cqbVar == cqbVar4) {
                        i5 = i40;
                    } else {
                        int i41 = cqbVar.a.a.b.a;
                        int i42 = cqbVar4.a.a.b.a;
                        if (i41 == i42) {
                            if (cqbVar4.m != cqbVar4.l) {
                                arrayList.remove(cqbVar4);
                                if (cqbVar4.d < i27) {
                                    i39--;
                                }
                                i38--;
                            }
                            int i43 = cqbVar4.l - i28;
                            cqbVar4.l = i43;
                            i5 = i40;
                            cqbVar4.d(cqbVar4.k, i43, true);
                        } else {
                            i5 = i40;
                            if (i41 < i42) {
                                cqbVar4.q -= i28;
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
        int childCount3 = jqbVar.getChildCount();
        for (int i44 = 0; i44 < childCount3; i44++) {
            cqb e2 = jqbVar.e(i44);
            jqbVar.Q.j(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        jqbVar.E = i9;
        jqbVar.F = max;
        jqbVar.G = copyOf;
        jqbVar.setMeasuredDimension(i9, max);
    }

    @Override
    public final void requestLayout() {
        zpb zpbVar;
        super.requestLayout();
        zpb zpbVar2 = this.c;
        if (zpbVar2 != null && (zpbVar = this.d) != null) {
            zpbVar2.l();
            zpbVar.l();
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
        zpb zpbVar = this.c;
        zpbVar.u = z;
        zpbVar.k();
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
            cqb e = e(i4);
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
                cqb e2 = e(i9);
                bqb bqbVar = e2.b;
                if (bqbVar != null) {
                    i2 = bqbVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    dqb dqbVar = e2.a.a.b;
                    int max = Math.max(0, dqbVar.a);
                    int min = Math.min(i6, dqbVar.b);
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
                cqb e3 = e(i16);
                dqb dqbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, dqbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, dqbVar2.b));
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
        zpb zpbVar = this.d;
        zpbVar.u = z;
        zpbVar.k();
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
