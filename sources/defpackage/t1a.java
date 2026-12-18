package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.telegram.tgnet.tl.TL_iv;
public final class t1a extends uu9 implements c6c, j4c {
    public boolean H;
    public rx9 I;
    public k1c J;
    public boolean K;
    public final LinkedHashSet L;
    public q1a M;
    public final na2 N;
    public final f6c n;
    public final yv9 r;
    public final oy9 s;
    public final v1a w;
    public final s1a x;
    public final ArrayList y;

    public t1a(Context context, f6c f6cVar) {
        super(context);
        this.y = new ArrayList();
        this.L = new LinkedHashSet();
        this.N = new na2(this, (byte) 4);
        this.n = f6cVar;
        setClipChildren(false);
        setClipToPadding(false);
        yv9 yv9Var = new yv9(context, f6cVar);
        this.r = yv9Var;
        yv9Var.setAllowNewlines(false);
        yv9Var.setInputType(147457);
        yv9Var.setGravity(49);
        yv9Var.setTextSize(1, Math.max(8, hwa.S0 - 2));
        yv9Var.setIncludeFontPadding(false);
        yv9Var.setMinHeight(0);
        yv9Var.setBackground(null);
        yv9Var.setPadding(cm.M(2.0f), cm.M(4.0f), cm.M(2.0f), 0);
        yv9Var.setHint(on6.M0(2131753974, null));
        yv9Var.setCenterEmptyHint(true);
        yv9Var.setListener(new kf8(this, (byte) 18));
        yv9Var.setDelegate(new dp9(this, (byte) 10));
        addView(yv9Var);
        oy9 oy9Var = new oy9(this, context, (byte) 1);
        this.s = oy9Var;
        oy9Var.setClipChildren(false);
        oy9Var.setClipToPadding(false);
        oy9Var.setPadding(cm.M(14.0f), 0, cm.M(14.0f), 0);
        addView(oy9Var, zdf.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        v1a v1aVar = new v1a(context, f6cVar);
        this.w = v1aVar;
        s1a s1aVar = new s1a(this, context);
        this.x = s1aVar;
        s1aVar.addView(v1aVar);
        oy9Var.addView(s1aVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            v1a v1aVar = this.w;
            if (i < v1aVar.getChildCount()) {
                View childAt = v1aVar.getChildAt(i);
                if (childAt instanceof w1a) {
                    w1a w1aVar = (w1a) childAt;
                    yv9 yv9Var = w1aVar.a;
                    yv9Var.setListener(new n1a(this, w1aVar));
                    yv9Var.setDelegate(new kk8(this, w1aVar, (byte) 27));
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        k4c k4cVar;
        super.dispatchDraw(canvas);
        if (this.J != null) {
            rx9 rx9Var = this.I;
            if (rx9Var != null) {
                k4cVar = rx9Var.a.getTextSelectionHelper();
            } else {
                k4cVar = null;
            }
            if (k4cVar != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                j(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    u4c u4cVar = (u4c) arrayList.get(i);
                    canvas.save();
                    canvas.translate(u4cVar.getX(), u4cVar.getY());
                    k4cVar.Y(canvas, this, i);
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public final void e(int i) {
        requestLayout();
    }

    public final TL_iv.pageTableCell g(int i) {
        int i2;
        k1c k1cVar = this.J;
        if (k1cVar == null || i <= 0 || i - 1 >= k1cVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.J.g.get(i2);
    }

    public v1a getGrid() {
        return this.w;
    }

    public k1c getModel() {
        return this.J;
    }

    public mm0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.L;
    }

    public yv9 getTitleEditText() {
        return this.r;
    }

    public final void h(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (this.J != null) {
            LinkedHashSet linkedHashSet = this.L;
            if (!linkedHashSet.isEmpty()) {
                if (z) {
                    Iterator it = linkedHashSet.iterator();
                    i = Integer.MAX_VALUE;
                    while (it.hasNext()) {
                        i = Math.min(i, this.J.a((TL_iv.pageTableCell) it.next()));
                    }
                } else {
                    Iterator it2 = linkedHashSet.iterator();
                    i = 0;
                    while (it2.hasNext()) {
                        TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it2.next();
                        i = Math.max(i, k1c.n(pagetablecell) + this.J.a(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                k1c k1cVar = this.J;
                if (k1cVar.b != 0 && (i2 = k1cVar.c) != 0) {
                    if (i < 0) {
                        i3 = 0;
                    } else {
                        i3 = i;
                    }
                    if (i3 <= i2) {
                        i2 = i3;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[k1cVar.b];
                    ArrayList arrayList = k1cVar.g;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = k1cVar.b(pagetablecell2);
                        int a = k1cVar.a(pagetablecell2);
                        int o = k1c.o(pagetablecell2);
                        int i8 = pagetablecell2.colspan;
                        if (i8 == 0) {
                            i8 = 1;
                        }
                        if (a >= i2) {
                            i6 = a + 1;
                        } else {
                            i6 = a;
                        }
                        if (a < i2 && a + i8 > i2) {
                            i8++;
                            for (int i9 = b; i9 < b + o && i9 < k1cVar.b; i9++) {
                                zArr[i9] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{b, i6, o, i8});
                    }
                    int i10 = 1;
                    int i11 = 0;
                    while (true) {
                        i4 = k1cVar.b;
                        if (i11 >= i4) {
                            break;
                        }
                        if (zArr[i11]) {
                            i5 = i10;
                        } else {
                            i5 = i10;
                            identityHashMap.put(k1c.f(), new int[]{i11, i2, i5, i5});
                        }
                        i11++;
                        i10 = i5;
                    }
                    k1cVar.j(identityHashMap, i4);
                    k1cVar.i();
                } else {
                    TL_iv.pageBlockTable pageblocktable = k1cVar.a;
                    if (pageblocktable.rows.isEmpty()) {
                        TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                        ArrayList<TL_iv.pageTableCell> arrayList2 = new ArrayList<>();
                        pagetablerow.cells = arrayList2;
                        arrayList2.add(k1c.f());
                        pageblocktable.rows.add(pagetablerow);
                    } else {
                        ArrayList<TL_iv.pageTableRow> arrayList3 = pageblocktable.rows;
                        int size2 = arrayList3.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            TL_iv.pageTableRow pagetablerow2 = arrayList3.get(i12);
                            i12++;
                            TL_iv.pageTableRow pagetablerow3 = pagetablerow2;
                            ArrayList<TL_iv.pageTableCell> arrayList4 = pagetablerow3.cells;
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList<>();
                                pagetablerow3.cells = arrayList4;
                            }
                            arrayList4.add(k1c.f());
                        }
                    }
                    k1cVar.i();
                }
                x();
                s(0, i);
                v();
            }
        }
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        v1a v1aVar = this.w;
        if (v1aVar != null) {
            v1aVar.invalidate();
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        yv9 yv9Var;
        Layout layout;
        if (this.J != null) {
            yv9 yv9Var2 = this.r;
            Layout layout2 = yv9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new o1a(this, layout2, yv9Var2.getPaddingLeft() + yv9Var2.getLeft(), yv9Var2.getPaddingTop() + yv9Var2.getTop()));
            }
            int size = this.J.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.J.g.get(i);
                v1a v1aVar = this.w;
                w1a m = v1aVar.m(pagetablecell);
                if (m != null && (layout = (yv9Var = m.a).getLayout()) != null) {
                    oy9 oy9Var = this.s;
                    int left = oy9Var.getLeft();
                    s1a s1aVar = this.x;
                    int paddingLeft = yv9Var.getPaddingLeft() + yv9Var.getLeft() + m.getLeft() + ((v1aVar.getLeft() + (s1aVar.getLeft() + left)) - oy9Var.getScrollX());
                    int top = oy9Var.getTop();
                    arrayList.add(new p1a(layout, paddingLeft, yv9Var.getPaddingTop() + yv9Var.getTop() + m.getTop() + v1aVar.getTop() + s1aVar.getTop() + top, this.J.b(pagetablecell) + 10, pagetablecell));
                }
            }
        }
    }

    public final void k(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.J != null) {
            LinkedHashSet linkedHashSet = this.L;
            if (!linkedHashSet.isEmpty()) {
                if (z) {
                    Iterator it = linkedHashSet.iterator();
                    i = Integer.MAX_VALUE;
                    while (it.hasNext()) {
                        i = Math.min(i, this.J.b((TL_iv.pageTableCell) it.next()));
                    }
                } else {
                    Iterator it2 = linkedHashSet.iterator();
                    i = 0;
                    while (it2.hasNext()) {
                        TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it2.next();
                        i = Math.max(i, k1c.o(pagetablecell) + this.J.b(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                k1c k1cVar = this.J;
                int i5 = k1cVar.b;
                if (i5 != 0 && k1cVar.c != 0) {
                    if (i < 0) {
                        i2 = 0;
                    } else {
                        i2 = i;
                    }
                    if (i2 <= i5) {
                        i5 = i2;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[k1cVar.c];
                    ArrayList arrayList = k1cVar.g;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = k1cVar.b(pagetablecell2);
                        int a = k1cVar.a(pagetablecell2);
                        int o = k1c.o(pagetablecell2);
                        int i7 = pagetablecell2.colspan;
                        if (i7 == 0) {
                            i7 = 1;
                        }
                        if (b >= i5) {
                            i4 = b + 1;
                        } else {
                            i4 = b;
                        }
                        if (b < i5 && b + o > i5) {
                            o++;
                            for (int i8 = a; i8 < a + i7 && i8 < k1cVar.c; i8++) {
                                zArr[i8] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{i4, a, o, i7});
                    }
                    int i9 = 1;
                    int i10 = 0;
                    while (i10 < k1cVar.c) {
                        if (zArr[i10]) {
                            i3 = i9;
                        } else {
                            i3 = i9;
                            identityHashMap.put(k1c.f(), new int[]{i5, i10, i3, i3});
                        }
                        i10++;
                        i9 = i3;
                    }
                    k1cVar.j(identityHashMap, k1cVar.b + i9);
                    k1cVar.i();
                } else {
                    TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                    pagetablerow.cells = new ArrayList<>();
                    int max = Math.max(k1cVar.c, 1);
                    for (int i11 = 0; i11 < max; i11++) {
                        pagetablerow.cells.add(k1c.f());
                    }
                    k1cVar.a.rows.add(pagetablerow);
                    k1cVar.i();
                }
                x();
                s(i, 0);
                v();
            }
        }
    }

    public final int l(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        k1c k1cVar = this.J;
        if (k1cVar == null || (indexOf = k1cVar.g.indexOf(pagetablecell)) < 0) {
            return -1;
        }
        return indexOf + 1;
    }

    public final yv9 m(int i) {
        w1a m;
        if (i == 0) {
            return this.r;
        }
        TL_iv.pageTableCell g = g(i);
        if (g == null || (m = this.w.m(g)) == null) {
            return null;
        }
        return m.a;
    }

    public final TL_iv.pageTableCell o(int i, int i2) {
        if (this.J != null) {
            oy9 oy9Var = this.s;
            int left = i - oy9Var.getLeft();
            s1a s1aVar = this.x;
            v1a v1aVar = this.w;
            int scrollX = oy9Var.getScrollX() + ((left - s1aVar.getLeft()) - v1aVar.getLeft());
            int top = ((i2 - oy9Var.getTop()) - s1aVar.getTop()) - v1aVar.getTop();
            for (int i3 = 0; i3 < v1aVar.getChildCount(); i3++) {
                View childAt = v1aVar.getChildAt(i3);
                if (childAt instanceof w1a) {
                    w1a w1aVar = (w1a) childAt;
                    if (scrollX >= w1aVar.getLeft() && scrollX < w1aVar.getRight() && top >= w1aVar.getTop() && top < w1aVar.getBottom()) {
                        return w1aVar.b;
                    }
                }
            }
            return null;
        }
        return null;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.N);
    }

    @Override
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.N);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int i7 = this.c;
        int d = xjf.d(this.a);
        if (!this.H) {
            d = i7;
            i7 = d;
        }
        yv9 yv9Var = this.r;
        int measuredHeight = yv9Var.getMeasuredHeight();
        mm0 mm0Var = this.a;
        int i8 = 0;
        if (mm0Var != null && (i5 = mm0Var.l) > 0) {
            i8 = cm.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        yv9Var.layout(cm.M(16.0f) + d, i8, y40.d(16.0f, i9, cm.M(16.0f) + d), i10);
        int M = cm.M(9.0f) + i10;
        oy9 oy9Var = this.s;
        oy9Var.layout(d, M, i9, oy9Var.getMeasuredHeight() + M);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        int i6 = 0;
        int max = Math.max(0, (size - this.c) - xjf.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (cm.M(16.0f) << 1)), 1073741824);
        yv9 yv9Var = this.r;
        yv9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = yv9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        oy9 oy9Var = this.s;
        oy9Var.measure(makeMeasureSpec2, 0);
        mm0 mm0Var = this.a;
        if (mm0Var == null || (i5 = mm0Var.l) <= 0) {
            i3 = 0;
        } else {
            i3 = cm.M(((i5 - 1) << 4) + 10);
        }
        mm0 mm0Var2 = this.a;
        if (mm0Var2 != null && (i4 = mm0Var2.m) > 0) {
            i6 = cm.M(((i4 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, oy9Var.getMeasuredHeight() + cm.M(9.0f) + i6 + i3 + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.J != null) {
            oy9 oy9Var = this.s;
            int left = i - oy9Var.getLeft();
            s1a s1aVar = this.x;
            v1a v1aVar = this.w;
            int scrollX = oy9Var.getScrollX() + ((left - s1aVar.getLeft()) - v1aVar.getLeft());
            int top = ((i2 - oy9Var.getTop()) - s1aVar.getTop()) - v1aVar.getTop();
            k1c k1cVar = v1aVar.a;
            if (k1cVar != null && top >= (i3 = v1aVar.f[k1cVar.b])) {
                if (top < cm.M(4.0f) + cm.M(16.0f) + i3) {
                    int i4 = 1;
                    if (v1aVar.u()) {
                        int j = v1aVar.j();
                        int q = v1aVar.q();
                        if (j >= 0) {
                            int[] iArr = v1aVar.e;
                            if (scrollX >= iArr[j] && scrollX < iArr[q + 1]) {
                                return j;
                            }
                            return -1;
                        }
                        return -1;
                    }
                    TL_iv.pageTableCell a2 = v1aVar.a();
                    if (a2 != null && (a = v1aVar.a.a(a2)) >= 0) {
                        int i5 = a2.colspan;
                        if (i5 != 0) {
                            i4 = i5;
                        }
                        int[] iArr2 = v1aVar.e;
                        int i6 = iArr2[a];
                        int i7 = iArr2[Math.min(i4 + a, v1aVar.a.c)];
                        if (scrollX >= i6 && scrollX < i7) {
                            return a;
                        }
                        return -1;
                    }
                    return -1;
                }
                return -1;
            }
            return -1;
        }
        return -1;
    }

    public final w1a q(yv9 yv9Var) {
        for (ViewParent parent = yv9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof w1a) {
                return (w1a) parent;
            }
            if (parent == this) {
                return null;
            }
        }
        return null;
    }

    public final int r(int i, int i2) {
        int b;
        if (this.J != null) {
            oy9 oy9Var = this.s;
            int left = i - oy9Var.getLeft();
            s1a s1aVar = this.x;
            v1a v1aVar = this.w;
            int scrollX = oy9Var.getScrollX() + ((left - s1aVar.getLeft()) - v1aVar.getLeft());
            int top = ((i2 - oy9Var.getTop()) - s1aVar.getTop()) - v1aVar.getTop();
            if (v1aVar.a != null && scrollX >= (v1aVar.e[0] - cm.M(16.0f)) - cm.M(4.0f) && scrollX < v1aVar.e[0]) {
                int i3 = 1;
                if (v1aVar.v()) {
                    int k = v1aVar.k();
                    int r = v1aVar.r();
                    if (k >= 0) {
                        int[] iArr = v1aVar.f;
                        if (top >= iArr[k] && top < iArr[r + 1]) {
                            return k;
                        }
                        return -1;
                    }
                    return -1;
                }
                TL_iv.pageTableCell a = v1aVar.a();
                if (a != null && (b = v1aVar.a.b(a)) >= 0) {
                    int i4 = a.rowspan;
                    if (i4 != 0) {
                        i3 = i4;
                    }
                    int[] iArr2 = v1aVar.f;
                    int i5 = iArr2[b];
                    int i6 = iArr2[Math.min(i3 + b, v1aVar.a.b)];
                    if (top >= i5 && top < i6) {
                        return b;
                    }
                    return -1;
                }
                return -1;
            }
            return -1;
        }
        return -1;
    }

    public final void s(int i, int i2) {
        int i3;
        k1c k1cVar = this.J;
        if (k1cVar != null && (i3 = k1cVar.b) != 0 && k1cVar.c != 0) {
            TL_iv.pageTableCell pagetablecell = this.J.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.J.c - 1))];
            if (pagetablecell != null) {
                post(new ay9(this, pagetablecell, (byte) 3));
            }
        }
    }

    public void setCellSelectionListener(q1a q1aVar) {
        this.M = q1aVar;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            v1a v1aVar = this.w;
            if (i < v1aVar.getChildCount()) {
                View childAt = v1aVar.getChildAt(i);
                if (childAt instanceof w1a) {
                    ((w1a) childAt).setLocked(z);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean t() {
        k1c k1cVar = this.J;
        if (k1cVar == null || k1cVar.g.isEmpty()) {
            return false;
        }
        w1a m = this.w.m((TL_iv.pageTableCell) this.J.g.get(0));
        if (m == null) {
            return false;
        }
        yv9 yv9Var = m.a;
        yv9Var.P();
        yv9Var.setSelection(0);
        return true;
    }

    public final boolean u(w1a w1aVar, boolean z) {
        int indexOf;
        int i;
        k1c k1cVar = this.J;
        if (k1cVar != null && (indexOf = k1cVar.g.indexOf(w1aVar.b)) >= 0) {
            if (z) {
                i = indexOf - 1;
            } else {
                i = indexOf + 1;
            }
            if (i >= 0 && i < this.J.g.size()) {
                w1a m = this.w.m((TL_iv.pageTableCell) this.J.g.get(i));
                if (m != null) {
                    yv9 yv9Var = m.a;
                    yv9Var.P();
                    yv9Var.setSelection(yv9Var.length());
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final void updateColors() {
        v1a v1aVar;
        yv9 yv9Var = this.r;
        yv9Var.updateColors();
        int i = j6c.A6;
        f6c f6cVar = this.n;
        int u0 = j6c.u0(i, f6cVar);
        yv9Var.setTextColor(u0);
        yv9Var.setHintTextColor(j6c.p1(0.35f, u0));
        int i2 = 0;
        while (true) {
            v1aVar = this.w;
            if (i2 >= v1aVar.getChildCount()) {
                break;
            }
            View childAt = v1aVar.getChildAt(i2);
            if (childAt instanceof w1a) {
                ((w1a) childAt).a.updateColors();
            }
            i2++;
        }
        v1aVar.b();
        try {
            if (getBackground() instanceof qw9) {
                ((qw9) getBackground()).a(j6c.u0(j6c.X5, f6cVar));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void v() {
        z();
        q1a q1aVar = this.M;
        if (q1aVar != null) {
            ky9 ky9Var = ((jx9) q1aVar).a;
            if (this == ky9Var.u4) {
                if (this.L.isEmpty()) {
                    ky9Var.P2();
                } else if (!ky9Var.N3) {
                    ky9Var.O4(this);
                }
            }
        }
    }

    public final void w() {
        mm0 mm0Var = this.a;
        if (mm0Var != null) {
            TL_iv.PageBlock pageBlock = mm0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = i2a.f(this.r.getText());
            }
        }
    }

    public final void x() {
        v1a v1aVar = this.w;
        v1aVar.s();
        v1aVar.requestLayout();
        v1aVar.invalidate();
        A();
        rx9 rx9Var = this.I;
        if (rx9Var != null && this.a != null) {
            rx9Var.a();
        }
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        k1c k1cVar = this.J;
        if (k1cVar != null && pagetablecell != null) {
            int b = k1cVar.b(pagetablecell);
            int a = this.J.a(pagetablecell);
            int b2 = this.J.b(pagetablecell2);
            int a2 = this.J.a(pagetablecell2);
            if (b >= 0 && a >= 0 && b2 >= 0 && a2 >= 0) {
                int min = Math.min(b, b2);
                int min2 = Math.min(a, a2);
                int i2 = this.J.b - 1;
                int i3 = pagetablecell.rowspan;
                if (i3 == 0) {
                    i3 = 1;
                }
                int i4 = (b + i3) - 1;
                int i5 = pagetablecell2.rowspan;
                if (i5 == 0) {
                    i5 = 1;
                }
                int min3 = Math.min(i2, Math.max(i4, (b2 + i5) - 1));
                int i6 = this.J.c - 1;
                int i7 = pagetablecell.colspan;
                if (i7 == 0) {
                    i7 = 1;
                }
                int i8 = (a + i7) - 1;
                int i9 = pagetablecell2.colspan;
                if (i9 == 0) {
                    i9 = 1;
                }
                int min4 = Math.min(i6, Math.max(i8, (a2 + i9) - 1));
                while (true) {
                    boolean z = false;
                    i = min;
                    while (min <= min3) {
                        int i10 = min2;
                        while (min2 <= min4) {
                            k1c k1cVar2 = this.J;
                            TL_iv.pageTableCell pagetablecell3 = k1cVar2.d[min][min2];
                            int i11 = k1cVar2.e[min][min2];
                            int i12 = k1cVar2.f[min][min2];
                            int min5 = Math.min(k1cVar2.b - 1, (k1c.o(pagetablecell3) + i11) - 1);
                            int i13 = this.J.c - 1;
                            int i14 = pagetablecell3.colspan;
                            if (i14 == 0) {
                                i14 = 1;
                            }
                            int min6 = Math.min(i13, (i14 + i12) - 1);
                            if (i11 < i) {
                                z = true;
                                i = i11;
                            }
                            if (i12 < i10) {
                                z = true;
                                i10 = i12;
                            }
                            if (min5 > min3) {
                                min3 = min5;
                                z = true;
                            }
                            if (min6 > min4) {
                                min4 = min6;
                                z = true;
                            }
                            min2++;
                        }
                        min++;
                        min2 = i10;
                    }
                    if (!z) {
                        break;
                    }
                    min = i;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                while (i <= min3) {
                    for (int i15 = min2; i15 <= min4; i15++) {
                        linkedHashSet.add(this.J.d[i][i15]);
                    }
                    i++;
                }
                LinkedHashSet linkedHashSet2 = this.L;
                if (!linkedHashSet2.equals(linkedHashSet)) {
                    linkedHashSet2.clear();
                    linkedHashSet2.addAll(linkedHashSet);
                    this.w.invalidate();
                    v();
                }
            }
        }
    }

    public final void z() {
        float M;
        if (this.L.isEmpty() && !this.w.hasFocus()) {
            M = 0.0f;
        } else {
            M = cm.M(1.0f);
        }
        setTranslationZ(M);
        invalidate();
        this.s.invalidate();
        ViewParent parent = getParent();
        if (parent instanceof View) {
            ((View) parent).invalidate();
        }
    }
}
