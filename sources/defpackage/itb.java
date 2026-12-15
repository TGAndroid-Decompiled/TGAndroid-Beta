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
public final class itb extends View {
    public static final usb U = new usb((byte) 0);
    public static final usb V = new usb((byte) 1);
    public static final usb W = new usb((byte) 3);
    public static final usb a0 = new usb((byte) 4);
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
    public final htb Q;
    public final ArrayList R;
    public boolean S;
    public final gtb T;
    public final jwb a;
    public int b;
    public final ysb c;
    public final ysb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public itb(Context context, htb htbVar, jwb jwbVar) {
        super(context);
        this.c = new ysb(this, true);
        this.d = new ysb(this, false);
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
        this.a = jwbVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = htbVar;
        gtb gtbVar = new gtb(this, this);
        this.T = gtbVar;
        vrc.l(this, gtbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(dtb dtbVar, int i, int i2, int i3, int i4) {
        ctb ctbVar = new ctb(i, i2 + i);
        ftb ftbVar = dtbVar.a;
        dtbVar.a = new ftb(ftbVar.a, ctbVar, ftbVar.c, ftbVar.d);
        ctb ctbVar2 = new ctb(i3, i4 + i3);
        ftb ftbVar2 = dtbVar.b;
        dtbVar.b = new ftb(ftbVar2.a, ctbVar2, ftbVar2.c, ftbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        btb btbVar = new btb(this, arrayList.size());
        dtb dtbVar = new dtb();
        ctb ctbVar = new ctb(i2, i4 + i2);
        usb usbVar = a0;
        dtbVar.a = new ftb(false, ctbVar, usbVar, 0.0f);
        dtbVar.b = new ftb(false, new ctb(i, i3 + i), usbVar, 0.0f);
        btbVar.a = dtbVar;
        btbVar.j = i2;
        arrayList.add(btbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        btb btbVar = new btb(this, arrayList.size());
        btbVar.c = pagetablecell;
        dtb dtbVar = new dtb();
        int i5 = pagetablecell.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        ctb ctbVar = new ctb(i2, i5 + i2);
        usb usbVar = a0;
        dtbVar.a = new ftb(false, ctbVar, usbVar, 0.0f);
        dtbVar.b = new ftb(false, new ctb(i, i3 + i), usbVar, 1.0f);
        btbVar.a = dtbVar;
        btbVar.j = i2;
        arrayList.add(btbVar);
        if (pagetablecell.rowspan > 1) {
            this.L.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        ysb ysbVar;
        ftb ftbVar;
        ftb ftbVar2;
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
                ysbVar = this.c;
            } else {
                ysbVar = this.d;
            }
            int i3 = ysbVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    dtb dtbVar = e(i6).a;
                    if (z) {
                        ftbVar = dtbVar.a;
                    } else {
                        ftbVar = dtbVar.b;
                    }
                    ctb ctbVar = ftbVar.b;
                    boolean z2 = ftbVar.a;
                    int a = ctbVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = ctbVar.a;
                        }
                        if (z) {
                            ftbVar2 = dtbVar.b;
                        } else {
                            ftbVar2 = dtbVar.a;
                        }
                        ctb ctbVar2 = ftbVar2.b;
                        int a2 = ctbVar2.a();
                        int i7 = ctbVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (ctbVar2.a() <= 1024) {
                                boolean z3 = ftbVar2.a;
                                int a3 = ctbVar2.a();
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
                                    l(dtbVar, i4, a, i5, a3);
                                } else {
                                    l(dtbVar, i5, a3, i4, a);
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
        gtb gtbVar = this.T;
        if (gtbVar != null && gtbVar.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final btb e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.R;
            if (i < arrayList.size()) {
                return (btb) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(btb btbVar, boolean z, boolean z2) {
        ysb ysbVar;
        int[] iArr;
        ftb ftbVar;
        int i;
        if (this.h == 1) {
            return g(btbVar, z, z2);
        }
        if (z) {
            ysbVar = this.c;
        } else {
            ysbVar = this.d;
        }
        if (z2) {
            if (ysbVar.j == null) {
                ysbVar.j = new int[ysbVar.e() + 1];
            }
            if (!ysbVar.k) {
                ysbVar.b(true);
                ysbVar.k = true;
            }
            iArr = ysbVar.j;
        } else {
            if (ysbVar.l == null) {
                ysbVar.l = new int[ysbVar.e() + 1];
            }
            if (!ysbVar.m) {
                ysbVar.b(false);
                ysbVar.m = true;
            }
            iArr = ysbVar.l;
        }
        dtb dtbVar = btbVar.a;
        if (z) {
            ftbVar = dtbVar.b;
        } else {
            ftbVar = dtbVar.a;
        }
        ctb ctbVar = ftbVar.b;
        if (z2) {
            i = ctbVar.a;
        } else {
            i = ctbVar.b;
        }
        return iArr[i];
    }

    public final int g(btb btbVar, boolean z, boolean z2) {
        int i;
        ftb ftbVar;
        ysb ysbVar;
        boolean z3;
        dtb dtbVar = btbVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) dtbVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) dtbVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) dtbVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) dtbVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                ftbVar = dtbVar.b;
                ysbVar = this.c;
            } else {
                ftbVar = dtbVar.a;
                ysbVar = this.d;
            }
            ctb ctbVar = ftbVar.b;
            if (z && this.J) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            ysbVar.e();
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
        ysb ysbVar = this.c;
        ysbVar.k();
        ysb ysbVar2 = this.d;
        ysbVar2.k();
        if (ysbVar != null && ysbVar2 != null) {
            ysbVar.l();
            ysbVar2.l();
        }
    }

    public final void j(btb btbVar, int i, int i2, boolean z) {
        btbVar.d(f(btbVar, true, false) + f(btbVar, true, true) + i, f(btbVar, false, false) + f(btbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        ftb ftbVar;
        ysb ysbVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        ssb ssbVar;
        htb htbVar = this.Q;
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
            ssb[] ssbVarArr = new ssb[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                btb e = e(i9);
                dtb dtbVar = e.a;
                ctb ctbVar = dtbVar.b.b;
                e.e(htbVar.c(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) dtbVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) dtbVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) dtbVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = ctbVar.a;
                        int a = ctbVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) dtbVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        ssbVar = obj;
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
                        ssbVar = fbf.b(charSequence, textPaint, ctbVar.a, ctbVar.a(), i8, max, e.e);
                    }
                    ssbVarArr[i9] = ssbVar;
                    arrayList.add(ssbVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = fbf.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                btb e2 = e(i12);
                ssb ssbVar2 = ssbVarArr[i12];
                if (ssbVar2 != null) {
                    dtb dtbVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = ssbVar2.e;
                        ((ViewGroup.MarginLayoutParams) dtbVar2).width = i6;
                    } else {
                        ctb ctbVar2 = dtbVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, ctbVar2.a); max3 < Math.min(this.b, ctbVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(htbVar.c(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) dtbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) dtbVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) dtbVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            btb e3 = e(i14);
            dtb dtbVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(htbVar.c(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) dtbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) dtbVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) dtbVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) dtbVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) dtbVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) dtbVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    ftbVar = dtbVar3.b;
                } else {
                    ftbVar = dtbVar3.a;
                }
                ftb ftbVar2 = ftb.e;
                if (ftbVar.a(z2) == a0) {
                    ctb ctbVar3 = ftbVar.b;
                    if (z2) {
                        ysbVar = this.c;
                    } else {
                        ysbVar = this.d;
                    }
                    int[] g = ysbVar.g();
                    int f = (g[ctbVar3.b] - g[ctbVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        atb atbVar = e3.b;
                        if (atbVar != null) {
                            i2 = atbVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int max5 = Math.max(1, Math.round(f / i2));
                            ((ViewGroup.MarginLayoutParams) dtbVar3).height = max5;
                            e3.m = max5;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) dtbVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) dtbVar3).width, f, false);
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
        itb itbVar = this;
        itbVar.d();
        ysb ysbVar = itbVar.d;
        ysb ysbVar2 = itbVar.c;
        if (ysbVar2 != null && ysbVar != null) {
            ysbVar2.l();
            ysbVar.l();
        }
        itbVar.b = 0;
        int childCount = itbVar.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            itbVar.b = Math.max(itbVar.b, itbVar.e(i8).a.b.b.b);
        }
        itbVar.k(i, true);
        if (itbVar.e == 0) {
            i3 = ysbVar2.i(i);
            if (itbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                ysbVar2.v.a = i3;
                ysbVar2.w.a = -i3;
                ysbVar2.q = false;
                ysbVar2.g();
            }
            itbVar.k(i, false);
            i4 = ysbVar.i(i2);
        } else {
            int i9 = ysbVar.i(i2);
            itbVar.k(i, false);
            i3 = ysbVar2.i(i);
            i4 = i9;
        }
        int max = Math.max(i4, itbVar.getSuggestedMinimumHeight());
        itbVar.setMeasuredDimension(i3, max);
        ysbVar2.v.a = i3;
        ysbVar2.w.a = -i3;
        ysbVar2.q = false;
        ysbVar2.g();
        ysbVar.v.a = max;
        ysbVar.w.a = -max;
        ysbVar.q = false;
        ysbVar.g();
        int[] g = ysbVar2.g();
        int[] g2 = ysbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = itbVar.K;
        arrayList.clear();
        int i10 = g[g.length - 1];
        int childCount2 = itbVar.getChildCount();
        int i11 = 0;
        while (i11 < childCount2) {
            int i12 = i11;
            btb e = itbVar.e(i12);
            dtb dtbVar = e.a;
            ftb ftbVar = dtbVar.b;
            ftb ftbVar2 = dtbVar.a;
            ctb ctbVar = ftbVar.b;
            ctb ctbVar2 = ftbVar2.b;
            int i13 = childCount2;
            int i14 = g[ctbVar.a];
            int i15 = g2[ctbVar2.a];
            int i16 = g[ctbVar.b] - i14;
            int i17 = g2[ctbVar2.b] - i15;
            int i18 = e.k;
            ysb ysbVar3 = ysbVar;
            int i19 = e.l;
            usb a = ftbVar.a(true);
            usb a2 = ftbVar2.a(false);
            en9 f = ysbVar2.f();
            zsb zsbVar = (zsb) ((Object[]) f.d)[((int[]) f.b)[i12]];
            en9 f2 = ysbVar3.f();
            ysb ysbVar4 = ysbVar2;
            zsb zsbVar2 = (zsb) ((Object[]) f2.d)[((int[]) f2.b)[i12]];
            int b = a.b(e, i16 - zsbVar.d(true));
            int b2 = a2.b(e, i17 - zsbVar2.d(true));
            int f3 = itbVar.f(e, true, true);
            int f4 = itbVar.f(e, false, true);
            int f5 = itbVar.f(e, true, false);
            int i20 = f3 + f5;
            int f6 = f4 + itbVar.f(e, false, false);
            int a3 = zsbVar.a(itbVar, e, a, i18 + i20, true);
            itbVar = this;
            int a4 = zsbVar2.a(itbVar, e, a2, i19 + f6, false);
            int c = a.c(i18, i16 - i20);
            int c2 = a2.c(i19, i17 - f6);
            int i21 = i14 + b + a3;
            if (!itbVar.J) {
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
                    ctb ctbVar3 = e.a.a.b;
                    if (ctbVar3.b - ctbVar3.a <= 1) {
                        ArrayList arrayList2 = itbVar.L;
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
            ysbVar = ysbVar3;
            childCount2 = i13;
            ysbVar2 = ysbVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            btb btbVar = (btb) arrayList.get(i26);
            int i27 = btbVar.l;
            int i28 = btbVar.d;
            int i29 = i27 - btbVar.m;
            ArrayList arrayList3 = itbVar.R;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                btb btbVar2 = (btb) arrayList3.get(i30);
                if (btbVar.a.a.b.a != btbVar2.a.a.b.a) {
                    break;
                }
                int i31 = btbVar.m;
                int i32 = btbVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = btbVar2.l - i32;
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
                    btb btbVar3 = (btb) arrayList3.get(i34);
                    if (btbVar.a.a.b.a != btbVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = btbVar.m;
                    int i36 = btbVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = btbVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                btbVar.l = btbVar.m;
                btbVar.g();
                max -= i29;
                int i38 = btbVar.a.a.b.a;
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
                    btb btbVar4 = (btb) arrayList3.get(i41);
                    if (btbVar == btbVar4) {
                        i5 = i41;
                    } else {
                        int i42 = btbVar.a.a.b.a;
                        int i43 = btbVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (btbVar4.m != btbVar4.l) {
                                arrayList.remove(btbVar4);
                                if (btbVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = btbVar4.l - i29;
                            btbVar4.l = i44;
                            i5 = i41;
                            btbVar4.d(btbVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                btbVar4.q -= i29;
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
        int childCount3 = itbVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            btb e2 = itbVar.e(i45);
            itbVar.Q.k(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        itbVar.E = i10;
        itbVar.F = max;
        itbVar.G = copyOf;
        itbVar.setMeasuredDimension(i10, max);
    }

    @Override
    public final void requestLayout() {
        ysb ysbVar;
        super.requestLayout();
        ysb ysbVar2 = this.c;
        if (ysbVar2 != null && (ysbVar = this.d) != null) {
            ysbVar2.l();
            ysbVar.l();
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
        ysb ysbVar = this.c;
        ysbVar.u = z;
        ysbVar.k();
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
            btb e = e(i4);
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
                btb e2 = e(i9);
                atb atbVar = e2.b;
                if (atbVar != null) {
                    i2 = atbVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    ctb ctbVar = e2.a.a.b;
                    int max = Math.max(0, ctbVar.a);
                    int min = Math.min(i6, ctbVar.b);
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
                btb e3 = e(i16);
                ctb ctbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, ctbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, ctbVar2.b));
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
        ysb ysbVar = this.d;
        ysbVar.u = z;
        ysbVar.k();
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
