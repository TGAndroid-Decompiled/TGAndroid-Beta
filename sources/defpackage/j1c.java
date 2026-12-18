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
public final class j1c extends View {
    public static final v0c a0 = new v0c((byte) 0);
    public static final v0c b0 = new v0c((byte) 1);
    public static final v0c c0 = new v0c((byte) 3);
    public static final v0c d0 = new v0c((byte) 4);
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
    public final i1c T;
    public final ArrayList U;
    public boolean V;
    public final h1c W;
    public final k4c a;
    public int b;
    public final z0c c;
    public final z0c d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public j1c(Context context, i1c i1cVar, k4c k4cVar) {
        super(context);
        this.c = new z0c(this, true);
        this.d = new z0c(this, false);
        this.e = 0;
        this.f = false;
        this.h = 1;
        this.n = 0;
        this.r = cm.M(8.0f);
        this.s = cm.M(9.0f);
        this.w = cm.M(12.0f);
        this.y = true;
        this.J = new int[0];
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new Path();
        this.Q = new Path();
        this.R = new RectF();
        this.S = new float[8];
        this.U = new ArrayList();
        this.a = k4cVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.T = i1cVar;
        h1c h1cVar = new h1c(this, this);
        this.W = h1cVar;
        c2d.l(this, h1cVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(e1c e1cVar, int i, int i2, int i3, int i4) {
        d1c d1cVar = new d1c(i, i2 + i);
        g1c g1cVar = e1cVar.a;
        e1cVar.a = new g1c(g1cVar.a, d1cVar, g1cVar.c, g1cVar.d);
        d1c d1cVar2 = new d1c(i3, i4 + i3);
        g1c g1cVar2 = e1cVar.b;
        e1cVar.b = new g1c(g1cVar2.a, d1cVar2, g1cVar2.c, g1cVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.U;
        c1c c1cVar = new c1c(this, arrayList.size());
        e1c e1cVar = new e1c();
        d1c d1cVar = new d1c(i2, i4 + i2);
        v0c v0cVar = d0;
        e1cVar.a = new g1c(false, d1cVar, v0cVar, 0.0f);
        e1cVar.b = new g1c(false, new d1c(i, i3 + i), v0cVar, 0.0f);
        c1cVar.a = e1cVar;
        c1cVar.j = i2;
        arrayList.add(c1cVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.U;
        c1c c1cVar = new c1c(this, arrayList.size());
        c1cVar.c = pagetablecell;
        e1c e1cVar = new e1c();
        int i5 = pagetablecell.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        d1c d1cVar = new d1c(i2, i5 + i2);
        v0c v0cVar = d0;
        e1cVar.a = new g1c(false, d1cVar, v0cVar, 0.0f);
        e1cVar.b = new g1c(false, new d1c(i, i3 + i), v0cVar, 1.0f);
        c1cVar.a = e1cVar;
        c1cVar.j = i2;
        arrayList.add(c1cVar);
        if (pagetablecell.rowspan > 1) {
            this.O.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        z0c z0cVar;
        g1c g1cVar;
        g1c g1cVar2;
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
                z0cVar = this.c;
            } else {
                z0cVar = this.d;
            }
            int i3 = z0cVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    e1c e1cVar = e(i6).a;
                    if (z) {
                        g1cVar = e1cVar.a;
                    } else {
                        g1cVar = e1cVar.b;
                    }
                    d1c d1cVar = g1cVar.b;
                    boolean z2 = g1cVar.a;
                    int a = d1cVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = d1cVar.a;
                        }
                        if (z) {
                            g1cVar2 = e1cVar.b;
                        } else {
                            g1cVar2 = e1cVar.a;
                        }
                        d1c d1cVar2 = g1cVar2.b;
                        int a2 = d1cVar2.a();
                        int i7 = d1cVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (d1cVar2.a() <= 1024) {
                                boolean z3 = g1cVar2.a;
                                int a3 = d1cVar2.a();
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
                                    l(e1cVar, i4, a, i5, a3);
                                } else {
                                    l(e1cVar, i5, a3, i4, a);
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
        h1c h1cVar = this.W;
        if (h1cVar != null && h1cVar.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final c1c e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.U;
            if (i < arrayList.size()) {
                return (c1c) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(c1c c1cVar, boolean z, boolean z2) {
        z0c z0cVar;
        int[] iArr;
        g1c g1cVar;
        int i;
        if (this.h == 1) {
            return g(c1cVar, z, z2);
        }
        if (z) {
            z0cVar = this.c;
        } else {
            z0cVar = this.d;
        }
        if (z2) {
            if (z0cVar.j == null) {
                z0cVar.j = new int[z0cVar.e() + 1];
            }
            if (!z0cVar.k) {
                z0cVar.b(true);
                z0cVar.k = true;
            }
            iArr = z0cVar.j;
        } else {
            if (z0cVar.l == null) {
                z0cVar.l = new int[z0cVar.e() + 1];
            }
            if (!z0cVar.m) {
                z0cVar.b(false);
                z0cVar.m = true;
            }
            iArr = z0cVar.l;
        }
        e1c e1cVar = c1cVar.a;
        if (z) {
            g1cVar = e1cVar.b;
        } else {
            g1cVar = e1cVar.a;
        }
        d1c d1cVar = g1cVar.b;
        if (z2) {
            i = d1cVar.a;
        } else {
            i = d1cVar.b;
        }
        return iArr[i];
    }

    public final int g(c1c c1cVar, boolean z, boolean z2) {
        int i;
        g1c g1cVar;
        z0c z0cVar;
        boolean z3;
        e1c e1cVar = c1cVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) e1cVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) e1cVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) e1cVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) e1cVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                g1cVar = e1cVar.b;
                z0cVar = this.c;
            } else {
                g1cVar = e1cVar.a;
                z0cVar = this.d;
            }
            d1c d1cVar = g1cVar.b;
            if (z && this.M) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            z0cVar.e();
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
        z0c z0cVar = this.c;
        z0cVar.k();
        z0c z0cVar2 = this.d;
        z0cVar2.k();
        if (z0cVar != null && z0cVar2 != null) {
            z0cVar.l();
            z0cVar2.l();
        }
    }

    public final void j(c1c c1cVar, int i, int i2, boolean z) {
        c1cVar.d(f(c1cVar, true, false) + f(c1cVar, true, true) + i, f(c1cVar, false, false) + f(c1cVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        g1c g1cVar;
        z0c z0cVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        t0c t0cVar;
        i1c i1cVar = this.T;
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
            t0c[] t0cVarArr = new t0c[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                c1c e = e(i9);
                e1c e1cVar = e.a;
                d1c d1cVar = e1cVar.b.b;
                e.e(i1cVar.c(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) e1cVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) e1cVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) e1cVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = d1cVar.a;
                        int a = d1cVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) e1cVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        t0cVar = obj;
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
                        t0cVar = wlf.b(charSequence, textPaint, d1cVar.a, d1cVar.a(), i8, max, e.e);
                    }
                    t0cVarArr[i9] = t0cVar;
                    arrayList.add(t0cVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = wlf.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                c1c e2 = e(i12);
                t0c t0cVar2 = t0cVarArr[i12];
                if (t0cVar2 != null) {
                    e1c e1cVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = t0cVar2.e;
                        ((ViewGroup.MarginLayoutParams) e1cVar2).width = i6;
                    } else {
                        d1c d1cVar2 = e1cVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, d1cVar2.a); max3 < Math.min(this.b, d1cVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(i1cVar.c(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) e1cVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) e1cVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) e1cVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            c1c e3 = e(i14);
            e1c e1cVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(i1cVar.c(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) e1cVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) e1cVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) e1cVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) e1cVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) e1cVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) e1cVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    g1cVar = e1cVar3.b;
                } else {
                    g1cVar = e1cVar3.a;
                }
                g1c g1cVar2 = g1c.e;
                if (g1cVar.a(z2) == d0) {
                    d1c d1cVar3 = g1cVar.b;
                    if (z2) {
                        z0cVar = this.c;
                    } else {
                        z0cVar = this.d;
                    }
                    int[] g = z0cVar.g();
                    int f = (g[d1cVar3.b] - g[d1cVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        b1c b1cVar = e3.b;
                        if (b1cVar != null) {
                            i2 = b1cVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int f2 = le9.f(f, i2, 1);
                            ((ViewGroup.MarginLayoutParams) e1cVar3).height = f2;
                            e3.m = f2;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) e1cVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) e1cVar3).width, f, false);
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
        j1c j1cVar = this;
        j1cVar.d();
        z0c z0cVar = j1cVar.d;
        z0c z0cVar2 = j1cVar.c;
        if (z0cVar2 != null && z0cVar != null) {
            z0cVar2.l();
            z0cVar.l();
        }
        j1cVar.b = 0;
        int childCount = j1cVar.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            j1cVar.b = Math.max(j1cVar.b, j1cVar.e(i8).a.b.b.b);
        }
        j1cVar.k(i, true);
        if (j1cVar.e == 0) {
            i3 = z0cVar2.i(i);
            if (j1cVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                z0cVar2.v.a = i3;
                z0cVar2.w.a = -i3;
                z0cVar2.q = false;
                z0cVar2.g();
            }
            j1cVar.k(i, false);
            i4 = z0cVar.i(i2);
        } else {
            int i9 = z0cVar.i(i2);
            j1cVar.k(i, false);
            i3 = z0cVar2.i(i);
            i4 = i9;
        }
        int max = Math.max(i4, j1cVar.getSuggestedMinimumHeight());
        j1cVar.setMeasuredDimension(i3, max);
        z0cVar2.v.a = i3;
        z0cVar2.w.a = -i3;
        z0cVar2.q = false;
        z0cVar2.g();
        z0cVar.v.a = max;
        z0cVar.w.a = -max;
        z0cVar.q = false;
        z0cVar.g();
        int[] g = z0cVar2.g();
        int[] g2 = z0cVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = j1cVar.N;
        arrayList.clear();
        int i10 = g[g.length - 1];
        int childCount2 = j1cVar.getChildCount();
        int i11 = 0;
        while (i11 < childCount2) {
            int i12 = i11;
            c1c e = j1cVar.e(i12);
            e1c e1cVar = e.a;
            g1c g1cVar = e1cVar.b;
            g1c g1cVar2 = e1cVar.a;
            d1c d1cVar = g1cVar.b;
            d1c d1cVar2 = g1cVar2.b;
            int i13 = childCount2;
            int i14 = g[d1cVar.a];
            int i15 = g2[d1cVar2.a];
            int i16 = g[d1cVar.b] - i14;
            int i17 = g2[d1cVar2.b] - i15;
            int i18 = e.k;
            z0c z0cVar3 = z0cVar;
            int i19 = e.l;
            v0c a = g1cVar.a(true);
            v0c a2 = g1cVar2.a(false);
            e29 f = z0cVar2.f();
            a1c a1cVar = (a1c) ((Object[]) f.d)[((int[]) f.b)[i12]];
            e29 f2 = z0cVar3.f();
            z0c z0cVar4 = z0cVar2;
            a1c a1cVar2 = (a1c) ((Object[]) f2.d)[((int[]) f2.b)[i12]];
            int b = a.b(e, i16 - a1cVar.d(true));
            int b2 = a2.b(e, i17 - a1cVar2.d(true));
            int f3 = j1cVar.f(e, true, true);
            int f4 = j1cVar.f(e, false, true);
            int f5 = j1cVar.f(e, true, false);
            int i20 = f3 + f5;
            int f6 = f4 + j1cVar.f(e, false, false);
            int a3 = a1cVar.a(j1cVar, e, a, i18 + i20, true);
            j1cVar = this;
            int a4 = a1cVar2.a(j1cVar, e, a2, i19 + f6, false);
            int c = a.c(i18, i16 - i20);
            int c2 = a2.c(i19, i17 - f6);
            int i21 = i14 + b + a3;
            if (!j1cVar.M) {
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
                    d1c d1cVar3 = e.a.a.b;
                    if (d1cVar3.b - d1cVar3.a <= 1) {
                        ArrayList arrayList2 = j1cVar.O;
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
            z0cVar = z0cVar3;
            childCount2 = i13;
            z0cVar2 = z0cVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            c1c c1cVar = (c1c) arrayList.get(i26);
            int i27 = c1cVar.l;
            int i28 = c1cVar.d;
            int i29 = i27 - c1cVar.m;
            ArrayList arrayList3 = j1cVar.U;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                c1c c1cVar2 = (c1c) arrayList3.get(i30);
                if (c1cVar.a.a.b.a != c1cVar2.a.a.b.a) {
                    break;
                }
                int i31 = c1cVar.m;
                int i32 = c1cVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = c1cVar2.l - i32;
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
                    c1c c1cVar3 = (c1c) arrayList3.get(i34);
                    if (c1cVar.a.a.b.a != c1cVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = c1cVar.m;
                    int i36 = c1cVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = c1cVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                c1cVar.l = c1cVar.m;
                c1cVar.g();
                max -= i29;
                int i38 = c1cVar.a.a.b.a;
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
                    c1c c1cVar4 = (c1c) arrayList3.get(i41);
                    if (c1cVar == c1cVar4) {
                        i5 = i41;
                    } else {
                        int i42 = c1cVar.a.a.b.a;
                        int i43 = c1cVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (c1cVar4.m != c1cVar4.l) {
                                arrayList.remove(c1cVar4);
                                if (c1cVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = c1cVar4.l - i29;
                            c1cVar4.l = i44;
                            i5 = i41;
                            c1cVar4.d(c1cVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                c1cVar4.q -= i29;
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
        int childCount3 = j1cVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            c1c e2 = j1cVar.e(i45);
            j1cVar.T.k(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        j1cVar.H = i10;
        j1cVar.I = max;
        j1cVar.J = copyOf;
        j1cVar.setMeasuredDimension(i10, max);
    }

    @Override
    public final void requestLayout() {
        z0c z0cVar;
        super.requestLayout();
        z0c z0cVar2 = this.c;
        if (z0cVar2 != null && (z0cVar = this.d) != null) {
            z0cVar2.l();
            z0cVar.l();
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
        z0c z0cVar = this.c;
        z0cVar.u = z;
        z0cVar.k();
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
            c1c e = e(i4);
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
                c1c e2 = e(i9);
                b1c b1cVar = e2.b;
                if (b1cVar != null) {
                    i2 = b1cVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    d1c d1cVar = e2.a.a.b;
                    int max = Math.max(0, d1cVar.a);
                    int min = Math.min(i6, d1cVar.b);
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
                c1c e3 = e(i16);
                d1c d1cVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, d1cVar2.a));
                int max4 = Math.max(max3, Math.min(i6, d1cVar2.b));
                int i17 = iArr4[max3];
                int i18 = iArr4[max4];
                e3.q = i17;
                e3.l = Math.max(0, i18 - i17);
                if (e3.c != null) {
                    e3.g();
                }
                this.T.k(e3.b, e3.c());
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
        z0c z0cVar = this.d;
        z0cVar.u = z;
        z0cVar.k();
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
