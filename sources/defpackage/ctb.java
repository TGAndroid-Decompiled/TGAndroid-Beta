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
public final class ctb extends View {
    public static final osb U = new osb((byte) 0);
    public static final osb V = new osb((byte) 1);
    public static final osb W = new osb((byte) 3);
    public static final osb a0 = new osb((byte) 4);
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
    public final btb Q;
    public final ArrayList R;
    public boolean S;
    public final atb T;
    public final fwb a;
    public int b;
    public final ssb c;
    public final ssb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public ctb(Context context, btb btbVar, fwb fwbVar) {
        super(context);
        this.c = new ssb(this, true);
        this.d = new ssb(this, false);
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
        this.a = fwbVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = btbVar;
        atb atbVar = new atb(this, this);
        this.T = atbVar;
        rrc.l(this, atbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(xsb xsbVar, int i, int i2, int i3, int i4) {
        wsb wsbVar = new wsb(i, i2 + i);
        zsb zsbVar = xsbVar.a;
        xsbVar.a = new zsb(zsbVar.a, wsbVar, zsbVar.c, zsbVar.d);
        wsb wsbVar2 = new wsb(i3, i4 + i3);
        zsb zsbVar2 = xsbVar.b;
        xsbVar.b = new zsb(zsbVar2.a, wsbVar2, zsbVar2.c, zsbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        vsb vsbVar = new vsb(this, arrayList.size());
        xsb xsbVar = new xsb();
        wsb wsbVar = new wsb(i2, i4 + i2);
        osb osbVar = a0;
        xsbVar.a = new zsb(false, wsbVar, osbVar, 0.0f);
        xsbVar.b = new zsb(false, new wsb(i, i3 + i), osbVar, 0.0f);
        vsbVar.a = xsbVar;
        vsbVar.j = i2;
        arrayList.add(vsbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        vsb vsbVar = new vsb(this, arrayList.size());
        vsbVar.c = pagetablecell;
        xsb xsbVar = new xsb();
        int i5 = pagetablecell.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        wsb wsbVar = new wsb(i2, i5 + i2);
        osb osbVar = a0;
        xsbVar.a = new zsb(false, wsbVar, osbVar, 0.0f);
        xsbVar.b = new zsb(false, new wsb(i, i3 + i), osbVar, 1.0f);
        vsbVar.a = xsbVar;
        vsbVar.j = i2;
        arrayList.add(vsbVar);
        if (pagetablecell.rowspan > 1) {
            this.L.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        ssb ssbVar;
        zsb zsbVar;
        zsb zsbVar2;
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
                ssbVar = this.c;
            } else {
                ssbVar = this.d;
            }
            int i3 = ssbVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    xsb xsbVar = e(i6).a;
                    if (z) {
                        zsbVar = xsbVar.a;
                    } else {
                        zsbVar = xsbVar.b;
                    }
                    wsb wsbVar = zsbVar.b;
                    boolean z2 = zsbVar.a;
                    int a = wsbVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = wsbVar.a;
                        }
                        if (z) {
                            zsbVar2 = xsbVar.b;
                        } else {
                            zsbVar2 = xsbVar.a;
                        }
                        wsb wsbVar2 = zsbVar2.b;
                        int a2 = wsbVar2.a();
                        int i7 = wsbVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (wsbVar2.a() <= 1024) {
                                boolean z3 = zsbVar2.a;
                                int a3 = wsbVar2.a();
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
                                    l(xsbVar, i4, a, i5, a3);
                                } else {
                                    l(xsbVar, i5, a3, i4, a);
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
        atb atbVar = this.T;
        if (atbVar != null && atbVar.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final vsb e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.R;
            if (i < arrayList.size()) {
                return (vsb) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(vsb vsbVar, boolean z, boolean z2) {
        ssb ssbVar;
        int[] iArr;
        zsb zsbVar;
        int i;
        if (this.h == 1) {
            return g(vsbVar, z, z2);
        }
        if (z) {
            ssbVar = this.c;
        } else {
            ssbVar = this.d;
        }
        if (z2) {
            if (ssbVar.j == null) {
                ssbVar.j = new int[ssbVar.e() + 1];
            }
            if (!ssbVar.k) {
                ssbVar.b(true);
                ssbVar.k = true;
            }
            iArr = ssbVar.j;
        } else {
            if (ssbVar.l == null) {
                ssbVar.l = new int[ssbVar.e() + 1];
            }
            if (!ssbVar.m) {
                ssbVar.b(false);
                ssbVar.m = true;
            }
            iArr = ssbVar.l;
        }
        xsb xsbVar = vsbVar.a;
        if (z) {
            zsbVar = xsbVar.b;
        } else {
            zsbVar = xsbVar.a;
        }
        wsb wsbVar = zsbVar.b;
        if (z2) {
            i = wsbVar.a;
        } else {
            i = wsbVar.b;
        }
        return iArr[i];
    }

    public final int g(vsb vsbVar, boolean z, boolean z2) {
        int i;
        zsb zsbVar;
        ssb ssbVar;
        boolean z3;
        xsb xsbVar = vsbVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) xsbVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) xsbVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) xsbVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) xsbVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                zsbVar = xsbVar.b;
                ssbVar = this.c;
            } else {
                zsbVar = xsbVar.a;
                ssbVar = this.d;
            }
            wsb wsbVar = zsbVar.b;
            if (z && this.J) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            ssbVar.e();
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
        ssb ssbVar = this.c;
        ssbVar.k();
        ssb ssbVar2 = this.d;
        ssbVar2.k();
        if (ssbVar != null && ssbVar2 != null) {
            ssbVar.l();
            ssbVar2.l();
        }
    }

    public final void j(vsb vsbVar, int i, int i2, boolean z) {
        vsbVar.d(f(vsbVar, true, false) + f(vsbVar, true, true) + i, f(vsbVar, false, false) + f(vsbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        zsb zsbVar;
        ssb ssbVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        msb msbVar;
        btb btbVar = this.Q;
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
            msb[] msbVarArr = new msb[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                vsb e = e(i9);
                xsb xsbVar = e.a;
                wsb wsbVar = xsbVar.b.b;
                e.e(btbVar.c(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) xsbVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) xsbVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) xsbVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = wsbVar.a;
                        int a = wsbVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) xsbVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        msbVar = obj;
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
                        msbVar = bbf.b(charSequence, textPaint, wsbVar.a, wsbVar.a(), i8, max, e.e);
                    }
                    msbVarArr[i9] = msbVar;
                    arrayList.add(msbVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = bbf.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                vsb e2 = e(i12);
                msb msbVar2 = msbVarArr[i12];
                if (msbVar2 != null) {
                    xsb xsbVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = msbVar2.e;
                        ((ViewGroup.MarginLayoutParams) xsbVar2).width = i6;
                    } else {
                        wsb wsbVar2 = xsbVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, wsbVar2.a); max3 < Math.min(this.b, wsbVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(btbVar.c(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) xsbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) xsbVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) xsbVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            vsb e3 = e(i14);
            xsb xsbVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(btbVar.c(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) xsbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) xsbVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) xsbVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) xsbVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) xsbVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) xsbVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    zsbVar = xsbVar3.b;
                } else {
                    zsbVar = xsbVar3.a;
                }
                zsb zsbVar2 = zsb.e;
                if (zsbVar.a(z2) == a0) {
                    wsb wsbVar3 = zsbVar.b;
                    if (z2) {
                        ssbVar = this.c;
                    } else {
                        ssbVar = this.d;
                    }
                    int[] g = ssbVar.g();
                    int f = (g[wsbVar3.b] - g[wsbVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        usb usbVar = e3.b;
                        if (usbVar != null) {
                            i2 = usbVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int max5 = Math.max(1, Math.round(f / i2));
                            ((ViewGroup.MarginLayoutParams) xsbVar3).height = max5;
                            e3.m = max5;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) xsbVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) xsbVar3).width, f, false);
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
        ctb ctbVar = this;
        ctbVar.d();
        ssb ssbVar = ctbVar.d;
        ssb ssbVar2 = ctbVar.c;
        if (ssbVar2 != null && ssbVar != null) {
            ssbVar2.l();
            ssbVar.l();
        }
        ctbVar.b = 0;
        int childCount = ctbVar.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            ctbVar.b = Math.max(ctbVar.b, ctbVar.e(i8).a.b.b.b);
        }
        ctbVar.k(i, true);
        if (ctbVar.e == 0) {
            i3 = ssbVar2.i(i);
            if (ctbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                ssbVar2.v.a = i3;
                ssbVar2.w.a = -i3;
                ssbVar2.q = false;
                ssbVar2.g();
            }
            ctbVar.k(i, false);
            i4 = ssbVar.i(i2);
        } else {
            int i9 = ssbVar.i(i2);
            ctbVar.k(i, false);
            i3 = ssbVar2.i(i);
            i4 = i9;
        }
        int max = Math.max(i4, ctbVar.getSuggestedMinimumHeight());
        ctbVar.setMeasuredDimension(i3, max);
        ssbVar2.v.a = i3;
        ssbVar2.w.a = -i3;
        ssbVar2.q = false;
        ssbVar2.g();
        ssbVar.v.a = max;
        ssbVar.w.a = -max;
        ssbVar.q = false;
        ssbVar.g();
        int[] g = ssbVar2.g();
        int[] g2 = ssbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = ctbVar.K;
        arrayList.clear();
        int i10 = g[g.length - 1];
        int childCount2 = ctbVar.getChildCount();
        int i11 = 0;
        while (i11 < childCount2) {
            int i12 = i11;
            vsb e = ctbVar.e(i12);
            xsb xsbVar = e.a;
            zsb zsbVar = xsbVar.b;
            zsb zsbVar2 = xsbVar.a;
            wsb wsbVar = zsbVar.b;
            wsb wsbVar2 = zsbVar2.b;
            int i13 = childCount2;
            int i14 = g[wsbVar.a];
            int i15 = g2[wsbVar2.a];
            int i16 = g[wsbVar.b] - i14;
            int i17 = g2[wsbVar2.b] - i15;
            int i18 = e.k;
            ssb ssbVar3 = ssbVar;
            int i19 = e.l;
            osb a = zsbVar.a(true);
            osb a2 = zsbVar2.a(false);
            bn9 f = ssbVar2.f();
            tsb tsbVar = (tsb) ((Object[]) f.d)[((int[]) f.b)[i12]];
            bn9 f2 = ssbVar3.f();
            ssb ssbVar4 = ssbVar2;
            tsb tsbVar2 = (tsb) ((Object[]) f2.d)[((int[]) f2.b)[i12]];
            int b = a.b(e, i16 - tsbVar.d(true));
            int b2 = a2.b(e, i17 - tsbVar2.d(true));
            int f3 = ctbVar.f(e, true, true);
            int f4 = ctbVar.f(e, false, true);
            int f5 = ctbVar.f(e, true, false);
            int i20 = f3 + f5;
            int f6 = f4 + ctbVar.f(e, false, false);
            int a3 = tsbVar.a(ctbVar, e, a, i18 + i20, true);
            ctbVar = this;
            int a4 = tsbVar2.a(ctbVar, e, a2, i19 + f6, false);
            int c = a.c(i18, i16 - i20);
            int c2 = a2.c(i19, i17 - f6);
            int i21 = i14 + b + a3;
            if (!ctbVar.J) {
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
                    wsb wsbVar3 = e.a.a.b;
                    if (wsbVar3.b - wsbVar3.a <= 1) {
                        ArrayList arrayList2 = ctbVar.L;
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
            ssbVar = ssbVar3;
            childCount2 = i13;
            ssbVar2 = ssbVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            vsb vsbVar = (vsb) arrayList.get(i26);
            int i27 = vsbVar.l;
            int i28 = vsbVar.d;
            int i29 = i27 - vsbVar.m;
            ArrayList arrayList3 = ctbVar.R;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                vsb vsbVar2 = (vsb) arrayList3.get(i30);
                if (vsbVar.a.a.b.a != vsbVar2.a.a.b.a) {
                    break;
                }
                int i31 = vsbVar.m;
                int i32 = vsbVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = vsbVar2.l - i32;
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
                    vsb vsbVar3 = (vsb) arrayList3.get(i34);
                    if (vsbVar.a.a.b.a != vsbVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = vsbVar.m;
                    int i36 = vsbVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = vsbVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                vsbVar.l = vsbVar.m;
                vsbVar.g();
                max -= i29;
                int i38 = vsbVar.a.a.b.a;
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
                    vsb vsbVar4 = (vsb) arrayList3.get(i41);
                    if (vsbVar == vsbVar4) {
                        i5 = i41;
                    } else {
                        int i42 = vsbVar.a.a.b.a;
                        int i43 = vsbVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (vsbVar4.m != vsbVar4.l) {
                                arrayList.remove(vsbVar4);
                                if (vsbVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = vsbVar4.l - i29;
                            vsbVar4.l = i44;
                            i5 = i41;
                            vsbVar4.d(vsbVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                vsbVar4.q -= i29;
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
        int childCount3 = ctbVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            vsb e2 = ctbVar.e(i45);
            ctbVar.Q.k(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        ctbVar.E = i10;
        ctbVar.F = max;
        ctbVar.G = copyOf;
        ctbVar.setMeasuredDimension(i10, max);
    }

    @Override
    public final void requestLayout() {
        ssb ssbVar;
        super.requestLayout();
        ssb ssbVar2 = this.c;
        if (ssbVar2 != null && (ssbVar = this.d) != null) {
            ssbVar2.l();
            ssbVar.l();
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
        ssb ssbVar = this.c;
        ssbVar.u = z;
        ssbVar.k();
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
            vsb e = e(i4);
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
                vsb e2 = e(i9);
                usb usbVar = e2.b;
                if (usbVar != null) {
                    i2 = usbVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    wsb wsbVar = e2.a.a.b;
                    int max = Math.max(0, wsbVar.a);
                    int min = Math.min(i6, wsbVar.b);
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
                vsb e3 = e(i16);
                wsb wsbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, wsbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, wsbVar2.b));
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
        ssb ssbVar = this.d;
        ssbVar.u = z;
        ssbVar.k();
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
