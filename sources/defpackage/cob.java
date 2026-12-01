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
public final class cob extends View {
    public static final onb U = new onb((byte) 0);
    public static final onb V = new onb((byte) 1);
    public static final onb W = new onb((byte) 3);
    public static final onb a0 = new onb((byte) 4);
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
    public final bob Q;
    public final ArrayList R;
    public boolean S;
    public final aob T;
    public final erb a;
    public int b;
    public final snb c;
    public final snb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public cob(Context context, bob bobVar, erb erbVar) {
        super(context);
        this.c = new snb(this, true);
        this.d = new snb(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = gl.M(8.0f);
        this.s = gl.M(9.0f);
        this.w = gl.M(12.0f);
        this.y = true;
        this.G = new int[0];
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.M = new Path();
        this.N = new Path();
        this.O = new RectF();
        this.P = new float[8];
        this.R = new ArrayList();
        this.a = erbVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = bobVar;
        aob aobVar = new aob(this, this);
        this.T = aobVar;
        lmc.l(this, aobVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(xnb xnbVar, int i, int i2, int i3, int i4) {
        wnb wnbVar = new wnb(i, i2 + i);
        znb znbVar = xnbVar.a;
        xnbVar.a = new znb(znbVar.a, wnbVar, znbVar.c, znbVar.d);
        wnb wnbVar2 = new wnb(i3, i4 + i3);
        znb znbVar2 = xnbVar.b;
        xnbVar.b = new znb(znbVar2.a, wnbVar2, znbVar2.c, znbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        vnb vnbVar = new vnb(this, arrayList.size());
        xnb xnbVar = new xnb();
        wnb wnbVar = new wnb(i2, i4 + i2);
        onb onbVar = a0;
        xnbVar.a = new znb(false, wnbVar, onbVar, 0.0f);
        xnbVar.b = new znb(false, new wnb(i, i3 + i), onbVar, 0.0f);
        vnbVar.a = xnbVar;
        vnbVar.j = i2;
        arrayList.add(vnbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        vnb vnbVar = new vnb(this, arrayList.size());
        vnbVar.c = pagetablecell;
        xnb xnbVar = new xnb();
        int i5 = pagetablecell.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        wnb wnbVar = new wnb(i2, i5 + i2);
        onb onbVar = a0;
        xnbVar.a = new znb(false, wnbVar, onbVar, 0.0f);
        xnbVar.b = new znb(false, new wnb(i, i3 + i), onbVar, 1.0f);
        vnbVar.a = xnbVar;
        vnbVar.j = i2;
        arrayList.add(vnbVar);
        if (pagetablecell.rowspan > 1) {
            this.L.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        snb snbVar;
        znb znbVar;
        znb znbVar2;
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
                snbVar = this.c;
            } else {
                snbVar = this.d;
            }
            int i3 = snbVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    xnb xnbVar = e(i6).a;
                    if (z) {
                        znbVar = xnbVar.a;
                    } else {
                        znbVar = xnbVar.b;
                    }
                    wnb wnbVar = znbVar.b;
                    boolean z2 = znbVar.a;
                    int a = wnbVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = wnbVar.a;
                        }
                        if (z) {
                            znbVar2 = xnbVar.b;
                        } else {
                            znbVar2 = xnbVar.a;
                        }
                        wnb wnbVar2 = znbVar2.b;
                        int a2 = wnbVar2.a();
                        int i7 = wnbVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (wnbVar2.a() <= 1024) {
                                boolean z3 = znbVar2.a;
                                int a3 = wnbVar2.a();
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
                                    l(xnbVar, i4, a, i5, a3);
                                } else {
                                    l(xnbVar, i5, a3, i4, a);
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
        aob aobVar = this.T;
        if (aobVar != null && aobVar.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final vnb e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.R;
            if (i < arrayList.size()) {
                return (vnb) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(vnb vnbVar, boolean z, boolean z2) {
        snb snbVar;
        int[] iArr;
        znb znbVar;
        int i;
        if (this.h == 1) {
            return g(vnbVar, z, z2);
        }
        if (z) {
            snbVar = this.c;
        } else {
            snbVar = this.d;
        }
        if (z2) {
            if (snbVar.j == null) {
                snbVar.j = new int[snbVar.e() + 1];
            }
            if (!snbVar.k) {
                snbVar.b(true);
                snbVar.k = true;
            }
            iArr = snbVar.j;
        } else {
            if (snbVar.l == null) {
                snbVar.l = new int[snbVar.e() + 1];
            }
            if (!snbVar.m) {
                snbVar.b(false);
                snbVar.m = true;
            }
            iArr = snbVar.l;
        }
        xnb xnbVar = vnbVar.a;
        if (z) {
            znbVar = xnbVar.b;
        } else {
            znbVar = xnbVar.a;
        }
        wnb wnbVar = znbVar.b;
        if (z2) {
            i = wnbVar.a;
        } else {
            i = wnbVar.b;
        }
        return iArr[i];
    }

    public final int g(vnb vnbVar, boolean z, boolean z2) {
        int i;
        znb znbVar;
        snb snbVar;
        boolean z3;
        xnb xnbVar = vnbVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) xnbVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) xnbVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) xnbVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) xnbVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                znbVar = xnbVar.b;
                snbVar = this.c;
            } else {
                znbVar = xnbVar.a;
                snbVar = this.d;
            }
            wnb wnbVar = znbVar.b;
            if (z && this.J) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            snbVar.e();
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
        snb snbVar = this.c;
        snbVar.k();
        snb snbVar2 = this.d;
        snbVar2.k();
        if (snbVar != null && snbVar2 != null) {
            snbVar.l();
            snbVar2.l();
        }
    }

    public final void j(vnb vnbVar, int i, int i2, boolean z) {
        vnbVar.d(f(vnbVar, true, false) + f(vnbVar, true, true) + i, f(vnbVar, false, false) + f(vnbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        znb znbVar;
        snb snbVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        mnb mnbVar;
        bob bobVar = this.Q;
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
            mnb[] mnbVarArr = new mnb[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                vnb e = e(i9);
                xnb xnbVar = e.a;
                wnb wnbVar = xnbVar.b.b;
                e.e(bobVar.c(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) xnbVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) xnbVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) xnbVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = wnbVar.a;
                        int a = wnbVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) xnbVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        mnbVar = obj;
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
                        mnbVar = n5f.b(charSequence, textPaint, wnbVar.a, wnbVar.a(), i8, max, e.e);
                    }
                    mnbVarArr[i9] = mnbVar;
                    arrayList.add(mnbVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = n5f.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                vnb e2 = e(i12);
                mnb mnbVar2 = mnbVarArr[i12];
                if (mnbVar2 != null) {
                    xnb xnbVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = mnbVar2.e;
                        ((ViewGroup.MarginLayoutParams) xnbVar2).width = i6;
                    } else {
                        wnb wnbVar2 = xnbVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, wnbVar2.a); max3 < Math.min(this.b, wnbVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(bobVar.c(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) xnbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) xnbVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) xnbVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            vnb e3 = e(i14);
            xnb xnbVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(bobVar.c(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) xnbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) xnbVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) xnbVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) xnbVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) xnbVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) xnbVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    znbVar = xnbVar3.b;
                } else {
                    znbVar = xnbVar3.a;
                }
                znb znbVar2 = znb.e;
                if (znbVar.a(z2) == a0) {
                    wnb wnbVar3 = znbVar.b;
                    if (z2) {
                        snbVar = this.c;
                    } else {
                        snbVar = this.d;
                    }
                    int[] g = snbVar.g();
                    int f = (g[wnbVar3.b] - g[wnbVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        unb unbVar = e3.b;
                        if (unbVar != null) {
                            i2 = unbVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int max5 = Math.max(1, Math.round(f / i2));
                            ((ViewGroup.MarginLayoutParams) xnbVar3).height = max5;
                            e3.m = max5;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) xnbVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) xnbVar3).width, f, false);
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
        cob cobVar = this;
        cobVar.d();
        snb snbVar = cobVar.d;
        snb snbVar2 = cobVar.c;
        if (snbVar2 != null && snbVar != null) {
            snbVar2.l();
            snbVar.l();
        }
        cobVar.b = 0;
        int childCount = cobVar.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            cobVar.b = Math.max(cobVar.b, cobVar.e(i7).a.b.b.b);
        }
        cobVar.k(i, true);
        if (cobVar.e == 0) {
            i3 = snbVar2.i(i);
            if (cobVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                snbVar2.v.a = i3;
                snbVar2.w.a = -i3;
                snbVar2.q = false;
                snbVar2.g();
            }
            cobVar.k(i, false);
            i4 = snbVar.i(i2);
        } else {
            int i8 = snbVar.i(i2);
            cobVar.k(i, false);
            i3 = snbVar2.i(i);
            i4 = i8;
        }
        int max = Math.max(i4, cobVar.getSuggestedMinimumHeight());
        cobVar.setMeasuredDimension(i3, max);
        snbVar2.v.a = i3;
        snbVar2.w.a = -i3;
        snbVar2.q = false;
        snbVar2.g();
        snbVar.v.a = max;
        snbVar.w.a = -max;
        snbVar.q = false;
        snbVar.g();
        int[] g = snbVar2.g();
        int[] g2 = snbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = cobVar.K;
        arrayList.clear();
        int i9 = g[g.length - 1];
        int childCount2 = cobVar.getChildCount();
        int i10 = 0;
        while (i10 < childCount2) {
            int i11 = i10;
            vnb e = cobVar.e(i11);
            xnb xnbVar = e.a;
            znb znbVar = xnbVar.b;
            znb znbVar2 = xnbVar.a;
            wnb wnbVar = znbVar.b;
            wnb wnbVar2 = znbVar2.b;
            int i12 = childCount2;
            int i13 = g[wnbVar.a];
            int i14 = g2[wnbVar2.a];
            int i15 = g[wnbVar.b] - i13;
            int i16 = g2[wnbVar2.b] - i14;
            int i17 = e.k;
            snb snbVar3 = snbVar;
            int i18 = e.l;
            onb a = znbVar.a(true);
            onb a2 = znbVar2.a(false);
            gs9 f2 = snbVar2.f();
            tnb tnbVar = (tnb) ((Object[]) f2.d)[((int[]) f2.b)[i11]];
            gs9 f3 = snbVar3.f();
            snb snbVar4 = snbVar2;
            tnb tnbVar2 = (tnb) ((Object[]) f3.d)[((int[]) f3.b)[i11]];
            int b = a.b(e, i15 - tnbVar.d(true));
            int b2 = a2.b(e, i16 - tnbVar2.d(true));
            int f4 = cobVar.f(e, true, true);
            int f5 = cobVar.f(e, false, true);
            int f6 = cobVar.f(e, true, false);
            int i19 = f4 + f6;
            int f7 = f5 + cobVar.f(e, false, false);
            int a3 = tnbVar.a(cobVar, e, a, i17 + i19, true);
            cobVar = this;
            int a4 = tnbVar2.a(cobVar, e, a2, i18 + f7, false);
            int c = a.c(i17, i15 - i19);
            int c2 = a2.c(i18, i16 - f7);
            int i20 = i13 + b + a3;
            if (!cobVar.J) {
                f = f4 + i20;
            } else {
                f = of4.f(i9, c, f6, i20);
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
                    wnb wnbVar3 = e.a.a.b;
                    if (wnbVar3.b - wnbVar3.a <= 1) {
                        ArrayList arrayList2 = cobVar.L;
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
            snbVar = snbVar3;
            childCount2 = i12;
            snbVar2 = snbVar4;
        }
        int size2 = arrayList.size();
        int i25 = 0;
        while (i25 < size2) {
            vnb vnbVar = (vnb) arrayList.get(i25);
            int i26 = vnbVar.l;
            int i27 = vnbVar.d;
            int i28 = i26 - vnbVar.m;
            ArrayList arrayList3 = cobVar.R;
            int size3 = arrayList3.size();
            for (int i29 = i27 + 1; i29 < size3; i29++) {
                vnb vnbVar2 = (vnb) arrayList3.get(i29);
                if (vnbVar.a.a.b.a != vnbVar2.a.a.b.a) {
                    break;
                }
                int i30 = vnbVar.m;
                int i31 = vnbVar2.m;
                if (i30 < i31) {
                    z = true;
                    break;
                }
                int i32 = vnbVar2.l - i31;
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
                    vnb vnbVar3 = (vnb) arrayList3.get(i33);
                    if (vnbVar.a.a.b.a != vnbVar3.a.a.b.a) {
                        break;
                    }
                    int i34 = vnbVar.m;
                    int i35 = vnbVar3.m;
                    if (i34 < i35) {
                        z = true;
                        break;
                    }
                    int i36 = vnbVar3.l - i35;
                    if (i36 > 0) {
                        i28 = Math.min(i28, i36);
                    }
                    i33--;
                }
            }
            if (!z) {
                vnbVar.l = vnbVar.m;
                vnbVar.g();
                max -= i28;
                int i37 = vnbVar.a.a.b.a;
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
                    vnb vnbVar4 = (vnb) arrayList3.get(i40);
                    if (vnbVar == vnbVar4) {
                        i5 = i40;
                    } else {
                        int i41 = vnbVar.a.a.b.a;
                        int i42 = vnbVar4.a.a.b.a;
                        if (i41 == i42) {
                            if (vnbVar4.m != vnbVar4.l) {
                                arrayList.remove(vnbVar4);
                                if (vnbVar4.d < i27) {
                                    i39--;
                                }
                                i38--;
                            }
                            int i43 = vnbVar4.l - i28;
                            vnbVar4.l = i43;
                            i5 = i40;
                            vnbVar4.d(vnbVar4.k, i43, true);
                        } else {
                            i5 = i40;
                            if (i41 < i42) {
                                vnbVar4.q -= i28;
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
        int childCount3 = cobVar.getChildCount();
        for (int i44 = 0; i44 < childCount3; i44++) {
            vnb e2 = cobVar.e(i44);
            cobVar.Q.j(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        cobVar.E = i9;
        cobVar.F = max;
        cobVar.G = copyOf;
        cobVar.setMeasuredDimension(i9, max);
    }

    @Override
    public final void requestLayout() {
        snb snbVar;
        super.requestLayout();
        snb snbVar2 = this.c;
        if (snbVar2 != null && (snbVar = this.d) != null) {
            snbVar2.l();
            snbVar.l();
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
        snb snbVar = this.c;
        snbVar.u = z;
        snbVar.k();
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
            vnb e = e(i4);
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
                vnb e2 = e(i9);
                unb unbVar = e2.b;
                if (unbVar != null) {
                    i2 = unbVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    wnb wnbVar = e2.a.a.b;
                    int max = Math.max(0, wnbVar.a);
                    int min = Math.min(i6, wnbVar.b);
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
                vnb e3 = e(i16);
                wnb wnbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, wnbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, wnbVar2.b));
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
        snb snbVar = this.d;
        snbVar.u = z;
        snbVar.k();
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
