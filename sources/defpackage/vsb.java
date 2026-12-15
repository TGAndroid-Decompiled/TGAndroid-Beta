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
public final class vsb extends View {
    public static final hsb U = new hsb((byte) 0);
    public static final hsb V = new hsb((byte) 1);
    public static final hsb W = new hsb((byte) 3);
    public static final hsb a0 = new hsb((byte) 4);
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
    public final usb Q;
    public final ArrayList R;
    public boolean S;
    public final tsb T;
    public final yvb a;
    public int b;
    public final lsb c;
    public final lsb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public vsb(Context context, usb usbVar, yvb yvbVar) {
        super(context);
        this.c = new lsb(this, true);
        this.d = new lsb(this, false);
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
        this.a = yvbVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = usbVar;
        tsb tsbVar = new tsb(this, this);
        this.T = tsbVar;
        jrc.l(this, tsbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(qsb qsbVar, int i, int i2, int i3, int i4) {
        psb psbVar = new psb(i, i2 + i);
        ssb ssbVar = qsbVar.a;
        qsbVar.a = new ssb(ssbVar.a, psbVar, ssbVar.c, ssbVar.d);
        psb psbVar2 = new psb(i3, i4 + i3);
        ssb ssbVar2 = qsbVar.b;
        qsbVar.b = new ssb(ssbVar2.a, psbVar2, ssbVar2.c, ssbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        osb osbVar = new osb(this, arrayList.size());
        qsb qsbVar = new qsb();
        psb psbVar = new psb(i2, i4 + i2);
        hsb hsbVar = a0;
        qsbVar.a = new ssb(false, psbVar, hsbVar, 0.0f);
        qsbVar.b = new ssb(false, new psb(i, i3 + i), hsbVar, 0.0f);
        osbVar.a = qsbVar;
        osbVar.j = i2;
        arrayList.add(osbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        osb osbVar = new osb(this, arrayList.size());
        osbVar.c = pagetablecell;
        qsb qsbVar = new qsb();
        int i5 = pagetablecell.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        psb psbVar = new psb(i2, i5 + i2);
        hsb hsbVar = a0;
        qsbVar.a = new ssb(false, psbVar, hsbVar, 0.0f);
        qsbVar.b = new ssb(false, new psb(i, i3 + i), hsbVar, 1.0f);
        osbVar.a = qsbVar;
        osbVar.j = i2;
        arrayList.add(osbVar);
        if (pagetablecell.rowspan > 1) {
            this.L.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        lsb lsbVar;
        ssb ssbVar;
        ssb ssbVar2;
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
                lsbVar = this.c;
            } else {
                lsbVar = this.d;
            }
            int i3 = lsbVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    qsb qsbVar = e(i6).a;
                    if (z) {
                        ssbVar = qsbVar.a;
                    } else {
                        ssbVar = qsbVar.b;
                    }
                    psb psbVar = ssbVar.b;
                    boolean z2 = ssbVar.a;
                    int a = psbVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = psbVar.a;
                        }
                        if (z) {
                            ssbVar2 = qsbVar.b;
                        } else {
                            ssbVar2 = qsbVar.a;
                        }
                        psb psbVar2 = ssbVar2.b;
                        int a2 = psbVar2.a();
                        int i7 = psbVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (psbVar2.a() <= 1024) {
                                boolean z3 = ssbVar2.a;
                                int a3 = psbVar2.a();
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
                                    l(qsbVar, i4, a, i5, a3);
                                } else {
                                    l(qsbVar, i5, a3, i4, a);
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
        tsb tsbVar = this.T;
        if (tsbVar != null && tsbVar.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final osb e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.R;
            if (i < arrayList.size()) {
                return (osb) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(osb osbVar, boolean z, boolean z2) {
        lsb lsbVar;
        int[] iArr;
        ssb ssbVar;
        int i;
        if (this.h == 1) {
            return g(osbVar, z, z2);
        }
        if (z) {
            lsbVar = this.c;
        } else {
            lsbVar = this.d;
        }
        if (z2) {
            if (lsbVar.j == null) {
                lsbVar.j = new int[lsbVar.e() + 1];
            }
            if (!lsbVar.k) {
                lsbVar.b(true);
                lsbVar.k = true;
            }
            iArr = lsbVar.j;
        } else {
            if (lsbVar.l == null) {
                lsbVar.l = new int[lsbVar.e() + 1];
            }
            if (!lsbVar.m) {
                lsbVar.b(false);
                lsbVar.m = true;
            }
            iArr = lsbVar.l;
        }
        qsb qsbVar = osbVar.a;
        if (z) {
            ssbVar = qsbVar.b;
        } else {
            ssbVar = qsbVar.a;
        }
        psb psbVar = ssbVar.b;
        if (z2) {
            i = psbVar.a;
        } else {
            i = psbVar.b;
        }
        return iArr[i];
    }

    public final int g(osb osbVar, boolean z, boolean z2) {
        int i;
        ssb ssbVar;
        lsb lsbVar;
        boolean z3;
        qsb qsbVar = osbVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) qsbVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) qsbVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) qsbVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) qsbVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                ssbVar = qsbVar.b;
                lsbVar = this.c;
            } else {
                ssbVar = qsbVar.a;
                lsbVar = this.d;
            }
            psb psbVar = ssbVar.b;
            if (z && this.J) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            lsbVar.e();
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
        lsb lsbVar = this.c;
        lsbVar.k();
        lsb lsbVar2 = this.d;
        lsbVar2.k();
        if (lsbVar != null && lsbVar2 != null) {
            lsbVar.l();
            lsbVar2.l();
        }
    }

    public final void j(osb osbVar, int i, int i2, boolean z) {
        osbVar.d(f(osbVar, true, false) + f(osbVar, true, true) + i, f(osbVar, false, false) + f(osbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        ssb ssbVar;
        lsb lsbVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        fsb fsbVar;
        usb usbVar = this.Q;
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
            fsb[] fsbVarArr = new fsb[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                osb e = e(i9);
                qsb qsbVar = e.a;
                psb psbVar = qsbVar.b.b;
                e.e(usbVar.c(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) qsbVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) qsbVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) qsbVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = psbVar.a;
                        int a = psbVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) qsbVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        fsbVar = obj;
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
                        fsbVar = raf.b(charSequence, textPaint, psbVar.a, psbVar.a(), i8, max, e.e);
                    }
                    fsbVarArr[i9] = fsbVar;
                    arrayList.add(fsbVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = raf.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                osb e2 = e(i12);
                fsb fsbVar2 = fsbVarArr[i12];
                if (fsbVar2 != null) {
                    qsb qsbVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = fsbVar2.e;
                        ((ViewGroup.MarginLayoutParams) qsbVar2).width = i6;
                    } else {
                        psb psbVar2 = qsbVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, psbVar2.a); max3 < Math.min(this.b, psbVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(usbVar.c(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) qsbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) qsbVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) qsbVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            osb e3 = e(i14);
            qsb qsbVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(usbVar.c(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) qsbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) qsbVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) qsbVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) qsbVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) qsbVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) qsbVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    ssbVar = qsbVar3.b;
                } else {
                    ssbVar = qsbVar3.a;
                }
                ssb ssbVar2 = ssb.e;
                if (ssbVar.a(z2) == a0) {
                    psb psbVar3 = ssbVar.b;
                    if (z2) {
                        lsbVar = this.c;
                    } else {
                        lsbVar = this.d;
                    }
                    int[] g = lsbVar.g();
                    int f = (g[psbVar3.b] - g[psbVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        nsb nsbVar = e3.b;
                        if (nsbVar != null) {
                            i2 = nsbVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int max5 = Math.max(1, Math.round(f / i2));
                            ((ViewGroup.MarginLayoutParams) qsbVar3).height = max5;
                            e3.m = max5;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) qsbVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) qsbVar3).width, f, false);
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
        vsb vsbVar = this;
        vsbVar.d();
        lsb lsbVar = vsbVar.d;
        lsb lsbVar2 = vsbVar.c;
        if (lsbVar2 != null && lsbVar != null) {
            lsbVar2.l();
            lsbVar.l();
        }
        vsbVar.b = 0;
        int childCount = vsbVar.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            vsbVar.b = Math.max(vsbVar.b, vsbVar.e(i8).a.b.b.b);
        }
        vsbVar.k(i, true);
        if (vsbVar.e == 0) {
            i3 = lsbVar2.i(i);
            if (vsbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                lsbVar2.v.a = i3;
                lsbVar2.w.a = -i3;
                lsbVar2.q = false;
                lsbVar2.g();
            }
            vsbVar.k(i, false);
            i4 = lsbVar.i(i2);
        } else {
            int i9 = lsbVar.i(i2);
            vsbVar.k(i, false);
            i3 = lsbVar2.i(i);
            i4 = i9;
        }
        int max = Math.max(i4, vsbVar.getSuggestedMinimumHeight());
        vsbVar.setMeasuredDimension(i3, max);
        lsbVar2.v.a = i3;
        lsbVar2.w.a = -i3;
        lsbVar2.q = false;
        lsbVar2.g();
        lsbVar.v.a = max;
        lsbVar.w.a = -max;
        lsbVar.q = false;
        lsbVar.g();
        int[] g = lsbVar2.g();
        int[] g2 = lsbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = vsbVar.K;
        arrayList.clear();
        int i10 = g[g.length - 1];
        int childCount2 = vsbVar.getChildCount();
        int i11 = 0;
        while (i11 < childCount2) {
            int i12 = i11;
            osb e = vsbVar.e(i12);
            qsb qsbVar = e.a;
            ssb ssbVar = qsbVar.b;
            ssb ssbVar2 = qsbVar.a;
            psb psbVar = ssbVar.b;
            psb psbVar2 = ssbVar2.b;
            int i13 = childCount2;
            int i14 = g[psbVar.a];
            int i15 = g2[psbVar2.a];
            int i16 = g[psbVar.b] - i14;
            int i17 = g2[psbVar2.b] - i15;
            int i18 = e.k;
            lsb lsbVar3 = lsbVar;
            int i19 = e.l;
            hsb a = ssbVar.a(true);
            hsb a2 = ssbVar2.a(false);
            ym9 f = lsbVar2.f();
            msb msbVar = (msb) ((Object[]) f.d)[((int[]) f.b)[i12]];
            ym9 f2 = lsbVar3.f();
            lsb lsbVar4 = lsbVar2;
            msb msbVar2 = (msb) ((Object[]) f2.d)[((int[]) f2.b)[i12]];
            int b = a.b(e, i16 - msbVar.d(true));
            int b2 = a2.b(e, i17 - msbVar2.d(true));
            int f3 = vsbVar.f(e, true, true);
            int f4 = vsbVar.f(e, false, true);
            int f5 = vsbVar.f(e, true, false);
            int i20 = f3 + f5;
            int f6 = f4 + vsbVar.f(e, false, false);
            int a3 = msbVar.a(vsbVar, e, a, i18 + i20, true);
            vsbVar = this;
            int a4 = msbVar2.a(vsbVar, e, a2, i19 + f6, false);
            int c = a.c(i18, i16 - i20);
            int c2 = a2.c(i19, i17 - f6);
            int i21 = i14 + b + a3;
            if (!vsbVar.J) {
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
                    psb psbVar3 = e.a.a.b;
                    if (psbVar3.b - psbVar3.a <= 1) {
                        ArrayList arrayList2 = vsbVar.L;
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
            lsbVar = lsbVar3;
            childCount2 = i13;
            lsbVar2 = lsbVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            osb osbVar = (osb) arrayList.get(i26);
            int i27 = osbVar.l;
            int i28 = osbVar.d;
            int i29 = i27 - osbVar.m;
            ArrayList arrayList3 = vsbVar.R;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                osb osbVar2 = (osb) arrayList3.get(i30);
                if (osbVar.a.a.b.a != osbVar2.a.a.b.a) {
                    break;
                }
                int i31 = osbVar.m;
                int i32 = osbVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = osbVar2.l - i32;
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
                    osb osbVar3 = (osb) arrayList3.get(i34);
                    if (osbVar.a.a.b.a != osbVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = osbVar.m;
                    int i36 = osbVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = osbVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                osbVar.l = osbVar.m;
                osbVar.g();
                max -= i29;
                int i38 = osbVar.a.a.b.a;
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
                    osb osbVar4 = (osb) arrayList3.get(i41);
                    if (osbVar == osbVar4) {
                        i5 = i41;
                    } else {
                        int i42 = osbVar.a.a.b.a;
                        int i43 = osbVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (osbVar4.m != osbVar4.l) {
                                arrayList.remove(osbVar4);
                                if (osbVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = osbVar4.l - i29;
                            osbVar4.l = i44;
                            i5 = i41;
                            osbVar4.d(osbVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                osbVar4.q -= i29;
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
        int childCount3 = vsbVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            osb e2 = vsbVar.e(i45);
            vsbVar.Q.k(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        vsbVar.E = i10;
        vsbVar.F = max;
        vsbVar.G = copyOf;
        vsbVar.setMeasuredDimension(i10, max);
    }

    @Override
    public final void requestLayout() {
        lsb lsbVar;
        super.requestLayout();
        lsb lsbVar2 = this.c;
        if (lsbVar2 != null && (lsbVar = this.d) != null) {
            lsbVar2.l();
            lsbVar.l();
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
        lsb lsbVar = this.c;
        lsbVar.u = z;
        lsbVar.k();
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
            osb e = e(i4);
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
                osb e2 = e(i9);
                nsb nsbVar = e2.b;
                if (nsbVar != null) {
                    i2 = nsbVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    psb psbVar = e2.a.a.b;
                    int max = Math.max(0, psbVar.a);
                    int min = Math.min(i6, psbVar.b);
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
                osb e3 = e(i16);
                psb psbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, psbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, psbVar2.b));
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
        lsb lsbVar = this.d;
        lsbVar.u = z;
        lsbVar.k();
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
