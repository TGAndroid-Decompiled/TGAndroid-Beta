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
public final class fqe extends View {
    public static final spe a0 = new spe((byte) 0);
    public static final spe b0 = new spe((byte) 1);
    public static final spe c0 = new spe((byte) 3);
    public static final spe d0 = new spe((byte) 4);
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
    public final eqe T;
    public final ArrayList U;
    public boolean V;
    public final iz0 W;
    public final ate a;
    public int b;
    public final wpe c;
    public final wpe d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public fqe(Context context, eqe eqeVar, ate ateVar) {
        super(context);
        this.c = new wpe(this, true);
        this.d = new wpe(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = pm.M(8.0f);
        this.s = pm.M(9.0f);
        this.w = pm.M(12.0f);
        this.y = true;
        this.J = new int[0];
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new Path();
        this.Q = new Path();
        this.R = new RectF();
        this.S = new float[8];
        this.U = new ArrayList();
        this.a = ateVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.T = eqeVar;
        iz0 iz0Var = new iz0(this, this);
        this.W = iz0Var;
        fqf.l(this, iz0Var);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(bqe bqeVar, int i, int i2, int i3, int i4) {
        aqe aqeVar = new aqe(i, i2 + i);
        dqe dqeVar = bqeVar.a;
        bqeVar.a = new dqe(dqeVar.a, aqeVar, dqeVar.c, dqeVar.d);
        aqe aqeVar2 = new aqe(i3, i4 + i3);
        dqe dqeVar2 = bqeVar.b;
        bqeVar.b = new dqe(dqeVar2.a, aqeVar2, dqeVar2.c, dqeVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.U;
        zpe zpeVar = new zpe(this, arrayList.size());
        bqe bqeVar = new bqe();
        aqe aqeVar = new aqe(i2, i4 + i2);
        spe speVar = d0;
        bqeVar.a = new dqe(false, aqeVar, speVar, 0.0f);
        bqeVar.b = new dqe(false, new aqe(i, i3 + i), speVar, 0.0f);
        zpeVar.a = bqeVar;
        zpeVar.j = i2;
        arrayList.add(zpeVar);
        i();
    }

    public final void c(kmc kmcVar, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.U;
        zpe zpeVar = new zpe(this, arrayList.size());
        zpeVar.c = kmcVar;
        bqe bqeVar = new bqe();
        int i5 = kmcVar.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        aqe aqeVar = new aqe(i2, i5 + i2);
        spe speVar = d0;
        bqeVar.a = new dqe(false, aqeVar, speVar, 0.0f);
        bqeVar.b = new dqe(false, new aqe(i, i3 + i), speVar, 1.0f);
        zpeVar.a = bqeVar;
        zpeVar.j = i2;
        arrayList.add(zpeVar);
        if (kmcVar.rowspan > 1) {
            this.O.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        wpe wpeVar;
        dqe dqeVar;
        dqe dqeVar2;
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
                wpeVar = this.c;
            } else {
                wpeVar = this.d;
            }
            int i3 = wpeVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    bqe bqeVar = e(i6).a;
                    if (z) {
                        dqeVar = bqeVar.a;
                    } else {
                        dqeVar = bqeVar.b;
                    }
                    aqe aqeVar = dqeVar.b;
                    boolean z2 = dqeVar.a;
                    int a = aqeVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = aqeVar.a;
                        }
                        if (z) {
                            dqeVar2 = bqeVar.b;
                        } else {
                            dqeVar2 = bqeVar.a;
                        }
                        aqe aqeVar2 = dqeVar2.b;
                        int a2 = aqeVar2.a();
                        int i7 = aqeVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (aqeVar2.a() <= 1024) {
                                boolean z3 = dqeVar2.a;
                                int a3 = aqeVar2.a();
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
                                    l(bqeVar, i4, a, i5, a3);
                                } else {
                                    l(bqeVar, i5, a3, i4, a);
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
        iz0 iz0Var = this.W;
        if (iz0Var != null && iz0Var.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final zpe e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.U;
            if (i < arrayList.size()) {
                return (zpe) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(zpe zpeVar, boolean z, boolean z2) {
        wpe wpeVar;
        int[] iArr;
        dqe dqeVar;
        int i;
        if (this.h == 1) {
            return g(zpeVar, z, z2);
        }
        if (z) {
            wpeVar = this.c;
        } else {
            wpeVar = this.d;
        }
        if (z2) {
            if (wpeVar.j == null) {
                wpeVar.j = new int[wpeVar.e() + 1];
            }
            if (!wpeVar.k) {
                wpeVar.b(true);
                wpeVar.k = true;
            }
            iArr = wpeVar.j;
        } else {
            if (wpeVar.l == null) {
                wpeVar.l = new int[wpeVar.e() + 1];
            }
            if (!wpeVar.m) {
                wpeVar.b(false);
                wpeVar.m = true;
            }
            iArr = wpeVar.l;
        }
        bqe bqeVar = zpeVar.a;
        if (z) {
            dqeVar = bqeVar.b;
        } else {
            dqeVar = bqeVar.a;
        }
        aqe aqeVar = dqeVar.b;
        if (z2) {
            i = aqeVar.a;
        } else {
            i = aqeVar.b;
        }
        return iArr[i];
    }

    public final int g(zpe zpeVar, boolean z, boolean z2) {
        int i;
        dqe dqeVar;
        wpe wpeVar;
        boolean z3;
        bqe bqeVar = zpeVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) bqeVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) bqeVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) bqeVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) bqeVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                dqeVar = bqeVar.b;
                wpeVar = this.c;
            } else {
                dqeVar = bqeVar.a;
                wpeVar = this.d;
            }
            aqe aqeVar = dqeVar.b;
            if (z && this.M) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            wpeVar.e();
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
        wpe wpeVar = this.c;
        wpeVar.k();
        wpe wpeVar2 = this.d;
        wpeVar2.k();
        if (wpeVar != null && wpeVar2 != null) {
            wpeVar.l();
            wpeVar2.l();
        }
    }

    public final void j(zpe zpeVar, int i, int i2, boolean z) {
        zpeVar.d(f(zpeVar, true, false) + f(zpeVar, true, true) + i, f(zpeVar, false, false) + f(zpeVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        dqe dqeVar;
        wpe wpeVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        qpe qpeVar;
        eqe eqeVar = this.T;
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
            qpe[] qpeVarArr = new qpe[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                zpe e = e(i9);
                bqe bqeVar = e.a;
                aqe aqeVar = bqeVar.b.b;
                e.e(eqeVar.j(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) bqeVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) bqeVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) bqeVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = aqeVar.a;
                        int a = aqeVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) bqeVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        qpeVar = obj;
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
                        qpeVar = fci.b(charSequence, textPaint, aqeVar.a, aqeVar.a(), i8, max, e.e);
                    }
                    qpeVarArr[i9] = qpeVar;
                    arrayList.add(qpeVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = fci.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                zpe e2 = e(i12);
                qpe qpeVar2 = qpeVarArr[i12];
                if (qpeVar2 != null) {
                    bqe bqeVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = qpeVar2.e;
                        ((ViewGroup.MarginLayoutParams) bqeVar2).width = i6;
                    } else {
                        aqe aqeVar2 = bqeVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, aqeVar2.a); max3 < Math.min(this.b, aqeVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(eqeVar.j(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) bqeVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) bqeVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) bqeVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            zpe e3 = e(i14);
            bqe bqeVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(eqeVar.j(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) bqeVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) bqeVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) bqeVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) bqeVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) bqeVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) bqeVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    dqeVar = bqeVar3.b;
                } else {
                    dqeVar = bqeVar3.a;
                }
                dqe dqeVar2 = dqe.e;
                if (dqeVar.a(z2) == d0) {
                    aqe aqeVar3 = dqeVar.b;
                    if (z2) {
                        wpeVar = this.c;
                    } else {
                        wpeVar = this.d;
                    }
                    int[] g = wpeVar.g();
                    int f = (g[aqeVar3.b] - g[aqeVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        ype ypeVar = e3.b;
                        if (ypeVar != null) {
                            i2 = ypeVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int h = loa.h(f, i2, 1);
                            ((ViewGroup.MarginLayoutParams) bqeVar3).height = h;
                            e3.m = h;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) bqeVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) bqeVar3).width, f, false);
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
        fqe fqeVar = this;
        fqeVar.d();
        wpe wpeVar = fqeVar.d;
        wpe wpeVar2 = fqeVar.c;
        if (wpeVar2 != null && wpeVar != null) {
            wpeVar2.l();
            wpeVar.l();
        }
        fqeVar.b = 0;
        int childCount = fqeVar.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            fqeVar.b = Math.max(fqeVar.b, fqeVar.e(i8).a.b.b.b);
        }
        fqeVar.k(i, true);
        if (fqeVar.e == 0) {
            i3 = wpeVar2.i(i);
            if (fqeVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                wpeVar2.v.a = i3;
                wpeVar2.w.a = -i3;
                wpeVar2.q = false;
                wpeVar2.g();
            }
            fqeVar.k(i, false);
            i4 = wpeVar.i(i2);
        } else {
            int i9 = wpeVar.i(i2);
            fqeVar.k(i, false);
            i3 = wpeVar2.i(i);
            i4 = i9;
        }
        int max = Math.max(i4, fqeVar.getSuggestedMinimumHeight());
        fqeVar.setMeasuredDimension(i3, max);
        wpeVar2.v.a = i3;
        wpeVar2.w.a = -i3;
        wpeVar2.q = false;
        wpeVar2.g();
        wpeVar.v.a = max;
        wpeVar.w.a = -max;
        wpeVar.q = false;
        wpeVar.g();
        int[] g = wpeVar2.g();
        int[] g2 = wpeVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = fqeVar.N;
        arrayList.clear();
        int i10 = g[g.length - 1];
        int childCount2 = fqeVar.getChildCount();
        int i11 = 0;
        while (i11 < childCount2) {
            int i12 = i11;
            zpe e = fqeVar.e(i12);
            bqe bqeVar = e.a;
            dqe dqeVar = bqeVar.b;
            dqe dqeVar2 = bqeVar.a;
            aqe aqeVar = dqeVar.b;
            aqe aqeVar2 = dqeVar2.b;
            int i13 = childCount2;
            int i14 = g[aqeVar.a];
            int i15 = g2[aqeVar2.a];
            int i16 = g[aqeVar.b] - i14;
            int i17 = g2[aqeVar2.b] - i15;
            int i18 = e.k;
            wpe wpeVar3 = wpeVar;
            int i19 = e.l;
            spe a = dqeVar.a(true);
            spe a2 = dqeVar2.a(false);
            c27 f = wpeVar2.f();
            xpe xpeVar = (xpe) ((Object[]) f.d)[((int[]) f.b)[i12]];
            c27 f2 = wpeVar3.f();
            wpe wpeVar4 = wpeVar2;
            xpe xpeVar2 = (xpe) ((Object[]) f2.d)[((int[]) f2.b)[i12]];
            int b = a.b(e, i16 - xpeVar.d(true));
            int b2 = a2.b(e, i17 - xpeVar2.d(true));
            int f3 = fqeVar.f(e, true, true);
            int f4 = fqeVar.f(e, false, true);
            int f5 = fqeVar.f(e, true, false);
            int i20 = f3 + f5;
            int f6 = f4 + fqeVar.f(e, false, false);
            int a3 = xpeVar.a(fqeVar, e, a, i18 + i20, true);
            fqeVar = this;
            int a4 = xpeVar2.a(fqeVar, e, a2, i19 + f6, false);
            int c = a.c(i18, i16 - i20);
            int c2 = a2.c(i19, i17 - f6);
            int i21 = i14 + b + a3;
            if (!fqeVar.M) {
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
                    aqe aqeVar3 = e.a.a.b;
                    if (aqeVar3.b - aqeVar3.a <= 1) {
                        ArrayList arrayList2 = fqeVar.O;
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
            wpeVar = wpeVar3;
            childCount2 = i13;
            wpeVar2 = wpeVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            zpe zpeVar = (zpe) arrayList.get(i26);
            int i27 = zpeVar.l;
            int i28 = zpeVar.d;
            int i29 = i27 - zpeVar.m;
            ArrayList arrayList3 = fqeVar.U;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                zpe zpeVar2 = (zpe) arrayList3.get(i30);
                if (zpeVar.a.a.b.a != zpeVar2.a.a.b.a) {
                    break;
                }
                int i31 = zpeVar.m;
                int i32 = zpeVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = zpeVar2.l - i32;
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
                    zpe zpeVar3 = (zpe) arrayList3.get(i34);
                    if (zpeVar.a.a.b.a != zpeVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = zpeVar.m;
                    int i36 = zpeVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = zpeVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                zpeVar.l = zpeVar.m;
                zpeVar.g();
                max -= i29;
                int i38 = zpeVar.a.a.b.a;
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
                    zpe zpeVar4 = (zpe) arrayList3.get(i41);
                    if (zpeVar == zpeVar4) {
                        i5 = i41;
                    } else {
                        int i42 = zpeVar.a.a.b.a;
                        int i43 = zpeVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (zpeVar4.m != zpeVar4.l) {
                                arrayList.remove(zpeVar4);
                                if (zpeVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = zpeVar4.l - i29;
                            zpeVar4.l = i44;
                            i5 = i41;
                            zpeVar4.d(zpeVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                zpeVar4.q -= i29;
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
        int childCount3 = fqeVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            zpe e2 = fqeVar.e(i45);
            fqeVar.T.h(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        fqeVar.H = i10;
        fqeVar.I = max;
        fqeVar.J = copyOf;
        fqeVar.setMeasuredDimension(i10, max);
    }

    @Override
    public final void requestLayout() {
        wpe wpeVar;
        super.requestLayout();
        wpe wpeVar2 = this.c;
        if (wpeVar2 != null && (wpeVar = this.d) != null) {
            wpeVar2.l();
            wpeVar.l();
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
        wpe wpeVar = this.c;
        wpeVar.u = z;
        wpeVar.k();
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
            zpe e = e(i4);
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
                zpe e2 = e(i9);
                ype ypeVar = e2.b;
                if (ypeVar != null) {
                    i2 = ypeVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    aqe aqeVar = e2.a.a.b;
                    int max = Math.max(0, aqeVar.a);
                    int min = Math.min(i6, aqeVar.b);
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
                zpe e3 = e(i16);
                aqe aqeVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, aqeVar2.a));
                int max4 = Math.max(max3, Math.min(i6, aqeVar2.b));
                int i17 = iArr4[max3];
                int i18 = iArr4[max4];
                e3.q = i17;
                e3.l = Math.max(0, i18 - i17);
                if (e3.c != null) {
                    e3.g();
                }
                this.T.h(e3.b, e3.c());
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
        wpe wpeVar = this.d;
        wpeVar.u = z;
        wpeVar.k();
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
