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
public final class vob extends View {
    public static final hob U = new hob((byte) 0);
    public static final hob V = new hob((byte) 1);
    public static final hob W = new hob((byte) 3);
    public static final hob a0 = new hob((byte) 4);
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
    public final uob Q;
    public final ArrayList R;
    public boolean S;
    public final tob T;
    public final yrb a;
    public int b;
    public final lob c;
    public final lob d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public vob(Context context, uob uobVar, yrb yrbVar) {
        super(context);
        this.c = new lob(this, true);
        this.d = new lob(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = ol.M(8.0f);
        this.s = ol.M(9.0f);
        this.w = ol.M(12.0f);
        this.y = true;
        this.G = new int[0];
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new Path();
        this.N = new Path();
        this.O = new RectF();
        this.P = new float[8];
        this.R = new ArrayList();
        this.a = yrbVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = uobVar;
        tob tobVar = new tob(this, this);
        this.T = tobVar;
        jnc.l(this, tobVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(qob qobVar, int i, int i2, int i3, int i4) {
        pob pobVar = new pob(i, i2 + i);
        sob sobVar = qobVar.a;
        qobVar.a = new sob(sobVar.a, pobVar, sobVar.c, sobVar.d);
        pob pobVar2 = new pob(i3, i4 + i3);
        sob sobVar2 = qobVar.b;
        qobVar.b = new sob(sobVar2.a, pobVar2, sobVar2.c, sobVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        oob oobVar = new oob(this, arrayList.size());
        qob qobVar = new qob();
        pob pobVar = new pob(i2, i4 + i2);
        hob hobVar = a0;
        qobVar.a = new sob(false, pobVar, hobVar, 0.0f);
        qobVar.b = new sob(false, new pob(i, i3 + i), hobVar, 0.0f);
        oobVar.a = qobVar;
        oobVar.j = i2;
        arrayList.add(oobVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        oob oobVar = new oob(this, arrayList.size());
        oobVar.c = pagetablecell;
        qob qobVar = new qob();
        int i5 = pagetablecell.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        pob pobVar = new pob(i2, i5 + i2);
        hob hobVar = a0;
        qobVar.a = new sob(false, pobVar, hobVar, 0.0f);
        qobVar.b = new sob(false, new pob(i, i3 + i), hobVar, 1.0f);
        oobVar.a = qobVar;
        oobVar.j = i2;
        arrayList.add(oobVar);
        if (pagetablecell.rowspan > 1) {
            this.L.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        lob lobVar;
        sob sobVar;
        sob sobVar2;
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
                lobVar = this.c;
            } else {
                lobVar = this.d;
            }
            int i3 = lobVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    qob qobVar = e(i6).a;
                    if (z) {
                        sobVar = qobVar.a;
                    } else {
                        sobVar = qobVar.b;
                    }
                    pob pobVar = sobVar.b;
                    boolean z2 = sobVar.a;
                    int a = pobVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = pobVar.a;
                        }
                        if (z) {
                            sobVar2 = qobVar.b;
                        } else {
                            sobVar2 = qobVar.a;
                        }
                        pob pobVar2 = sobVar2.b;
                        int a2 = pobVar2.a();
                        int i7 = pobVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (pobVar2.a() <= 1024) {
                                boolean z3 = sobVar2.a;
                                int a3 = pobVar2.a();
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
                                    l(qobVar, i4, a, i5, a3);
                                } else {
                                    l(qobVar, i5, a3, i4, a);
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
        tob tobVar = this.T;
        if (tobVar != null && tobVar.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final oob e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.R;
            if (i < arrayList.size()) {
                return (oob) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(oob oobVar, boolean z, boolean z2) {
        lob lobVar;
        int[] iArr;
        sob sobVar;
        int i;
        if (this.h == 1) {
            return g(oobVar, z, z2);
        }
        if (z) {
            lobVar = this.c;
        } else {
            lobVar = this.d;
        }
        if (z2) {
            if (lobVar.j == null) {
                lobVar.j = new int[lobVar.e() + 1];
            }
            if (!lobVar.k) {
                lobVar.b(true);
                lobVar.k = true;
            }
            iArr = lobVar.j;
        } else {
            if (lobVar.l == null) {
                lobVar.l = new int[lobVar.e() + 1];
            }
            if (!lobVar.m) {
                lobVar.b(false);
                lobVar.m = true;
            }
            iArr = lobVar.l;
        }
        qob qobVar = oobVar.a;
        if (z) {
            sobVar = qobVar.b;
        } else {
            sobVar = qobVar.a;
        }
        pob pobVar = sobVar.b;
        if (z2) {
            i = pobVar.a;
        } else {
            i = pobVar.b;
        }
        return iArr[i];
    }

    public final int g(oob oobVar, boolean z, boolean z2) {
        int i;
        sob sobVar;
        lob lobVar;
        boolean z3;
        qob qobVar = oobVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) qobVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) qobVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) qobVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) qobVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                sobVar = qobVar.b;
                lobVar = this.c;
            } else {
                sobVar = qobVar.a;
                lobVar = this.d;
            }
            pob pobVar = sobVar.b;
            if (z && this.J) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            lobVar.e();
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
        lob lobVar = this.c;
        lobVar.k();
        lob lobVar2 = this.d;
        lobVar2.k();
        if (lobVar != null && lobVar2 != null) {
            lobVar.l();
            lobVar2.l();
        }
    }

    public final void j(oob oobVar, int i, int i2, boolean z) {
        oobVar.d(f(oobVar, true, false) + f(oobVar, true, true) + i, f(oobVar, false, false) + f(oobVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        sob sobVar;
        lob lobVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        fob fobVar;
        uob uobVar = this.Q;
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
            fob[] fobVarArr = new fob[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                oob e = e(i9);
                qob qobVar = e.a;
                pob pobVar = qobVar.b.b;
                e.e(uobVar.c(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) qobVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) qobVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) qobVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = pobVar.a;
                        int a = pobVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) qobVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        fobVar = obj;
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
                        fobVar = m6f.b(charSequence, textPaint, pobVar.a, pobVar.a(), i8, max, e.e);
                    }
                    fobVarArr[i9] = fobVar;
                    arrayList.add(fobVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = m6f.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                oob e2 = e(i12);
                fob fobVar2 = fobVarArr[i12];
                if (fobVar2 != null) {
                    qob qobVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = fobVar2.e;
                        ((ViewGroup.MarginLayoutParams) qobVar2).width = i6;
                    } else {
                        pob pobVar2 = qobVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, pobVar2.a); max3 < Math.min(this.b, pobVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(uobVar.c(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) qobVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) qobVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) qobVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            oob e3 = e(i14);
            qob qobVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(uobVar.c(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) qobVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) qobVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) qobVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) qobVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) qobVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) qobVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    sobVar = qobVar3.b;
                } else {
                    sobVar = qobVar3.a;
                }
                sob sobVar2 = sob.e;
                if (sobVar.a(z2) == a0) {
                    pob pobVar3 = sobVar.b;
                    if (z2) {
                        lobVar = this.c;
                    } else {
                        lobVar = this.d;
                    }
                    int[] g = lobVar.g();
                    int f = (g[pobVar3.b] - g[pobVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        nob nobVar = e3.b;
                        if (nobVar != null) {
                            i2 = nobVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int max5 = Math.max(1, Math.round(f / i2));
                            ((ViewGroup.MarginLayoutParams) qobVar3).height = max5;
                            e3.m = max5;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) qobVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) qobVar3).width, f, false);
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
        vob vobVar = this;
        vobVar.d();
        lob lobVar = vobVar.d;
        lob lobVar2 = vobVar.c;
        if (lobVar2 != null && lobVar != null) {
            lobVar2.l();
            lobVar.l();
        }
        vobVar.b = 0;
        int childCount = vobVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            vobVar.b = Math.max(vobVar.b, vobVar.e(i7).a.b.b.b);
        }
        vobVar.k(i, true);
        if (vobVar.e == 0) {
            i3 = lobVar2.i(i);
            if (vobVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                lobVar2.v.a = i3;
                lobVar2.w.a = -i3;
                lobVar2.q = false;
                lobVar2.g();
            }
            vobVar.k(i, false);
            i4 = lobVar.i(i2);
        } else {
            int i8 = lobVar.i(i2);
            vobVar.k(i, false);
            i3 = lobVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, vobVar.getSuggestedMinimumHeight());
        vobVar.setMeasuredDimension(i3, max);
        lobVar2.v.a = i3;
        lobVar2.w.a = -i3;
        lobVar2.q = false;
        lobVar2.g();
        lobVar.v.a = max;
        lobVar.w.a = -max;
        lobVar.q = false;
        lobVar.g();
        int[] g = lobVar2.g();
        int[] g2 = lobVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = vobVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = vobVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            oob e = vobVar.e(i11);
            qob qobVar = e.a;
            sob sobVar = qobVar.b;
            sob sobVar2 = qobVar.a;
            pob pobVar = sobVar.b;
            pob pobVar2 = sobVar2.b;
            int i12 = childCount2;
            int i13 = g[pobVar.a];
            int i14 = g2[pobVar2.a];
            int i15 = g[pobVar.b] - i13;
            int i16 = g2[pobVar2.b] - i14;
            int i17 = e.k;
            lob lobVar3 = lobVar;
            int i18 = e.l;
            hob a = sobVar.a(true);
            hob a2 = sobVar2.a(false);
            xs9 f2 = lobVar2.f();
            mob mobVar = (mob) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            xs9 f3 = lobVar3.f();
            lob lobVar4 = lobVar2;
            mob mobVar2 = (mob) ((Object[]) f3.d)[((int[]) f3.b)[i11]];
            int b = a.b(e, i15 - mobVar.d(true));
            int b2 = a2.b(e, i16 - mobVar2.d(true));
            int f4 = vobVar.f(e, true, true);
            int f5 = vobVar.f(e, false, true);
            int f6 = vobVar.f(e, true, false);
            int i19 = f4 + f6;
            int f7 = f5 + vobVar.f(e, false, false);
            int a3 = mobVar.a(vobVar, e, a, i17 + i19, true);
            vobVar = this;
            int a4 = mobVar2.a(vobVar, e, a2, i18 + f7, false);
            int c = a.c(i17, i15 - i19);
            int c2 = a2.c(i18, i16 - f7);
            int i20 = i13 + b + a3;
            if (!vobVar.J) {
                f = f4 + i20;
            } else {
                f = ig4.f(i9, c, f6, i20);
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
                    pob pobVar3 = e.a.a.b;
                    if (pobVar3.b - pobVar3.a <= 1) {
                        ArrayList arrayList2 = vobVar.L;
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
            lobVar = lobVar3;
            childCount2 = i12;
            lobVar2 = lobVar4;
        }
        int size2 = arrayList.size();
        int i25 = 0;
        while (i25 < size2) {
            oob oobVar = (oob) arrayList.get(i25);
            int i26 = oobVar.l;
            int i27 = oobVar.d;
            int i28 = i26 - oobVar.m;
            ArrayList arrayList3 = vobVar.R;
            int size3 = arrayList3.size();
            for (int i29 = i27 + 1; i29 < size3; i29++) {
                oob oobVar2 = (oob) arrayList3.get(i29);
                if (oobVar.a.a.b.a != oobVar2.a.a.b.a) {
                    break;
                }
                int i30 = oobVar.m;
                int i31 = oobVar2.m;
                if (i30 < i31) {
                    z = true;
                    break;
                }
                int i32 = oobVar2.l - i31;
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
                    oob oobVar3 = (oob) arrayList3.get(i33);
                    if (oobVar.a.a.b.a != oobVar3.a.a.b.a) {
                        break;
                    }
                    int i34 = oobVar.m;
                    int i35 = oobVar3.m;
                    if (i34 < i35) {
                        z = true;
                        break;
                    }
                    int i36 = oobVar3.l - i35;
                    if (i36 > 0) {
                        i28 = Math.min(i28, i36);
                    }
                    i33--;
                }
            }
            if (!z) {
                oobVar.l = oobVar.m;
                oobVar.g();
                max -= i28;
                int i37 = oobVar.a.a.b.a;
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
                    oob oobVar4 = (oob) arrayList3.get(i40);
                    if (oobVar == oobVar4) {
                        i5 = i40;
                    } else {
                        int i41 = oobVar.a.a.b.a;
                        int i42 = oobVar4.a.a.b.a;
                        if (i41 == i42) {
                            if (oobVar4.m != oobVar4.l) {
                                arrayList.remove(oobVar4);
                                if (oobVar4.d < i27) {
                                    i39--;
                                }
                                i38--;
                            }
                            int i43 = oobVar4.l - i28;
                            oobVar4.l = i43;
                            i5 = i40;
                            oobVar4.d(oobVar4.k, i43, true);
                        } else {
                            i5 = i40;
                            if (i41 < i42) {
                                oobVar4.q -= i28;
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
        int childCount3 = vobVar.getChildCount();
        for (int i44 = 0; i44 < childCount3; i44++) {
            oob e2 = vobVar.e(i44);
            vobVar.Q.j(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        vobVar.E = i9;
        vobVar.F = max;
        vobVar.G = copyOf;
        vobVar.setMeasuredDimension(i9, max);
    }

    @Override
    public final void requestLayout() {
        lob lobVar;
        super.requestLayout();
        lob lobVar2 = this.c;
        if (lobVar2 != null && (lobVar = this.d) != null) {
            lobVar2.l();
            lobVar.l();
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
        lob lobVar = this.c;
        lobVar.u = z;
        lobVar.k();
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
            oob e = e(i4);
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
                oob e2 = e(i9);
                nob nobVar = e2.b;
                if (nobVar != null) {
                    i2 = nobVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    pob pobVar = e2.a.a.b;
                    int max = Math.max(0, pobVar.a);
                    int min = Math.min(i6, pobVar.b);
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
                oob e3 = e(i16);
                pob pobVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, pobVar2.a));
                int max4 = Math.max(max3, Math.min(i6, pobVar2.b));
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
        lob lobVar = this.d;
        lobVar.u = z;
        lobVar.k();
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
