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
public final class e2c extends View {
    public static final q1c a0 = new q1c((byte) 0);
    public static final q1c b0 = new q1c((byte) 1);
    public static final q1c c0 = new q1c((byte) 3);
    public static final q1c d0 = new q1c((byte) 4);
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
    public final d2c T;
    public final ArrayList U;
    public boolean V;
    public final c2c W;
    public final f5c a;
    public int b;
    public final u1c c;
    public final u1c d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public e2c(Context context, d2c d2cVar, f5c f5cVar) {
        super(context);
        this.c = new u1c(this, true);
        this.d = new u1c(this, false);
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
        this.a = f5cVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.T = d2cVar;
        c2c c2cVar = new c2c(this, this);
        this.W = c2cVar;
        b3d.l(this, c2cVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(z1c z1cVar, int i, int i2, int i3, int i4) {
        y1c y1cVar = new y1c(i, i2 + i);
        b2c b2cVar = z1cVar.a;
        z1cVar.a = new b2c(b2cVar.a, y1cVar, b2cVar.c, b2cVar.d);
        y1c y1cVar2 = new y1c(i3, i4 + i3);
        b2c b2cVar2 = z1cVar.b;
        z1cVar.b = new b2c(b2cVar2.a, y1cVar2, b2cVar2.c, b2cVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.U;
        x1c x1cVar = new x1c(this, arrayList.size());
        z1c z1cVar = new z1c();
        y1c y1cVar = new y1c(i2, i4 + i2);
        q1c q1cVar = d0;
        z1cVar.a = new b2c(false, y1cVar, q1cVar, 0.0f);
        z1cVar.b = new b2c(false, new y1c(i, i3 + i), q1cVar, 0.0f);
        x1cVar.a = z1cVar;
        x1cVar.j = i2;
        arrayList.add(x1cVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.U;
        x1c x1cVar = new x1c(this, arrayList.size());
        x1cVar.c = pagetablecell;
        z1c z1cVar = new z1c();
        int i5 = pagetablecell.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        y1c y1cVar = new y1c(i2, i5 + i2);
        q1c q1cVar = d0;
        z1cVar.a = new b2c(false, y1cVar, q1cVar, 0.0f);
        z1cVar.b = new b2c(false, new y1c(i, i3 + i), q1cVar, 1.0f);
        x1cVar.a = z1cVar;
        x1cVar.j = i2;
        arrayList.add(x1cVar);
        if (pagetablecell.rowspan > 1) {
            this.O.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        u1c u1cVar;
        b2c b2cVar;
        b2c b2cVar2;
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
                u1cVar = this.c;
            } else {
                u1cVar = this.d;
            }
            int i3 = u1cVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    z1c z1cVar = e(i6).a;
                    if (z) {
                        b2cVar = z1cVar.a;
                    } else {
                        b2cVar = z1cVar.b;
                    }
                    y1c y1cVar = b2cVar.b;
                    boolean z2 = b2cVar.a;
                    int a = y1cVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = y1cVar.a;
                        }
                        if (z) {
                            b2cVar2 = z1cVar.b;
                        } else {
                            b2cVar2 = z1cVar.a;
                        }
                        y1c y1cVar2 = b2cVar2.b;
                        int a2 = y1cVar2.a();
                        int i7 = y1cVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (y1cVar2.a() <= 1024) {
                                boolean z3 = b2cVar2.a;
                                int a3 = y1cVar2.a();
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
                                    l(z1cVar, i4, a, i5, a3);
                                } else {
                                    l(z1cVar, i5, a3, i4, a);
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
        c2c c2cVar = this.W;
        if (c2cVar != null && c2cVar.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final x1c e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.U;
            if (i < arrayList.size()) {
                return (x1c) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(x1c x1cVar, boolean z, boolean z2) {
        u1c u1cVar;
        int[] iArr;
        b2c b2cVar;
        int i;
        if (this.h == 1) {
            return g(x1cVar, z, z2);
        }
        if (z) {
            u1cVar = this.c;
        } else {
            u1cVar = this.d;
        }
        if (z2) {
            if (u1cVar.j == null) {
                u1cVar.j = new int[u1cVar.e() + 1];
            }
            if (!u1cVar.k) {
                u1cVar.b(true);
                u1cVar.k = true;
            }
            iArr = u1cVar.j;
        } else {
            if (u1cVar.l == null) {
                u1cVar.l = new int[u1cVar.e() + 1];
            }
            if (!u1cVar.m) {
                u1cVar.b(false);
                u1cVar.m = true;
            }
            iArr = u1cVar.l;
        }
        z1c z1cVar = x1cVar.a;
        if (z) {
            b2cVar = z1cVar.b;
        } else {
            b2cVar = z1cVar.a;
        }
        y1c y1cVar = b2cVar.b;
        if (z2) {
            i = y1cVar.a;
        } else {
            i = y1cVar.b;
        }
        return iArr[i];
    }

    public final int g(x1c x1cVar, boolean z, boolean z2) {
        int i;
        b2c b2cVar;
        u1c u1cVar;
        boolean z3;
        z1c z1cVar = x1cVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) z1cVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) z1cVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) z1cVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) z1cVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                b2cVar = z1cVar.b;
                u1cVar = this.c;
            } else {
                b2cVar = z1cVar.a;
                u1cVar = this.d;
            }
            y1c y1cVar = b2cVar.b;
            if (z && this.M) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            u1cVar.e();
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
        u1c u1cVar = this.c;
        u1cVar.k();
        u1c u1cVar2 = this.d;
        u1cVar2.k();
        if (u1cVar != null && u1cVar2 != null) {
            u1cVar.l();
            u1cVar2.l();
        }
    }

    public final void j(x1c x1cVar, int i, int i2, boolean z) {
        x1cVar.d(f(x1cVar, true, false) + f(x1cVar, true, true) + i, f(x1cVar, false, false) + f(x1cVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        b2c b2cVar;
        u1c u1cVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        o1c o1cVar;
        d2c d2cVar = this.T;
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
            o1c[] o1cVarArr = new o1c[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                x1c e = e(i9);
                z1c z1cVar = e.a;
                y1c y1cVar = z1cVar.b.b;
                e.e(d2cVar.c(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) z1cVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) z1cVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) z1cVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = y1cVar.a;
                        int a = y1cVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) z1cVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        o1cVar = obj;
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
                        o1cVar = bnf.b(charSequence, textPaint, y1cVar.a, y1cVar.a(), i8, max, e.e);
                    }
                    o1cVarArr[i9] = o1cVar;
                    arrayList.add(o1cVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = bnf.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                x1c e2 = e(i12);
                o1c o1cVar2 = o1cVarArr[i12];
                if (o1cVar2 != null) {
                    z1c z1cVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = o1cVar2.e;
                        ((ViewGroup.MarginLayoutParams) z1cVar2).width = i6;
                    } else {
                        y1c y1cVar2 = z1cVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, y1cVar2.a); max3 < Math.min(this.b, y1cVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(d2cVar.c(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) z1cVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) z1cVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) z1cVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            x1c e3 = e(i14);
            z1c z1cVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(d2cVar.c(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) z1cVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) z1cVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) z1cVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) z1cVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) z1cVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) z1cVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    b2cVar = z1cVar3.b;
                } else {
                    b2cVar = z1cVar3.a;
                }
                b2c b2cVar2 = b2c.e;
                if (b2cVar.a(z2) == d0) {
                    y1c y1cVar3 = b2cVar.b;
                    if (z2) {
                        u1cVar = this.c;
                    } else {
                        u1cVar = this.d;
                    }
                    int[] g = u1cVar.g();
                    int f = (g[y1cVar3.b] - g[y1cVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        w1c w1cVar = e3.b;
                        if (w1cVar != null) {
                            i2 = w1cVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int e4 = hd9.e(f, i2, 1);
                            ((ViewGroup.MarginLayoutParams) z1cVar3).height = e4;
                            e3.m = e4;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) z1cVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) z1cVar3).width, f, false);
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
        e2c e2cVar = this;
        e2cVar.d();
        u1c u1cVar = e2cVar.d;
        u1c u1cVar2 = e2cVar.c;
        if (u1cVar2 != null && u1cVar != null) {
            u1cVar2.l();
            u1cVar.l();
        }
        e2cVar.b = 0;
        int childCount = e2cVar.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            e2cVar.b = Math.max(e2cVar.b, e2cVar.e(i8).a.b.b.b);
        }
        e2cVar.k(i, true);
        if (e2cVar.e == 0) {
            i3 = u1cVar2.i(i);
            if (e2cVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                u1cVar2.v.a = i3;
                u1cVar2.w.a = -i3;
                u1cVar2.q = false;
                u1cVar2.g();
            }
            e2cVar.k(i, false);
            i4 = u1cVar.i(i2);
        } else {
            int i9 = u1cVar.i(i2);
            e2cVar.k(i, false);
            i3 = u1cVar2.i(i);
            i4 = i9;
        }
        int max = Math.max(i4, e2cVar.getSuggestedMinimumHeight());
        e2cVar.setMeasuredDimension(i3, max);
        u1cVar2.v.a = i3;
        u1cVar2.w.a = -i3;
        u1cVar2.q = false;
        u1cVar2.g();
        u1cVar.v.a = max;
        u1cVar.w.a = -max;
        u1cVar.q = false;
        u1cVar.g();
        int[] g = u1cVar2.g();
        int[] g2 = u1cVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = e2cVar.N;
        arrayList.clear();
        int i10 = g[g.length - 1];
        int childCount2 = e2cVar.getChildCount();
        int i11 = 0;
        while (i11 < childCount2) {
            int i12 = i11;
            x1c e = e2cVar.e(i12);
            z1c z1cVar = e.a;
            b2c b2cVar = z1cVar.b;
            b2c b2cVar2 = z1cVar.a;
            y1c y1cVar = b2cVar.b;
            y1c y1cVar2 = b2cVar2.b;
            int i13 = childCount2;
            int i14 = g[y1cVar.a];
            int i15 = g2[y1cVar2.a];
            int i16 = g[y1cVar.b] - i14;
            int i17 = g2[y1cVar2.b] - i15;
            int i18 = e.k;
            u1c u1cVar3 = u1cVar;
            int i19 = e.l;
            q1c a = b2cVar.a(true);
            q1c a2 = b2cVar2.a(false);
            xg8 f = u1cVar2.f();
            v1c v1cVar = (v1c) ((Object[]) f.d)[((int[]) f.b)[i12]];
            xg8 f2 = u1cVar3.f();
            u1c u1cVar4 = u1cVar2;
            v1c v1cVar2 = (v1c) ((Object[]) f2.d)[((int[]) f2.b)[i12]];
            int b = a.b(e, i16 - v1cVar.d(true));
            int b2 = a2.b(e, i17 - v1cVar2.d(true));
            int f3 = e2cVar.f(e, true, true);
            int f4 = e2cVar.f(e, false, true);
            int f5 = e2cVar.f(e, true, false);
            int i20 = f3 + f5;
            int f6 = f4 + e2cVar.f(e, false, false);
            int a3 = v1cVar.a(e2cVar, e, a, i18 + i20, true);
            e2cVar = this;
            int a4 = v1cVar2.a(e2cVar, e, a2, i19 + f6, false);
            int c = a.c(i18, i16 - i20);
            int c2 = a2.c(i19, i17 - f6);
            int i21 = i14 + b + a3;
            if (!e2cVar.M) {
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
                    y1c y1cVar3 = e.a.a.b;
                    if (y1cVar3.b - y1cVar3.a <= 1) {
                        ArrayList arrayList2 = e2cVar.O;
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
            u1cVar = u1cVar3;
            childCount2 = i13;
            u1cVar2 = u1cVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            x1c x1cVar = (x1c) arrayList.get(i26);
            int i27 = x1cVar.l;
            int i28 = x1cVar.d;
            int i29 = i27 - x1cVar.m;
            ArrayList arrayList3 = e2cVar.U;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                x1c x1cVar2 = (x1c) arrayList3.get(i30);
                if (x1cVar.a.a.b.a != x1cVar2.a.a.b.a) {
                    break;
                }
                int i31 = x1cVar.m;
                int i32 = x1cVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = x1cVar2.l - i32;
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
                    x1c x1cVar3 = (x1c) arrayList3.get(i34);
                    if (x1cVar.a.a.b.a != x1cVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = x1cVar.m;
                    int i36 = x1cVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = x1cVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                x1cVar.l = x1cVar.m;
                x1cVar.g();
                max -= i29;
                int i38 = x1cVar.a.a.b.a;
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
                    x1c x1cVar4 = (x1c) arrayList3.get(i41);
                    if (x1cVar == x1cVar4) {
                        i5 = i41;
                    } else {
                        int i42 = x1cVar.a.a.b.a;
                        int i43 = x1cVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (x1cVar4.m != x1cVar4.l) {
                                arrayList.remove(x1cVar4);
                                if (x1cVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = x1cVar4.l - i29;
                            x1cVar4.l = i44;
                            i5 = i41;
                            x1cVar4.d(x1cVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                x1cVar4.q -= i29;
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
        int childCount3 = e2cVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            x1c e2 = e2cVar.e(i45);
            e2cVar.T.j(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        e2cVar.H = i10;
        e2cVar.I = max;
        e2cVar.J = copyOf;
        e2cVar.setMeasuredDimension(i10, max);
    }

    @Override
    public final void requestLayout() {
        u1c u1cVar;
        super.requestLayout();
        u1c u1cVar2 = this.c;
        if (u1cVar2 != null && (u1cVar = this.d) != null) {
            u1cVar2.l();
            u1cVar.l();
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
        u1c u1cVar = this.c;
        u1cVar.u = z;
        u1cVar.k();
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
            x1c e = e(i4);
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
                x1c e2 = e(i9);
                w1c w1cVar = e2.b;
                if (w1cVar != null) {
                    i2 = w1cVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    y1c y1cVar = e2.a.a.b;
                    int max = Math.max(0, y1cVar.a);
                    int min = Math.min(i6, y1cVar.b);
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
                x1c e3 = e(i16);
                y1c y1cVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, y1cVar2.a));
                int max4 = Math.max(max3, Math.min(i6, y1cVar2.b));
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
        u1c u1cVar = this.d;
        u1cVar.u = z;
        u1cVar.k();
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
