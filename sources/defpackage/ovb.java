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
public final class ovb extends View {
    public static final avb U = new avb((byte) 0);
    public static final avb V = new avb((byte) 1);
    public static final avb W = new avb((byte) 3);
    public static final avb a0 = new avb((byte) 4);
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
    public final nvb Q;
    public final ArrayList R;
    public boolean S;
    public final mvb T;
    public final qyb a;
    public int b;
    public final evb c;
    public final evb d;
    public int e;
    public boolean f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public ovb(Context context, nvb nvbVar, qyb qybVar) {
        super(context);
        this.c = new evb(this, true);
        this.d = new evb(this, false);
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
        this.a = qybVar;
        setRowCount(Integer.MIN_VALUE);
        setColumnCount(Integer.MIN_VALUE);
        setOrientation(0);
        setUseDefaultMargins(false);
        setAlignmentMode(1);
        setRowOrderPreserved(true);
        setColumnOrderPreserved(true);
        this.Q = nvbVar;
        mvb mvbVar = new mvb(this, this);
        this.T = mvbVar;
        cvc.l(this, mvbVar);
    }

    public static void h(String str) {
        throw new IllegalArgumentException(str.concat(". "));
    }

    public static void l(jvb jvbVar, int i, int i2, int i3, int i4) {
        ivb ivbVar = new ivb(i, i2 + i);
        lvb lvbVar = jvbVar.a;
        jvbVar.a = new lvb(lvbVar.a, ivbVar, lvbVar.c, lvbVar.d);
        ivb ivbVar2 = new ivb(i3, i4 + i3);
        lvb lvbVar2 = jvbVar.b;
        jvbVar.b = new lvb(lvbVar2.a, ivbVar2, lvbVar2.c, lvbVar2.d);
    }

    public final void b(int i, int i2, int i3, int i4) {
        ArrayList arrayList = this.R;
        hvb hvbVar = new hvb(this, arrayList.size());
        jvb jvbVar = new jvb();
        ivb ivbVar = new ivb(i2, i4 + i2);
        avb avbVar = a0;
        jvbVar.a = new lvb(false, ivbVar, avbVar, 0.0f);
        jvbVar.b = new lvb(false, new ivb(i, i3 + i), avbVar, 0.0f);
        hvbVar.a = jvbVar;
        hvbVar.j = i2;
        arrayList.add(hvbVar);
        i();
    }

    public final void c(TL_iv.pageTableCell pagetablecell, int i, int i2, int i3) {
        int i4;
        if (i3 == 0) {
            i3 = 1;
        }
        ArrayList arrayList = this.R;
        hvb hvbVar = new hvb(this, arrayList.size());
        hvbVar.c = pagetablecell;
        jvb jvbVar = new jvb();
        int i5 = pagetablecell.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        ivb ivbVar = new ivb(i2, i5 + i2);
        avb avbVar = a0;
        jvbVar.a = new lvb(false, ivbVar, avbVar, 0.0f);
        jvbVar.b = new lvb(false, new ivb(i, i3 + i), avbVar, 1.0f);
        hvbVar.a = jvbVar;
        hvbVar.j = i2;
        arrayList.add(hvbVar);
        if (pagetablecell.rowspan > 1) {
            this.L.add(new PointF(i2, i2 + i4));
        }
        i();
    }

    public final void d() {
        boolean z;
        evb evbVar;
        lvb lvbVar;
        lvb lvbVar2;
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
                evbVar = this.c;
            } else {
                evbVar = this.d;
            }
            int i3 = evbVar.b;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            if (i3 >= 0 && i3 <= 1024) {
                int[] iArr = new int[i3];
                int childCount = getChildCount();
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < childCount; i6++) {
                    jvb jvbVar = e(i6).a;
                    if (z) {
                        lvbVar = jvbVar.a;
                    } else {
                        lvbVar = jvbVar.b;
                    }
                    ivb ivbVar = lvbVar.b;
                    boolean z2 = lvbVar.a;
                    int a = ivbVar.a();
                    if (a > 0 && a <= 1024) {
                        if (z2) {
                            i4 = ivbVar.a;
                        }
                        if (z) {
                            lvbVar2 = jvbVar.b;
                        } else {
                            lvbVar2 = jvbVar.a;
                        }
                        ivb ivbVar2 = lvbVar2.b;
                        int a2 = ivbVar2.a();
                        int i7 = ivbVar2.a;
                        if (a2 > 0) {
                            th = null;
                            if (ivbVar2.a() <= 1024) {
                                boolean z3 = lvbVar2.a;
                                int a3 = ivbVar2.a();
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
                                    l(jvbVar, i4, a, i5, a3);
                                } else {
                                    l(jvbVar, i5, a3, i4, a);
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
        mvb mvbVar = this.T;
        if (mvbVar != null && mvbVar.f(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    public final hvb e(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.R;
            if (i < arrayList.size()) {
                return (hvb) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final int f(hvb hvbVar, boolean z, boolean z2) {
        evb evbVar;
        int[] iArr;
        lvb lvbVar;
        int i;
        if (this.h == 1) {
            return g(hvbVar, z, z2);
        }
        if (z) {
            evbVar = this.c;
        } else {
            evbVar = this.d;
        }
        if (z2) {
            if (evbVar.j == null) {
                evbVar.j = new int[evbVar.e() + 1];
            }
            if (!evbVar.k) {
                evbVar.b(true);
                evbVar.k = true;
            }
            iArr = evbVar.j;
        } else {
            if (evbVar.l == null) {
                evbVar.l = new int[evbVar.e() + 1];
            }
            if (!evbVar.m) {
                evbVar.b(false);
                evbVar.m = true;
            }
            iArr = evbVar.l;
        }
        jvb jvbVar = hvbVar.a;
        if (z) {
            lvbVar = jvbVar.b;
        } else {
            lvbVar = jvbVar.a;
        }
        ivb ivbVar = lvbVar.b;
        if (z2) {
            i = ivbVar.a;
        } else {
            i = ivbVar.b;
        }
        return iArr[i];
    }

    public final int g(hvb hvbVar, boolean z, boolean z2) {
        int i;
        lvb lvbVar;
        evb evbVar;
        boolean z3;
        jvb jvbVar = hvbVar.a;
        if (z) {
            if (z2) {
                i = ((ViewGroup.MarginLayoutParams) jvbVar).leftMargin;
            } else {
                i = ((ViewGroup.MarginLayoutParams) jvbVar).rightMargin;
            }
        } else if (z2) {
            i = ((ViewGroup.MarginLayoutParams) jvbVar).topMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) jvbVar).bottomMargin;
        }
        if (i == Integer.MIN_VALUE) {
            if (!this.f) {
                return 0;
            }
            if (z) {
                lvbVar = jvbVar.b;
                evbVar = this.c;
            } else {
                lvbVar = jvbVar.a;
                evbVar = this.d;
            }
            ivb ivbVar = lvbVar.b;
            if (z && this.J) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3 != z2) {
                return 0;
            }
            evbVar.e();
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
        evb evbVar = this.c;
        evbVar.k();
        evb evbVar2 = this.d;
        evbVar2.k();
        if (evbVar != null && evbVar2 != null) {
            evbVar.l();
            evbVar2.l();
        }
    }

    public final void j(hvb hvbVar, int i, int i2, boolean z) {
        hvbVar.d(f(hvbVar, true, false) + f(hvbVar, true, true) + i, f(hvbVar, false, false) + f(hvbVar, false, true) + i2, z);
    }

    public final void k(int i, boolean z) {
        boolean z2;
        lvb lvbVar;
        evb evbVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        TextPaint textPaint;
        CharSequence charSequence;
        yub yubVar;
        nvb nvbVar = this.Q;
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
            yub[] yubVarArr = new yub[childCount];
            int i9 = 0;
            while (i9 < childCount) {
                hvb e = e(i9);
                jvb jvbVar = e.a;
                ivb ivbVar = jvbVar.b.b;
                e.e(nvbVar.c(e.c, max));
                if (e.b == null) {
                    ((ViewGroup.MarginLayoutParams) jvbVar).width = i7;
                    ((ViewGroup.MarginLayoutParams) jvbVar).height = i7;
                    j(e, i7, i7, true);
                } else {
                    ((ViewGroup.MarginLayoutParams) jvbVar).height = Math.max(this.x, e.f + this.r + this.s);
                    int b = e.b.b();
                    if (b > 0) {
                        int i10 = ivbVar.a;
                        int a = ivbVar.a();
                        int i11 = ((ViewGroup.MarginLayoutParams) jvbVar).height * b;
                        ?? obj = new Object();
                        obj.a = i10;
                        obj.b = Math.max(1, a);
                        obj.g = true;
                        int max2 = Math.max(0, i11);
                        obj.e = max2;
                        obj.d = max2;
                        yubVar = obj;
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
                        yubVar = lef.b(charSequence, textPaint, ivbVar.a, ivbVar.a(), i8, max, e.e);
                    }
                    yubVarArr[i9] = yubVar;
                    arrayList.add(yubVar);
                }
                i9++;
                i7 = 0;
            }
            int[] a3 = lef.a(this.b, size, 0, arrayList);
            for (int i12 = 0; i12 < childCount; i12++) {
                hvb e2 = e(i12);
                yub yubVar2 = yubVarArr[i12];
                if (yubVar2 != null) {
                    jvb jvbVar2 = e2.a;
                    if (e2.b.b() > 0) {
                        i6 = yubVar2.e;
                        ((ViewGroup.MarginLayoutParams) jvbVar2).width = i6;
                    } else {
                        ivb ivbVar2 = jvbVar2.b.b;
                        int i13 = 0;
                        for (int max3 = Math.max(0, ivbVar2.a); max3 < Math.min(this.b, ivbVar2.b); max3++) {
                            i13 += a3[max3];
                        }
                        int max4 = Math.max(1, i13 - i8);
                        if (e2.e > max4) {
                            e2.e(nvbVar.c(e2.c, max4));
                            ((ViewGroup.MarginLayoutParams) jvbVar2).height = Math.max(this.x, e2.f + this.r + this.s);
                        }
                        i6 = e2.e + i8;
                        ((ViewGroup.MarginLayoutParams) jvbVar2).width = i6;
                    }
                    j(e2, i6, ((ViewGroup.MarginLayoutParams) jvbVar2).height, true);
                }
            }
            return;
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            hvb e3 = e(i14);
            jvb jvbVar3 = e3.a;
            if (z) {
                float size2 = View.MeasureSpec.getSize(i);
                if (this.b == 2) {
                    i3 = ((int) (size2 / 2.0f)) - (this.w << 2);
                } else {
                    i3 = (int) (size2 / 1.5f);
                }
                e3.e(nvbVar.c(e3.c, i3));
                if (e3.b != null) {
                    ((ViewGroup.MarginLayoutParams) jvbVar3).height = Math.max(this.x, e3.f + this.r + this.s);
                    int b2 = e3.b.b();
                    if (b2 > 0) {
                        i4 = ((ViewGroup.MarginLayoutParams) jvbVar3).height * b2;
                    } else {
                        i4 = e3.e + (this.w << 1);
                    }
                    ((ViewGroup.MarginLayoutParams) jvbVar3).width = i4;
                } else {
                    ((ViewGroup.MarginLayoutParams) jvbVar3).width = 0;
                    ((ViewGroup.MarginLayoutParams) jvbVar3).height = 0;
                    i4 = 0;
                }
                j(e3, i4, ((ViewGroup.MarginLayoutParams) jvbVar3).height, true);
            } else {
                if (this.e == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    lvbVar = jvbVar3.b;
                } else {
                    lvbVar = jvbVar3.a;
                }
                lvb lvbVar2 = lvb.e;
                if (lvbVar.a(z2) == a0) {
                    ivb ivbVar3 = lvbVar.b;
                    if (z2) {
                        evbVar = this.c;
                    } else {
                        evbVar = this.d;
                    }
                    int[] g = evbVar.g();
                    int f = (g[ivbVar3.b] - g[ivbVar3.a]) - (f(e3, z2, false) + f(e3, z2, true));
                    if (z2) {
                        gvb gvbVar = e3.b;
                        if (gvbVar != null) {
                            i2 = gvbVar.b();
                        } else {
                            i2 = 0;
                        }
                        if (i2 > 0) {
                            int max5 = Math.max(1, Math.round(f / i2));
                            ((ViewGroup.MarginLayoutParams) jvbVar3).height = max5;
                            e3.m = max5;
                        }
                        j(e3, f, ((ViewGroup.MarginLayoutParams) jvbVar3).height, false);
                    } else {
                        j(e3, ((ViewGroup.MarginLayoutParams) jvbVar3).width, f, false);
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
        ovb ovbVar = this;
        ovbVar.d();
        evb evbVar = ovbVar.d;
        evb evbVar2 = ovbVar.c;
        if (evbVar2 != null && evbVar != null) {
            evbVar2.l();
            evbVar.l();
        }
        ovbVar.b = 0;
        int childCount = ovbVar.getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            ovbVar.b = Math.max(ovbVar.b, ovbVar.e(i8).a.b.b.b);
        }
        ovbVar.k(i, true);
        if (ovbVar.e == 0) {
            i3 = evbVar2.i(i);
            if (ovbVar.y) {
                i3 = Math.max(i3, View.MeasureSpec.getSize(i));
                evbVar2.v.a = i3;
                evbVar2.w.a = -i3;
                evbVar2.q = false;
                evbVar2.g();
            }
            ovbVar.k(i, false);
            i4 = evbVar.i(i2);
        } else {
            int i9 = evbVar.i(i2);
            ovbVar.k(i, false);
            i3 = evbVar2.i(i);
            i4 = i9;
        }
        int max = Math.max(i4, ovbVar.getSuggestedMinimumHeight());
        ovbVar.setMeasuredDimension(i3, max);
        evbVar2.v.a = i3;
        evbVar2.w.a = -i3;
        evbVar2.q = false;
        evbVar2.g();
        evbVar.v.a = max;
        evbVar.w.a = -max;
        evbVar.q = false;
        evbVar.g();
        int[] g = evbVar2.g();
        int[] g2 = evbVar.g();
        int[] copyOf = Arrays.copyOf(g2, g2.length);
        ArrayList arrayList = ovbVar.K;
        arrayList.clear();
        int i10 = g[g.length - 1];
        int childCount2 = ovbVar.getChildCount();
        int i11 = 0;
        while (i11 < childCount2) {
            int i12 = i11;
            hvb e = ovbVar.e(i12);
            jvb jvbVar = e.a;
            lvb lvbVar = jvbVar.b;
            lvb lvbVar2 = jvbVar.a;
            ivb ivbVar = lvbVar.b;
            ivb ivbVar2 = lvbVar2.b;
            int i13 = childCount2;
            int i14 = g[ivbVar.a];
            int i15 = g2[ivbVar2.a];
            int i16 = g[ivbVar.b] - i14;
            int i17 = g2[ivbVar2.b] - i15;
            int i18 = e.k;
            evb evbVar3 = evbVar;
            int i19 = e.l;
            avb a = lvbVar.a(true);
            avb a2 = lvbVar2.a(false);
            on9 f = evbVar2.f();
            fvb fvbVar = (fvb) ((Object[]) f.d)[((int[]) f.b)[i12]];
            on9 f2 = evbVar3.f();
            evb evbVar4 = evbVar2;
            fvb fvbVar2 = (fvb) ((Object[]) f2.d)[((int[]) f2.b)[i12]];
            int b = a.b(e, i16 - fvbVar.d(true));
            int b2 = a2.b(e, i17 - fvbVar2.d(true));
            int f3 = ovbVar.f(e, true, true);
            int f4 = ovbVar.f(e, false, true);
            int f5 = ovbVar.f(e, true, false);
            int i20 = f3 + f5;
            int f6 = f4 + ovbVar.f(e, false, false);
            int a3 = fvbVar.a(ovbVar, e, a, i18 + i20, true);
            ovbVar = this;
            int a4 = fvbVar2.a(ovbVar, e, a2, i19 + f6, false);
            int c = a.c(i18, i16 - i20);
            int c2 = a2.c(i19, i17 - f6);
            int i21 = i14 + b + a3;
            if (!ovbVar.J) {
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
                    ivb ivbVar3 = e.a.a.b;
                    if (ivbVar3.b - ivbVar3.a <= 1) {
                        ArrayList arrayList2 = ovbVar.L;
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
            evbVar = evbVar3;
            childCount2 = i13;
            evbVar2 = evbVar4;
        }
        int size2 = arrayList.size();
        int i26 = 0;
        while (i26 < size2) {
            hvb hvbVar = (hvb) arrayList.get(i26);
            int i27 = hvbVar.l;
            int i28 = hvbVar.d;
            int i29 = i27 - hvbVar.m;
            ArrayList arrayList3 = ovbVar.R;
            int size3 = arrayList3.size();
            for (int i30 = i28 + 1; i30 < size3; i30++) {
                hvb hvbVar2 = (hvb) arrayList3.get(i30);
                if (hvbVar.a.a.b.a != hvbVar2.a.a.b.a) {
                    break;
                }
                int i31 = hvbVar.m;
                int i32 = hvbVar2.m;
                if (i31 < i32) {
                    z = true;
                    break;
                }
                int i33 = hvbVar2.l - i32;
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
                    hvb hvbVar3 = (hvb) arrayList3.get(i34);
                    if (hvbVar.a.a.b.a != hvbVar3.a.a.b.a) {
                        break;
                    }
                    int i35 = hvbVar.m;
                    int i36 = hvbVar3.m;
                    if (i35 < i36) {
                        z = true;
                        break;
                    }
                    int i37 = hvbVar3.l - i36;
                    if (i37 > 0) {
                        i29 = Math.min(i29, i37);
                    }
                    i34--;
                }
            }
            if (!z) {
                hvbVar.l = hvbVar.m;
                hvbVar.g();
                max -= i29;
                int i38 = hvbVar.a.a.b.a;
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
                    hvb hvbVar4 = (hvb) arrayList3.get(i41);
                    if (hvbVar == hvbVar4) {
                        i5 = i41;
                    } else {
                        int i42 = hvbVar.a.a.b.a;
                        int i43 = hvbVar4.a.a.b.a;
                        if (i42 == i43) {
                            if (hvbVar4.m != hvbVar4.l) {
                                arrayList.remove(hvbVar4);
                                if (hvbVar4.d < i28) {
                                    i40--;
                                }
                                i39--;
                            }
                            int i44 = hvbVar4.l - i29;
                            hvbVar4.l = i44;
                            i5 = i41;
                            hvbVar4.d(hvbVar4.k, i44, true);
                        } else {
                            i5 = i41;
                            if (i42 < i43) {
                                hvbVar4.q -= i29;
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
        int childCount3 = ovbVar.getChildCount();
        for (int i45 = 0; i45 < childCount3; i45++) {
            hvb e2 = ovbVar.e(i45);
            ovbVar.Q.k(e2.b, e2.c());
            e2.n = e2.p;
            e2.o = e2.k;
        }
        ovbVar.E = i10;
        ovbVar.F = max;
        ovbVar.G = copyOf;
        ovbVar.setMeasuredDimension(i10, max);
    }

    @Override
    public final void requestLayout() {
        evb evbVar;
        super.requestLayout();
        evb evbVar2 = this.c;
        if (evbVar2 != null && (evbVar = this.d) != null) {
            evbVar2.l();
            evbVar.l();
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
        evb evbVar = this.c;
        evbVar.u = z;
        evbVar.k();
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
            hvb e = e(i4);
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
                hvb e2 = e(i9);
                gvb gvbVar = e2.b;
                if (gvbVar != null) {
                    i2 = gvbVar.b();
                } else {
                    i2 = 0;
                }
                if (i2 > 0) {
                    ivb ivbVar = e2.a.a.b;
                    int max = Math.max(0, ivbVar.a);
                    int min = Math.min(i6, ivbVar.b);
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
                hvb e3 = e(i16);
                ivb ivbVar2 = e3.a.a.b;
                int max3 = Math.max(0, Math.min(i6, ivbVar2.a));
                int max4 = Math.max(max3, Math.min(i6, ivbVar2.b));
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
        evb evbVar = this.d;
        evbVar.u = z;
        evbVar.k();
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
