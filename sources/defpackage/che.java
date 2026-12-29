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
public final class che extends View {
    public static final pge a0 = new pge((byte) 0);
    public static final pge b0 = new pge((byte) 1);
    public static final pge c0 = new pge((byte) 3);
    public static final pge d0 = new pge((byte) 4);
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
    public final bhe T;
    public final ArrayList U;
    public boolean V;
    public final tz0 W;
    public final yje a;
    public int b;
    public final tge c;
    public final tge d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public che(Context context, bhe bheVar, yje yjeVar) {
        super(context);
        this.c = new tge(this, true);
        this.d = new tge(this, false);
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
        this.a = yjeVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.T = bheVar;
        tz0 tz0Var = new tz0(this, this);
        this.W = tz0Var;
        cif.l(this, tz0Var);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(yge ygeVar, int i, int i2, int i3, int i4) {
        xge xgeVar = new xge(i, i2 + i);
        ahe aheVar = ygeVar.a;
        ygeVar.a = new ahe(aheVar.a, xgeVar, aheVar.c, aheVar.d);
        xge xgeVar2 = new xge(i3, i4 + i3);
        ahe aheVar2 = ygeVar.b;
        ygeVar.b = new ahe(aheVar2.a, xgeVar2, aheVar2.c, aheVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.U;
        wge wgeVar = new wge(this, arrayList.size());
        yge ygeVar = new yge();
        xge xgeVar = new xge(i2, i4 + i2);
        pge pgeVar = d0;
        ygeVar.a = new ahe(false, xgeVar, pgeVar, 0.0f);
        ygeVar.b = new ahe(false, new xge(i, i3 + i), pgeVar, 0.0f);
        wgeVar.a = ygeVar;
        wgeVar.j = i2;
        arrayList.add(wgeVar);
        i();
    }

    public final void c(ikc ikcVar, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.U;
        wge wgeVar = new wge(this, arrayList.size());
        wgeVar.c = ikcVar;
        yge ygeVar = new yge();
        int i5 = ikcVar.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        xge xgeVar = new xge(i2, i5 + i2);
        pge pgeVar = d0;
        ygeVar.a = new ahe(false, xgeVar, pgeVar, 0.0f);
        ygeVar.b = new ahe(false, new xge(i, i3 + i), pgeVar, 1.0f);
        wgeVar.a = ygeVar;
        wgeVar.j = i2;
        arrayList.add(wgeVar);
        if (ikcVar.rowspan > 1) {
            this.O.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        tge tgeVar;
        ahe aheVar;
        ahe aheVar2;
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
                tgeVar = this.c;
            } else {
                tgeVar = this.d;
            }
            int i3 = tgeVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    yge ygeVar = e(i6).a;
                    if (z) {
                        aheVar = ygeVar.a;
                    } else {
                        aheVar = ygeVar.b;
                    }
                    xge xgeVar = aheVar.b;
                    boolean z2 = aheVar.a;
                    int a = xgeVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = xgeVar.a;
                        }
                        if (z) {
                            aheVar2 = ygeVar.b;
                        } else {
                            aheVar2 = ygeVar.a;
                        }
                        xge xgeVar2 = aheVar2.b;
                        int a2 = xgeVar2.a();
                        int i7 = xgeVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (xgeVar2.a() <= 1024) {
                                boolean z3 = aheVar2.a;
                                int a3 = xgeVar2.a();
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
                                    l(ygeVar, i4, a, i5, a3);
                                } else {
                                    l(ygeVar, i5, a3, i4, a);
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

    public final wge e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.U;
            if (i < arrayList.size()) {
                return (wge) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(wge wgeVar, boolean z, boolean z2) {
        tge tgeVar;
        int[] iArr;
        ahe aheVar;
        int i;
        if (this.h == 1) {
            return g(wgeVar, z, z2);
        }
        if (z) {
            tgeVar = this.c;
        } else {
            tgeVar = this.d;
        }
        if (z2) {
            if (tgeVar.j == null) {
                tgeVar.j = new int[tgeVar.e() + 1];
            }
            if (!tgeVar.k) {
                tgeVar.b(true);
                tgeVar.k = true;
            }
            iArr = tgeVar.j;
        } else {
            if (tgeVar.l == null) {
                tgeVar.l = new int[tgeVar.e() + 1];
            }
            if (!tgeVar.m) {
                tgeVar.b(false);
                tgeVar.m = true;
            }
            iArr = tgeVar.l;
        }
        yge ygeVar = wgeVar.a;
        if (z) {
            aheVar = ygeVar.b;
        } else {
            aheVar = ygeVar.a;
        }
        xge xgeVar = aheVar.b;
        if (z2) {
            i = xgeVar.a;
        } else {
            i = xgeVar.b;
        }
        return iArr[i];
    }

    public final int g(wge wgeVar, boolean z, boolean z2) {
        int i;
        ahe aheVar;
        tge tgeVar;
        boolean z3;
        yge ygeVar = wgeVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) ygeVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) ygeVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) ygeVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) ygeVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                aheVar = ygeVar.b;
                tgeVar = this.c;
            } else {
                aheVar = ygeVar.a;
                tgeVar = this.d;
            }
            xge xgeVar = aheVar.b;
            if (z && this.M) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            tgeVar.e();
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
        tge tgeVar = this.c;
        tgeVar.k();
        tge tgeVar2 = this.d;
        tgeVar2.k();
        if (tgeVar != null && tgeVar2 != null) {
            tgeVar.l();
            tgeVar2.l();
        }
    }

    public final void j(wge wgeVar, int i, int i2, boolean z) {
        wgeVar.d(f(wgeVar, true, false) + f(wgeVar, true, true) + i, f(wgeVar, false, false) + f(wgeVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        ahe aheVar;
        tge tgeVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        nge ngeVar;
        bhe bheVar = this.T;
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
            nge[] ngeVarArr = new nge[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                wge e = e(i9);
                yge ygeVar = e.a;
                xge xgeVar = ygeVar.b.b;
                e.e(bheVar.k(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) ygeVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) ygeVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) ygeVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = xgeVar.a;
                        int a = xgeVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) ygeVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        ngeVar = obj;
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
                        ngeVar = i3i.b(charSequence, textPaint, xgeVar.a, xgeVar.a(), i8, max, e.e);
                    }
                    ngeVarArr[i9] = ngeVar;
                    arrayList.add(ngeVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = i3i.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                wge e2 = e(i12);
                nge ngeVar2 = ngeVarArr[i12];
                if (ngeVar2 != null) {
                    yge ygeVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = ngeVar2.e;
                        ((ViewGroup.MarginLayoutParams) ygeVar2).width = i6;
                    } else {
                        xge xgeVar2 = ygeVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, xgeVar2.a); max3 < Math.min(this.b, xgeVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(bheVar.k(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) ygeVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) ygeVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) ygeVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            wge e3 = e(i14);
            yge ygeVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(bheVar.k(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) ygeVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) ygeVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) ygeVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) ygeVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) ygeVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) ygeVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    aheVar = ygeVar3.b;
                } else {
                    aheVar = ygeVar3.a;
                }
                ahe aheVar2 = ahe.e;
                if (aheVar.a(z2) == d0) {
                    xge xgeVar3 = aheVar.b;
                    if (z2) {
                        tgeVar = this.c;
                    } else {
                        tgeVar = this.d;
                    }
                    int[] g = tgeVar.g();
                    int f = (g[xgeVar3.b] - g[xgeVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        vge vgeVar = e3.b;
                        if (vgeVar != null) {
                            i2 = vgeVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int e4 = y69.e(f, i2, 1);
                            ((ViewGroup.MarginLayoutParams) ygeVar3).height = e4;
                            e3.m = e4;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) ygeVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) ygeVar3).width, f, false);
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
        che cheVar = this;
        cheVar.d();
        tge tgeVar = cheVar.d;
        tge tgeVar2 = cheVar.c;
        if (tgeVar2 != null && tgeVar != null) {
            tgeVar2.l();
            tgeVar.l();
        }
        cheVar.b = 0;
        int childCount = cheVar.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            cheVar.b = Math.max(cheVar.b, cheVar.e(i8).a.b.b.b);
        }
        cheVar.k(i, true);
        if (cheVar.e == 0) {
            i3 = tgeVar2.i(i);
            if (cheVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                tgeVar2.v.a = i3;
                tgeVar2.w.a = -i3;
                tgeVar2.q = false;
                tgeVar2.g();
            }
            cheVar.k(i, false);
            i4 = tgeVar.i(i2);
        } else {
            int i9 = tgeVar.i(i2);
            cheVar.k(i, false);
            i3 = tgeVar2.i(i);
            i4 = i9;
        }
        int max = Math.max(i4, cheVar.getSuggestedMinimumHeight());
        cheVar.setMeasuredDimension(i3, max);
        tgeVar2.v.a = i3;
        tgeVar2.w.a = -i3;
        tgeVar2.q = false;
        tgeVar2.g();
        tgeVar.v.a = max;
        tgeVar.w.a = -max;
        tgeVar.q = false;
        tgeVar.g();
        int[] g = tgeVar2.g();
        int[] g2 = tgeVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = cheVar.N;
        arrayList.clear();
        int i10 = g[g.length - 1];
        int childCount2 = cheVar.getChildCount();
        int i11 = 0;
        while (i11 < childCount2) {
            int i12 = i11;
            wge e = cheVar.e(i12);
            yge ygeVar = e.a;
            ahe aheVar = ygeVar.b;
            ahe aheVar2 = ygeVar.a;
            xge xgeVar = aheVar.b;
            xge xgeVar2 = aheVar2.b;
            int i13 = childCount2;
            int i14 = g[xgeVar.a];
            int i15 = g2[xgeVar2.a];
            int i16 = g[xgeVar.b] - i14;
            int i17 = g2[xgeVar2.b] - i15;
            int i18 = e.k;
            tge tgeVar3 = tgeVar;
            int i19 = e.l;
            pge a = aheVar.a(true);
            pge a2 = aheVar2.a(false);
            cc7 f = tgeVar2.f();
            uge ugeVar = (uge) ((Object[]) f.d)[((int[]) f.b)[i12]];
            cc7 f2 = tgeVar3.f();
            tge tgeVar4 = tgeVar2;
            uge ugeVar2 = (uge) ((Object[]) f2.d)[((int[]) f2.b)[i12]];
            int b = a.b(e, i16 - ugeVar.d(true));
            int b2 = a2.b(e, i17 - ugeVar2.d(true));
            int f3 = cheVar.f(e, true, true);
            int f4 = cheVar.f(e, false, true);
            int f5 = cheVar.f(e, true, false);
            int i20 = f3 + f5;
            int f6 = f4 + cheVar.f(e, false, false);
            int a3 = ugeVar.a(cheVar, e, a, i18 + i20, true);
            cheVar = this;
            int a4 = ugeVar2.a(cheVar, e, a2, i19 + f6, false);
            int c = a.c(i18, i16 - i20);
            int c2 = a2.c(i19, i17 - f6);
            int i21 = i14 + b + a3;
            if (!cheVar.M) {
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
                    xge xgeVar3 = e.a.a.b;
                    if (xgeVar3.b - xgeVar3.a <= 1) {
                        ArrayList arrayList2 = cheVar.O;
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
            tgeVar = tgeVar3;
            childCount2 = i13;
            tgeVar2 = tgeVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            wge wgeVar = (wge) arrayList.get(i26);
            int i27 = wgeVar.l;
            int i28 = wgeVar.d;
            int i29 = i27 - wgeVar.m;
            ArrayList arrayList3 = cheVar.U;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                wge wgeVar2 = (wge) arrayList3.get(i30);
                if (wgeVar.a.a.b.a != wgeVar2.a.a.b.a) {
                    break;
                }
                int i31 = wgeVar.m;
                int i32 = wgeVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = wgeVar2.l - i32;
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
                    wge wgeVar3 = (wge) arrayList3.get(i34);
                    if (wgeVar.a.a.b.a != wgeVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = wgeVar.m;
                    int i36 = wgeVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = wgeVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                wgeVar.l = wgeVar.m;
                wgeVar.g();
                max -= i29;
                int i38 = wgeVar.a.a.b.a;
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
                    wge wgeVar4 = (wge) arrayList3.get(i41);
                    if (wgeVar == wgeVar4) {
                        i5 = i41;
                    } else {
                        int i42 = wgeVar.a.a.b.a;
                        int i43 = wgeVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (wgeVar4.m != wgeVar4.l) {
                                arrayList.remove(wgeVar4);
                                if (wgeVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = wgeVar4.l - i29;
                            wgeVar4.l = i44;
                            i5 = i41;
                            wgeVar4.d(wgeVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                wgeVar4.q -= i29;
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
        int childCount3 = cheVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            wge e2 = cheVar.e(i45);
            cheVar.T.i(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        cheVar.H = i10;
        cheVar.I = max;
        cheVar.J = copyOf;
        cheVar.setMeasuredDimension(i10, max);
    }

    @Override
    public final void requestLayout() {
        tge tgeVar;
        super.requestLayout();
        tge tgeVar2 = this.c;
        if (tgeVar2 != null && (tgeVar = this.d) != null) {
            tgeVar2.l();
            tgeVar.l();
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
        tge tgeVar = this.c;
        tgeVar.u = z;
        tgeVar.k();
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
            wge e = e(i4);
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
                wge e2 = e(i9);
                vge vgeVar = e2.b;
                if (vgeVar != null) {
                    i2 = vgeVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    xge xgeVar = e2.a.a.b;
                    int max = Math.max(0, xgeVar.a);
                    int min = Math.min(i6, xgeVar.b);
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
                wge e3 = e(i16);
                xge xgeVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, xgeVar2.a));
                int max4 = Math.max(max3, Math.min(i6, xgeVar2.b));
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
        tge tgeVar = this.d;
        tgeVar.u = z;
        tgeVar.k();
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
