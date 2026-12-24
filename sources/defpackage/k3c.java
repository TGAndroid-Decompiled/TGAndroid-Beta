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
public final class k3c extends View {
    public static final w2c a0 = new w2c((byte) 0);
    public static final w2c b0 = new w2c((byte) 1);
    public static final w2c c0 = new w2c((byte) 3);
    public static final w2c d0 = new w2c((byte) 4);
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
    public final j3c T;
    public final ArrayList U;
    public boolean V;
    public final i3c W;
    public final m6c a;
    public int b;
    public final a3c c;
    public final a3c d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public k3c(Context context, j3c j3cVar, m6c m6cVar) {
        super(context);
        this.c = new a3c(this, true);
        this.d = new a3c(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = cn.M(8.0f);
        this.s = cn.M(9.0f);
        this.w = cn.M(12.0f);
        this.y = true;
        this.J = new int[0];
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new Path();
        this.Q = new Path();
        this.R = new RectF();
        this.S = new float[8];
        this.U = new ArrayList();
        this.a = m6cVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.T = j3cVar;
        i3c i3cVar = new i3c(this, this);
        this.W = i3cVar;
        m4d.l(this, i3cVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(f3c f3cVar, int i, int i2, int i3, int i4) {
        e3c e3cVar = new e3c(i, i2 + i);
        h3c h3cVar = f3cVar.a;
        f3cVar.a = new h3c(h3cVar.a, e3cVar, h3cVar.c, h3cVar.d);
        e3c e3cVar2 = new e3c(i3, i4 + i3);
        h3c h3cVar2 = f3cVar.b;
        f3cVar.b = new h3c(h3cVar2.a, e3cVar2, h3cVar2.c, h3cVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.U;
        d3c d3cVar = new d3c(this, arrayList.size());
        f3c f3cVar = new f3c();
        e3c e3cVar = new e3c(i2, i4 + i2);
        w2c w2cVar = d0;
        f3cVar.a = new h3c(false, e3cVar, w2cVar, 0.0f);
        f3cVar.b = new h3c(false, new e3c(i, i3 + i), w2cVar, 0.0f);
        d3cVar.a = f3cVar;
        d3cVar.j = i2;
        arrayList.add(d3cVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.U;
        d3c d3cVar = new d3c(this, arrayList.size());
        d3cVar.c = pagetablecell;
        f3c f3cVar = new f3c();
        int i5 = pagetablecell.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        e3c e3cVar = new e3c(i2, i5 + i2);
        w2c w2cVar = d0;
        f3cVar.a = new h3c(false, e3cVar, w2cVar, 0.0f);
        f3cVar.b = new h3c(false, new e3c(i, i3 + i), w2cVar, 1.0f);
        d3cVar.a = f3cVar;
        d3cVar.j = i2;
        arrayList.add(d3cVar);
        if (pagetablecell.rowspan > 1) {
            this.O.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        a3c a3cVar;
        h3c h3cVar;
        h3c h3cVar2;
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
                a3cVar = this.c;
            } else {
                a3cVar = this.d;
            }
            int i3 = a3cVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    f3c f3cVar = e(i6).a;
                    if (z) {
                        h3cVar = f3cVar.a;
                    } else {
                        h3cVar = f3cVar.b;
                    }
                    e3c e3cVar = h3cVar.b;
                    boolean z2 = h3cVar.a;
                    int a = e3cVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = e3cVar.a;
                        }
                        if (z) {
                            h3cVar2 = f3cVar.b;
                        } else {
                            h3cVar2 = f3cVar.a;
                        }
                        e3c e3cVar2 = h3cVar2.b;
                        int a2 = e3cVar2.a();
                        int i7 = e3cVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (e3cVar2.a() <= 1024) {
                                boolean z3 = h3cVar2.a;
                                int a3 = e3cVar2.a();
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
                                    l(f3cVar, i4, a, i5, a3);
                                } else {
                                    l(f3cVar, i5, a3, i4, a);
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
        i3c i3cVar = this.W;
        if (i3cVar != null && i3cVar.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final d3c e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.U;
            if (i < arrayList.size()) {
                return (d3c) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(d3c d3cVar, boolean z, boolean z2) {
        a3c a3cVar;
        int[] iArr;
        h3c h3cVar;
        int i;
        if (this.h == 1) {
            return g(d3cVar, z, z2);
        }
        if (z) {
            a3cVar = this.c;
        } else {
            a3cVar = this.d;
        }
        if (z2) {
            if (a3cVar.j == null) {
                a3cVar.j = new int[a3cVar.e() + 1];
            }
            if (!a3cVar.k) {
                a3cVar.b(true);
                a3cVar.k = true;
            }
            iArr = a3cVar.j;
        } else {
            if (a3cVar.l == null) {
                a3cVar.l = new int[a3cVar.e() + 1];
            }
            if (!a3cVar.m) {
                a3cVar.b(false);
                a3cVar.m = true;
            }
            iArr = a3cVar.l;
        }
        f3c f3cVar = d3cVar.a;
        if (z) {
            h3cVar = f3cVar.b;
        } else {
            h3cVar = f3cVar.a;
        }
        e3c e3cVar = h3cVar.b;
        if (z2) {
            i = e3cVar.a;
        } else {
            i = e3cVar.b;
        }
        return iArr[i];
    }

    public final int g(d3c d3cVar, boolean z, boolean z2) {
        int i;
        h3c h3cVar;
        a3c a3cVar;
        boolean z3;
        f3c f3cVar = d3cVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) f3cVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) f3cVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) f3cVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) f3cVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                h3cVar = f3cVar.b;
                a3cVar = this.c;
            } else {
                h3cVar = f3cVar.a;
                a3cVar = this.d;
            }
            e3c e3cVar = h3cVar.b;
            if (z && this.M) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            a3cVar.e();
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
        a3c a3cVar = this.c;
        a3cVar.k();
        a3c a3cVar2 = this.d;
        a3cVar2.k();
        if (a3cVar != null && a3cVar2 != null) {
            a3cVar.l();
            a3cVar2.l();
        }
    }

    public final void j(d3c d3cVar, int i, int i2, boolean z) {
        d3cVar.d(f(d3cVar, true, false) + f(d3cVar, true, true) + i, f(d3cVar, false, false) + f(d3cVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        h3c h3cVar;
        a3c a3cVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        u2c u2cVar;
        j3c j3cVar = this.T;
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
            u2c[] u2cVarArr = new u2c[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                d3c e = e(i9);
                f3c f3cVar = e.a;
                e3c e3cVar = f3cVar.b.b;
                e.e(j3cVar.c(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) f3cVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) f3cVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) f3cVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = e3cVar.a;
                        int a = e3cVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) f3cVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        u2cVar = obj;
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
                        u2cVar = jof.b(charSequence, textPaint, e3cVar.a, e3cVar.a(), i8, max, e.e);
                    }
                    u2cVarArr[i9] = u2cVar;
                    arrayList.add(u2cVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = jof.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                d3c e2 = e(i12);
                u2c u2cVar2 = u2cVarArr[i12];
                if (u2cVar2 != null) {
                    f3c f3cVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = u2cVar2.e;
                        ((ViewGroup.MarginLayoutParams) f3cVar2).width = i6;
                    } else {
                        e3c e3cVar2 = f3cVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, e3cVar2.a); max3 < Math.min(this.b, e3cVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(j3cVar.c(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) f3cVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) f3cVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) f3cVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            d3c e3 = e(i14);
            f3c f3cVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(j3cVar.c(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) f3cVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) f3cVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) f3cVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) f3cVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) f3cVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) f3cVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    h3cVar = f3cVar3.b;
                } else {
                    h3cVar = f3cVar3.a;
                }
                h3c h3cVar2 = h3c.e;
                if (h3cVar.a(z2) == d0) {
                    e3c e3cVar3 = h3cVar.b;
                    if (z2) {
                        a3cVar = this.c;
                    } else {
                        a3cVar = this.d;
                    }
                    int[] g = a3cVar.g();
                    int f = (g[e3cVar3.b] - g[e3cVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        c3c c3cVar = e3.b;
                        if (c3cVar != null) {
                            i2 = c3cVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int e4 = dg9.e(f, i2, 1);
                            ((ViewGroup.MarginLayoutParams) f3cVar3).height = e4;
                            e3.m = e4;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) f3cVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) f3cVar3).width, f, false);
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
        k3c k3cVar = this;
        k3cVar.d();
        a3c a3cVar = k3cVar.d;
        a3c a3cVar2 = k3cVar.c;
        if (a3cVar2 != null && a3cVar != null) {
            a3cVar2.l();
            a3cVar.l();
        }
        k3cVar.b = 0;
        int childCount = k3cVar.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            k3cVar.b = Math.max(k3cVar.b, k3cVar.e(i8).a.b.b.b);
        }
        k3cVar.k(i, true);
        if (k3cVar.e == 0) {
            i3 = a3cVar2.i(i);
            if (k3cVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                a3cVar2.v.a = i3;
                a3cVar2.w.a = -i3;
                a3cVar2.q = false;
                a3cVar2.g();
            }
            k3cVar.k(i, false);
            i4 = a3cVar.i(i2);
        } else {
            int i9 = a3cVar.i(i2);
            k3cVar.k(i, false);
            i3 = a3cVar2.i(i);
            i4 = i9;
        }
        int max = Math.max(i4, k3cVar.getSuggestedMinimumHeight());
        k3cVar.setMeasuredDimension(i3, max);
        a3cVar2.v.a = i3;
        a3cVar2.w.a = -i3;
        a3cVar2.q = false;
        a3cVar2.g();
        a3cVar.v.a = max;
        a3cVar.w.a = -max;
        a3cVar.q = false;
        a3cVar.g();
        int[] g = a3cVar2.g();
        int[] g2 = a3cVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = k3cVar.N;
        arrayList.clear();
        int i10 = g[g.length - 1];
        int childCount2 = k3cVar.getChildCount();
        int i11 = 0;
        while (i11 < childCount2) {
            int i12 = i11;
            d3c e = k3cVar.e(i12);
            f3c f3cVar = e.a;
            h3c h3cVar = f3cVar.b;
            h3c h3cVar2 = f3cVar.a;
            e3c e3cVar = h3cVar.b;
            e3c e3cVar2 = h3cVar2.b;
            int i13 = childCount2;
            int i14 = g[e3cVar.a];
            int i15 = g2[e3cVar2.a];
            int i16 = g[e3cVar.b] - i14;
            int i17 = g2[e3cVar2.b] - i15;
            int i18 = e.k;
            a3c a3cVar3 = a3cVar;
            int i19 = e.l;
            w2c a = h3cVar.a(true);
            w2c a2 = h3cVar2.a(false);
            xh8 f = a3cVar2.f();
            b3c b3cVar = (b3c) ((Object[]) f.d)[((int[]) f.b)[i12]];
            xh8 f2 = a3cVar3.f();
            a3c a3cVar4 = a3cVar2;
            b3c b3cVar2 = (b3c) ((Object[]) f2.d)[((int[]) f2.b)[i12]];
            int b = a.b(e, i16 - b3cVar.d(true));
            int b2 = a2.b(e, i17 - b3cVar2.d(true));
            int f3 = k3cVar.f(e, true, true);
            int f4 = k3cVar.f(e, false, true);
            int f5 = k3cVar.f(e, true, false);
            int i20 = f3 + f5;
            int f6 = f4 + k3cVar.f(e, false, false);
            int a3 = b3cVar.a(k3cVar, e, a, i18 + i20, true);
            k3cVar = this;
            int a4 = b3cVar2.a(k3cVar, e, a2, i19 + f6, false);
            int c = a.c(i18, i16 - i20);
            int c2 = a2.c(i19, i17 - f6);
            int i21 = i14 + b + a3;
            if (!k3cVar.M) {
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
                    e3c e3cVar3 = e.a.a.b;
                    if (e3cVar3.b - e3cVar3.a <= 1) {
                        ArrayList arrayList2 = k3cVar.O;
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
            a3cVar = a3cVar3;
            childCount2 = i13;
            a3cVar2 = a3cVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            d3c d3cVar = (d3c) arrayList.get(i26);
            int i27 = d3cVar.l;
            int i28 = d3cVar.d;
            int i29 = i27 - d3cVar.m;
            ArrayList arrayList3 = k3cVar.U;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                d3c d3cVar2 = (d3c) arrayList3.get(i30);
                if (d3cVar.a.a.b.a != d3cVar2.a.a.b.a) {
                    break;
                }
                int i31 = d3cVar.m;
                int i32 = d3cVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = d3cVar2.l - i32;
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
                    d3c d3cVar3 = (d3c) arrayList3.get(i34);
                    if (d3cVar.a.a.b.a != d3cVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = d3cVar.m;
                    int i36 = d3cVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = d3cVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                d3cVar.l = d3cVar.m;
                d3cVar.g();
                max -= i29;
                int i38 = d3cVar.a.a.b.a;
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
                    d3c d3cVar4 = (d3c) arrayList3.get(i41);
                    if (d3cVar == d3cVar4) {
                        i5 = i41;
                    } else {
                        int i42 = d3cVar.a.a.b.a;
                        int i43 = d3cVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (d3cVar4.m != d3cVar4.l) {
                                arrayList.remove(d3cVar4);
                                if (d3cVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = d3cVar4.l - i29;
                            d3cVar4.l = i44;
                            i5 = i41;
                            d3cVar4.d(d3cVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                d3cVar4.q -= i29;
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
        int childCount3 = k3cVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            d3c e2 = k3cVar.e(i45);
            k3cVar.T.j(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        k3cVar.H = i10;
        k3cVar.I = max;
        k3cVar.J = copyOf;
        k3cVar.setMeasuredDimension(i10, max);
    }

    @Override
    public final void requestLayout() {
        a3c a3cVar;
        super.requestLayout();
        a3c a3cVar2 = this.c;
        if (a3cVar2 != null && (a3cVar = this.d) != null) {
            a3cVar2.l();
            a3cVar.l();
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
        a3c a3cVar = this.c;
        a3cVar.u = z;
        a3cVar.k();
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
            d3c e = e(i4);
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
                d3c e2 = e(i9);
                c3c c3cVar = e2.b;
                if (c3cVar != null) {
                    i2 = c3cVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    e3c e3cVar = e2.a.a.b;
                    int max = Math.max(0, e3cVar.a);
                    int min = Math.min(i6, e3cVar.b);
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
                d3c e3 = e(i16);
                e3c e3cVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, e3cVar2.a));
                int max4 = Math.max(max3, Math.min(i6, e3cVar2.b));
                int i17 = iArr4[max3];
                int i18 = iArr4[max4];
                e3.q = i17;
                e3.l = Math.max(0, i18 - i17);
                if (e3.c != null) {
                    e3.g();
                }
                this.T.j(e3.b, e3.c());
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
        a3c a3cVar = this.d;
        a3cVar.u = z;
        a3cVar.k();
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
