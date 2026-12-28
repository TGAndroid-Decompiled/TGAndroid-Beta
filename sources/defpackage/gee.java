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
public final class gee extends View {
    public static final tde a0 = new tde((byte) 0);
    public static final tde b0 = new tde((byte) 1);
    public static final tde c0 = new tde((byte) 3);
    public static final tde d0 = new tde((byte) 4);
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
    public final fee T;
    public final ArrayList U;
    public boolean V;
    public final tz0 W;
    public final che a;
    public int b;
    public final xde c;
    public final xde d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public gee(Context context, fee feeVar, che cheVar) {
        super(context);
        this.c = new xde(this, true);
        this.d = new xde(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = nm.M(8.0f);
        this.s = nm.M(9.0f);
        this.w = nm.M(12.0f);
        this.y = true;
        this.J = new int[0];
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new Path();
        this.Q = new Path();
        this.R = new RectF();
        this.S = new float[8];
        this.U = new ArrayList();
        this.a = cheVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.T = feeVar;
        tz0 tz0Var = new tz0(this, this);
        this.W = tz0Var;
        fef.l(this, tz0Var);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(cee ceeVar, int i, int i2, int i3, int i4) {
        bee beeVar = new bee(i, i2 + i);
        eee eeeVar = ceeVar.a;
        ceeVar.a = new eee(eeeVar.a, beeVar, eeeVar.c, eeeVar.d);
        bee beeVar2 = new bee(i3, i4 + i3);
        eee eeeVar2 = ceeVar.b;
        ceeVar.b = new eee(eeeVar2.a, beeVar2, eeeVar2.c, eeeVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.U;
        aee aeeVar = new aee(this, arrayList.size());
        cee ceeVar = new cee();
        bee beeVar = new bee(i2, i4 + i2);
        tde tdeVar = d0;
        ceeVar.a = new eee(false, beeVar, tdeVar, 0.0f);
        ceeVar.b = new eee(false, new bee(i, i3 + i), tdeVar, 0.0f);
        aeeVar.a = ceeVar;
        aeeVar.j = i2;
        arrayList.add(aeeVar);
        i();
    }

    public final void c(qhc qhcVar, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.U;
        aee aeeVar = new aee(this, arrayList.size());
        aeeVar.c = qhcVar;
        cee ceeVar = new cee();
        int i5 = qhcVar.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        bee beeVar = new bee(i2, i5 + i2);
        tde tdeVar = d0;
        ceeVar.a = new eee(false, beeVar, tdeVar, 0.0f);
        ceeVar.b = new eee(false, new bee(i, i3 + i), tdeVar, 1.0f);
        aeeVar.a = ceeVar;
        aeeVar.j = i2;
        arrayList.add(aeeVar);
        if (qhcVar.rowspan > 1) {
            this.O.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        xde xdeVar;
        eee eeeVar;
        eee eeeVar2;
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
                xdeVar = this.c;
            } else {
                xdeVar = this.d;
            }
            int i3 = xdeVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    cee ceeVar = e(i6).a;
                    if (z) {
                        eeeVar = ceeVar.a;
                    } else {
                        eeeVar = ceeVar.b;
                    }
                    bee beeVar = eeeVar.b;
                    boolean z2 = eeeVar.a;
                    int a = beeVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = beeVar.a;
                        }
                        if (z) {
                            eeeVar2 = ceeVar.b;
                        } else {
                            eeeVar2 = ceeVar.a;
                        }
                        bee beeVar2 = eeeVar2.b;
                        int a2 = beeVar2.a();
                        int i7 = beeVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (beeVar2.a() <= 1024) {
                                boolean z3 = eeeVar2.a;
                                int a3 = beeVar2.a();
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
                                    l(ceeVar, i4, a, i5, a3);
                                } else {
                                    l(ceeVar, i5, a3, i4, a);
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
        tz0 tz0Var = this.W;
        if (tz0Var != null && tz0Var.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final aee e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.U;
            if (i < arrayList.size()) {
                return (aee) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(aee aeeVar, boolean z, boolean z2) {
        xde xdeVar;
        int[] iArr;
        eee eeeVar;
        int i;
        if (this.h == 1) {
            return g(aeeVar, z, z2);
        }
        if (z) {
            xdeVar = this.c;
        } else {
            xdeVar = this.d;
        }
        if (z2) {
            if (xdeVar.j == null) {
                xdeVar.j = new int[xdeVar.e() + 1];
            }
            if (!xdeVar.k) {
                xdeVar.b(true);
                xdeVar.k = true;
            }
            iArr = xdeVar.j;
        } else {
            if (xdeVar.l == null) {
                xdeVar.l = new int[xdeVar.e() + 1];
            }
            if (!xdeVar.m) {
                xdeVar.b(false);
                xdeVar.m = true;
            }
            iArr = xdeVar.l;
        }
        cee ceeVar = aeeVar.a;
        if (z) {
            eeeVar = ceeVar.b;
        } else {
            eeeVar = ceeVar.a;
        }
        bee beeVar = eeeVar.b;
        if (z2) {
            i = beeVar.a;
        } else {
            i = beeVar.b;
        }
        return iArr[i];
    }

    public final int g(aee aeeVar, boolean z, boolean z2) {
        int i;
        eee eeeVar;
        xde xdeVar;
        boolean z3;
        cee ceeVar = aeeVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) ceeVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) ceeVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) ceeVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) ceeVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                eeeVar = ceeVar.b;
                xdeVar = this.c;
            } else {
                eeeVar = ceeVar.a;
                xdeVar = this.d;
            }
            bee beeVar = eeeVar.b;
            if (z && this.M) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            xdeVar.e();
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
        xde xdeVar = this.c;
        xdeVar.k();
        xde xdeVar2 = this.d;
        xdeVar2.k();
        if (xdeVar != null && xdeVar2 != null) {
            xdeVar.l();
            xdeVar2.l();
        }
    }

    public final void j(aee aeeVar, int i, int i2, boolean z) {
        aeeVar.d(f(aeeVar, true, false) + f(aeeVar, true, true) + i, f(aeeVar, false, false) + f(aeeVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        eee eeeVar;
        xde xdeVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        rde rdeVar;
        fee feeVar = this.T;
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
            rde[] rdeVarArr = new rde[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                aee e = e(i9);
                cee ceeVar = e.a;
                bee beeVar = ceeVar.b.b;
                e.e(feeVar.k(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) ceeVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) ceeVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) ceeVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = beeVar.a;
                        int a = beeVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) ceeVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        rdeVar = obj;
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
                        rdeVar = szh.b(charSequence, textPaint, beeVar.a, beeVar.a(), i8, max, e.e);
                    }
                    rdeVarArr[i9] = rdeVar;
                    arrayList.add(rdeVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = szh.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                aee e2 = e(i12);
                rde rdeVar2 = rdeVarArr[i12];
                if (rdeVar2 != null) {
                    cee ceeVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = rdeVar2.e;
                        ((ViewGroup.MarginLayoutParams) ceeVar2).width = i6;
                    } else {
                        bee beeVar2 = ceeVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, beeVar2.a); max3 < Math.min(this.b, beeVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(feeVar.k(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) ceeVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) ceeVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) ceeVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            aee e3 = e(i14);
            cee ceeVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(feeVar.k(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) ceeVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) ceeVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) ceeVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) ceeVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) ceeVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) ceeVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    eeeVar = ceeVar3.b;
                } else {
                    eeeVar = ceeVar3.a;
                }
                eee eeeVar2 = eee.e;
                if (eeeVar.a(z2) == d0) {
                    bee beeVar3 = eeeVar.b;
                    if (z2) {
                        xdeVar = this.c;
                    } else {
                        xdeVar = this.d;
                    }
                    int[] g = xdeVar.g();
                    int f = (g[beeVar3.b] - g[beeVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        zde zdeVar = e3.b;
                        if (zdeVar != null) {
                            i2 = zdeVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int e4 = g59.e(f, i2, 1);
                            ((ViewGroup.MarginLayoutParams) ceeVar3).height = e4;
                            e3.m = e4;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) ceeVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) ceeVar3).width, f, false);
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
        gee geeVar = this;
        geeVar.d();
        xde xdeVar = geeVar.d;
        xde xdeVar2 = geeVar.c;
        if (xdeVar2 != null && xdeVar != null) {
            xdeVar2.l();
            xdeVar.l();
        }
        geeVar.b = 0;
        int childCount = geeVar.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            geeVar.b = Math.max(geeVar.b, geeVar.e(i8).a.b.b.b);
        }
        geeVar.k(i, true);
        if (geeVar.e == 0) {
            i3 = xdeVar2.i(i);
            if (geeVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                xdeVar2.v.a = i3;
                xdeVar2.w.a = -i3;
                xdeVar2.q = false;
                xdeVar2.g();
            }
            geeVar.k(i, false);
            i4 = xdeVar.i(i2);
        } else {
            int i9 = xdeVar.i(i2);
            geeVar.k(i, false);
            i3 = xdeVar2.i(i);
            i4 = i9;
        }
        int max = Math.max(i4, geeVar.getSuggestedMinimumHeight());
        geeVar.setMeasuredDimension(i3, max);
        xdeVar2.v.a = i3;
        xdeVar2.w.a = -i3;
        xdeVar2.q = false;
        xdeVar2.g();
        xdeVar.v.a = max;
        xdeVar.w.a = -max;
        xdeVar.q = false;
        xdeVar.g();
        int[] g = xdeVar2.g();
        int[] g2 = xdeVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = geeVar.N;
        arrayList.clear();
        int i10 = g[g.length - 1];
        int childCount2 = geeVar.getChildCount();
        int i11 = 0;
        while (i11 < childCount2) {
            int i12 = i11;
            aee e = geeVar.e(i12);
            cee ceeVar = e.a;
            eee eeeVar = ceeVar.b;
            eee eeeVar2 = ceeVar.a;
            bee beeVar = eeeVar.b;
            bee beeVar2 = eeeVar2.b;
            int i13 = childCount2;
            int i14 = g[beeVar.a];
            int i15 = g2[beeVar2.a];
            int i16 = g[beeVar.b] - i14;
            int i17 = g2[beeVar2.b] - i15;
            int i18 = e.k;
            xde xdeVar3 = xdeVar;
            int i19 = e.l;
            tde a = eeeVar.a(true);
            tde a2 = eeeVar2.a(false);
            wa7 f = xdeVar2.f();
            yde ydeVar = (yde) ((Object[]) f.d)[((int[]) f.b)[i12]];
            wa7 f2 = xdeVar3.f();
            xde xdeVar4 = xdeVar2;
            yde ydeVar2 = (yde) ((Object[]) f2.d)[((int[]) f2.b)[i12]];
            int b = a.b(e, i16 - ydeVar.d(true));
            int b2 = a2.b(e, i17 - ydeVar2.d(true));
            int f3 = geeVar.f(e, true, true);
            int f4 = geeVar.f(e, false, true);
            int f5 = geeVar.f(e, true, false);
            int i20 = f3 + f5;
            int f6 = f4 + geeVar.f(e, false, false);
            int a3 = ydeVar.a(geeVar, e, a, i18 + i20, true);
            geeVar = this;
            int a4 = ydeVar2.a(geeVar, e, a2, i19 + f6, false);
            int c = a.c(i18, i16 - i20);
            int c2 = a2.c(i19, i17 - f6);
            int i21 = i14 + b + a3;
            if (!geeVar.M) {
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
                    bee beeVar3 = e.a.a.b;
                    if (beeVar3.b - beeVar3.a <= 1) {
                        ArrayList arrayList2 = geeVar.O;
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
            xdeVar = xdeVar3;
            childCount2 = i13;
            xdeVar2 = xdeVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            aee aeeVar = (aee) arrayList.get(i26);
            int i27 = aeeVar.l;
            int i28 = aeeVar.d;
            int i29 = i27 - aeeVar.m;
            ArrayList arrayList3 = geeVar.U;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                aee aeeVar2 = (aee) arrayList3.get(i30);
                if (aeeVar.a.a.b.a != aeeVar2.a.a.b.a) {
                    break;
                }
                int i31 = aeeVar.m;
                int i32 = aeeVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = aeeVar2.l - i32;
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
                    aee aeeVar3 = (aee) arrayList3.get(i34);
                    if (aeeVar.a.a.b.a != aeeVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = aeeVar.m;
                    int i36 = aeeVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = aeeVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                aeeVar.l = aeeVar.m;
                aeeVar.g();
                max -= i29;
                int i38 = aeeVar.a.a.b.a;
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
                    aee aeeVar4 = (aee) arrayList3.get(i41);
                    if (aeeVar == aeeVar4) {
                        i5 = i41;
                    } else {
                        int i42 = aeeVar.a.a.b.a;
                        int i43 = aeeVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (aeeVar4.m != aeeVar4.l) {
                                arrayList.remove(aeeVar4);
                                if (aeeVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = aeeVar4.l - i29;
                            aeeVar4.l = i44;
                            i5 = i41;
                            aeeVar4.d(aeeVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                aeeVar4.q -= i29;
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
        int childCount3 = geeVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            aee e2 = geeVar.e(i45);
            geeVar.T.i(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        geeVar.H = i10;
        geeVar.I = max;
        geeVar.J = copyOf;
        geeVar.setMeasuredDimension(i10, max);
    }

    @Override
    public final void requestLayout() {
        xde xdeVar;
        super.requestLayout();
        xde xdeVar2 = this.c;
        if (xdeVar2 != null && (xdeVar = this.d) != null) {
            xdeVar2.l();
            xdeVar.l();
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
        xde xdeVar = this.c;
        xdeVar.u = z;
        xdeVar.k();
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
            aee e = e(i4);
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
                aee e2 = e(i9);
                zde zdeVar = e2.b;
                if (zdeVar != null) {
                    i2 = zdeVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    bee beeVar = e2.a.a.b;
                    int max = Math.max(0, beeVar.a);
                    int min = Math.min(i6, beeVar.b);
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
                aee e3 = e(i16);
                bee beeVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, beeVar2.a));
                int max4 = Math.max(max3, Math.min(i6, beeVar2.b));
                int i17 = iArr4[max3];
                int i18 = iArr4[max4];
                e3.q = i17;
                e3.l = Math.max(0, i18 - i17);
                if (e3.c != null) {
                    e3.g();
                }
                this.T.i(e3.b, e3.c());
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
        xde xdeVar = this.d;
        xdeVar.u = z;
        xdeVar.k();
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
