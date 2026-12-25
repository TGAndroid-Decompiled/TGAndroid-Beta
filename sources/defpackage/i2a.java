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
public final class i2a extends lv9 implements w6c, e5c {
    public boolean H;
    public hy9 I;
    public f2c J;
    public boolean K;
    public final LinkedHashSet L;
    public f2a M;
    public final ib2 N;
    public final z6c n;
    public final pw9 r;
    public final ez9 s;
    public final k2a w;
    public final h2a x;
    public final ArrayList y;

    public i2a(Context context, z6c z6cVar) {
        super(context);
        this.y = new ArrayList();
        this.L = new LinkedHashSet();
        this.N = new ib2(this, (byte) 4);
        this.n = z6cVar;
        setClipChildren(false);
        setClipToPadding(false);
        pw9 pw9Var = new pw9(context, z6cVar);
        this.r = pw9Var;
        pw9Var.setAllowNewlines(false);
        pw9Var.setInputType(147457);
        pw9Var.setGravity(49);
        pw9Var.setTextSize(1, Math.max(8, xwa.S0 - 2));
        pw9Var.setIncludeFontPadding(false);
        pw9Var.setMinHeight(0);
        pw9Var.setBackground(null);
        pw9Var.setPadding(cn.M(2.0f), cn.M(4.0f), cn.M(2.0f), 0);
        pw9Var.setHint(uo6.M0(2131753942, null));
        pw9Var.setCenterEmptyHint(true);
        pw9Var.setListener(new ef9(this, (byte) 8));
        pw9Var.setDelegate(new zj9(this, (byte) 12));
        addView(pw9Var);
        ez9 ez9Var = new ez9(this, context, (byte) 1);
        this.s = ez9Var;
        ez9Var.setClipChildren(false);
        ez9Var.setClipToPadding(false);
        ez9Var.setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        addView(ez9Var, eff.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        k2a k2aVar = new k2a(context, z6cVar);
        this.w = k2aVar;
        h2a h2aVar = new h2a(this, context);
        this.x = h2aVar;
        h2aVar.addView(k2aVar);
        ez9Var.addView(h2aVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            k2a k2aVar = this.w;
            if (i < k2aVar.getChildCount()) {
                View childAt = k2aVar.getChildAt(i);
                if (childAt instanceof l2a) {
                    l2a l2aVar = (l2a) childAt;
                    pw9 pw9Var = l2aVar.a;
                    pw9Var.setListener(new c2a(this, l2aVar));
                    pw9Var.setDelegate(new nk8(this, l2aVar, (byte) 28));
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        f5c f5cVar;
        super.dispatchDraw(canvas);
        if (this.J != null) {
            hy9 hy9Var = this.I;
            if (hy9Var != null) {
                f5cVar = hy9Var.a.getTextSelectionHelper();
            } else {
                f5cVar = null;
            }
            if (f5cVar != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                g(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    p5c p5cVar = (p5c) arrayList.get(i);
                    canvas.save();
                    canvas.translate(p5cVar.getX(), p5cVar.getY());
                    f5cVar.Y(canvas, this, i);
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public final void e(int i) {
        requestLayout();
    }

    @Override
    public final void g(ArrayList arrayList) {
        pw9 pw9Var;
        Layout layout;
        if (this.J != null) {
            pw9 pw9Var2 = this.r;
            Layout layout2 = pw9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new d2a(this, layout2, pw9Var2.getPaddingLeft() + pw9Var2.getLeft(), pw9Var2.getPaddingTop() + pw9Var2.getTop()));
            }
            int size = this.J.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.J.g.get(i);
                k2a k2aVar = this.w;
                l2a m = k2aVar.m(pagetablecell);
                if (m != null && (layout = (pw9Var = m.a).getLayout()) != null) {
                    ez9 ez9Var = this.s;
                    int left = ez9Var.getLeft();
                    h2a h2aVar = this.x;
                    int paddingLeft = pw9Var.getPaddingLeft() + pw9Var.getLeft() + m.getLeft() + ((k2aVar.getLeft() + (h2aVar.getLeft() + left)) - ez9Var.getScrollX());
                    int top = ez9Var.getTop();
                    arrayList.add(new e2a(layout, paddingLeft, pw9Var.getPaddingTop() + pw9Var.getTop() + m.getTop() + k2aVar.getTop() + h2aVar.getTop() + top, this.J.b(pagetablecell) + 10, pagetablecell));
                }
            }
        }
    }

    public k2a getGrid() {
        return this.w;
    }

    public f2c getModel() {
        return this.J;
    }

    public mn0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.L;
    }

    public pw9 getTitleEditText() {
        return this.r;
    }

    public final TL_iv.pageTableCell h(int i) {
        int i2;
        f2c f2cVar = this.J;
        if (f2cVar == null || i <= 0 || i - 1 >= f2cVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.J.g.get(i2);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        k2a k2aVar = this.w;
        if (k2aVar != null) {
            k2aVar.invalidate();
        }
    }

    public final void j(boolean z) {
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
                        i = Math.max(i, f2c.n(pagetablecell) + this.J.a(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                f2c f2cVar = this.J;
                if (f2cVar.b != 0 && (i2 = f2cVar.c) != 0) {
                    if (i < 0) {
                        i3 = 0;
                    } else {
                        i3 = i;
                    }
                    if (i3 <= i2) {
                        i2 = i3;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[f2cVar.b];
                    ArrayList arrayList = f2cVar.g;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = f2cVar.b(pagetablecell2);
                        int a = f2cVar.a(pagetablecell2);
                        int o = f2c.o(pagetablecell2);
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
                            for (int i9 = b; i9 < b + o && i9 < f2cVar.b; i9++) {
                                zArr[i9] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{b, i6, o, i8});
                    }
                    int i10 = 1;
                    int i11 = 0;
                    while (true) {
                        i4 = f2cVar.b;
                        if (i11 >= i4) {
                            break;
                        }
                        if (zArr[i11]) {
                            i5 = i10;
                        } else {
                            i5 = i10;
                            identityHashMap.put(f2c.f(), new int[]{i11, i2, i5, i5});
                        }
                        i11++;
                        i10 = i5;
                    }
                    f2cVar.j(identityHashMap, i4);
                    f2cVar.i();
                } else {
                    TL_iv.pageBlockTable pageblocktable = f2cVar.a;
                    if (pageblocktable.rows.isEmpty()) {
                        TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                        ArrayList<TL_iv.pageTableCell> arrayList2 = new ArrayList<>();
                        pagetablerow.cells = arrayList2;
                        arrayList2.add(f2c.f());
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
                            arrayList4.add(f2c.f());
                        }
                    }
                    f2cVar.i();
                }
                x();
                s(0, i);
                v();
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
                        i = Math.max(i, f2c.o(pagetablecell) + this.J.b(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                f2c f2cVar = this.J;
                int i5 = f2cVar.b;
                if (i5 != 0 && f2cVar.c != 0) {
                    if (i < 0) {
                        i2 = 0;
                    } else {
                        i2 = i;
                    }
                    if (i2 <= i5) {
                        i5 = i2;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[f2cVar.c];
                    ArrayList arrayList = f2cVar.g;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = f2cVar.b(pagetablecell2);
                        int a = f2cVar.a(pagetablecell2);
                        int o = f2c.o(pagetablecell2);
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
                            for (int i8 = a; i8 < a + i7 && i8 < f2cVar.c; i8++) {
                                zArr[i8] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{i4, a, o, i7});
                    }
                    int i9 = 1;
                    int i10 = 0;
                    while (i10 < f2cVar.c) {
                        if (zArr[i10]) {
                            i3 = i9;
                        } else {
                            i3 = i9;
                            identityHashMap.put(f2c.f(), new int[]{i5, i10, i3, i3});
                        }
                        i10++;
                        i9 = i3;
                    }
                    f2cVar.j(identityHashMap, f2cVar.b + i9);
                    f2cVar.i();
                } else {
                    TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                    pagetablerow.cells = new ArrayList<>();
                    int max = Math.max(f2cVar.c, 1);
                    for (int i11 = 0; i11 < max; i11++) {
                        pagetablerow.cells.add(f2c.f());
                    }
                    f2cVar.a.rows.add(pagetablerow);
                    f2cVar.i();
                }
                x();
                s(i, 0);
                v();
            }
        }
    }

    public final int l(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        f2c f2cVar = this.J;
        if (f2cVar == null || (indexOf = f2cVar.g.indexOf(pagetablecell)) < 0) {
            return -1;
        }
        return indexOf + 1;
    }

    public final pw9 m(int i) {
        l2a m;
        if (i == 0) {
            return this.r;
        }
        TL_iv.pageTableCell h = h(i);
        if (h == null || (m = this.w.m(h)) == null) {
            return null;
        }
        return m.a;
    }

    public final TL_iv.pageTableCell o(int i, int i2) {
        if (this.J != null) {
            ez9 ez9Var = this.s;
            int left = i - ez9Var.getLeft();
            h2a h2aVar = this.x;
            k2a k2aVar = this.w;
            int scrollX = ez9Var.getScrollX() + ((left - h2aVar.getLeft()) - k2aVar.getLeft());
            int top = ((i2 - ez9Var.getTop()) - h2aVar.getTop()) - k2aVar.getTop();
            for (int i3 = 0; i3 < k2aVar.getChildCount(); i3++) {
                View childAt = k2aVar.getChildAt(i3);
                if (childAt instanceof l2a) {
                    l2a l2aVar = (l2a) childAt;
                    if (scrollX >= l2aVar.getLeft() && scrollX < l2aVar.getRight() && top >= l2aVar.getTop() && top < l2aVar.getBottom()) {
                        return l2aVar.b;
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
        int d = clf.d(this.a);
        if (!this.H) {
            d = i7;
            i7 = d;
        }
        pw9 pw9Var = this.r;
        int measuredHeight = pw9Var.getMeasuredHeight();
        mn0 mn0Var = this.a;
        int i8 = 0;
        if (mn0Var != null && (i5 = mn0Var.l) > 0) {
            i8 = cn.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        pw9Var.layout(cn.M(16.0f) + d, i8, y50.d(16.0f, i9, cn.M(16.0f) + d), i10);
        int M = cn.M(9.0f) + i10;
        ez9 ez9Var = this.s;
        ez9Var.layout(d, M, i9, ez9Var.getMeasuredHeight() + M);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        int i6 = 0;
        int max = Math.max(0, (size - this.c) - clf.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (cn.M(16.0f) << 1)), 1073741824);
        pw9 pw9Var = this.r;
        pw9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = pw9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        ez9 ez9Var = this.s;
        ez9Var.measure(makeMeasureSpec2, 0);
        mn0 mn0Var = this.a;
        if (mn0Var == null || (i5 = mn0Var.l) <= 0) {
            i3 = 0;
        } else {
            i3 = cn.M(((i5 - 1) << 4) + 10);
        }
        mn0 mn0Var2 = this.a;
        if (mn0Var2 != null && (i4 = mn0Var2.m) > 0) {
            i6 = cn.M(((i4 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, ez9Var.getMeasuredHeight() + cn.M(9.0f) + i6 + i3 + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.J != null) {
            ez9 ez9Var = this.s;
            int left = i - ez9Var.getLeft();
            h2a h2aVar = this.x;
            k2a k2aVar = this.w;
            int scrollX = ez9Var.getScrollX() + ((left - h2aVar.getLeft()) - k2aVar.getLeft());
            int top = ((i2 - ez9Var.getTop()) - h2aVar.getTop()) - k2aVar.getTop();
            f2c f2cVar = k2aVar.a;
            if (f2cVar != null && top >= (i3 = k2aVar.f[f2cVar.b])) {
                if (top < cn.M(4.0f) + cn.M(16.0f) + i3) {
                    int i4 = 1;
                    if (k2aVar.u()) {
                        int j = k2aVar.j();
                        int q = k2aVar.q();
                        if (j >= 0) {
                            int[] iArr = k2aVar.e;
                            if (scrollX >= iArr[j] && scrollX < iArr[q + 1]) {
                                return j;
                            }
                            return -1;
                        }
                        return -1;
                    }
                    TL_iv.pageTableCell a2 = k2aVar.a();
                    if (a2 != null && (a = k2aVar.a.a(a2)) >= 0) {
                        int i5 = a2.colspan;
                        if (i5 != 0) {
                            i4 = i5;
                        }
                        int[] iArr2 = k2aVar.e;
                        int i6 = iArr2[a];
                        int i7 = iArr2[Math.min(i4 + a, k2aVar.a.c)];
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

    public final l2a q(pw9 pw9Var) {
        for (ViewParent parent = pw9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof l2a) {
                return (l2a) parent;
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
            ez9 ez9Var = this.s;
            int left = i - ez9Var.getLeft();
            h2a h2aVar = this.x;
            k2a k2aVar = this.w;
            int scrollX = ez9Var.getScrollX() + ((left - h2aVar.getLeft()) - k2aVar.getLeft());
            int top = ((i2 - ez9Var.getTop()) - h2aVar.getTop()) - k2aVar.getTop();
            if (k2aVar.a != null && scrollX >= (k2aVar.e[0] - cn.M(16.0f)) - cn.M(4.0f) && scrollX < k2aVar.e[0]) {
                int i3 = 1;
                if (k2aVar.v()) {
                    int k = k2aVar.k();
                    int r = k2aVar.r();
                    if (k >= 0) {
                        int[] iArr = k2aVar.f;
                        if (top >= iArr[k] && top < iArr[r + 1]) {
                            return k;
                        }
                        return -1;
                    }
                    return -1;
                }
                TL_iv.pageTableCell a = k2aVar.a();
                if (a != null && (b = k2aVar.a.b(a)) >= 0) {
                    int i4 = a.rowspan;
                    if (i4 != 0) {
                        i3 = i4;
                    }
                    int[] iArr2 = k2aVar.f;
                    int i5 = iArr2[b];
                    int i6 = iArr2[Math.min(i3 + b, k2aVar.a.b)];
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
        f2c f2cVar = this.J;
        if (f2cVar != null && (i3 = f2cVar.b) != 0 && f2cVar.c != 0) {
            TL_iv.pageTableCell pagetablecell = this.J.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.J.c - 1))];
            if (pagetablecell != null) {
                post(new qy9(this, pagetablecell, (byte) 3));
            }
        }
    }

    public void setCellSelectionListener(f2a f2aVar) {
        this.M = f2aVar;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            k2a k2aVar = this.w;
            if (i < k2aVar.getChildCount()) {
                View childAt = k2aVar.getChildAt(i);
                if (childAt instanceof l2a) {
                    ((l2a) childAt).setLocked(z);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean t() {
        f2c f2cVar = this.J;
        if (f2cVar == null || f2cVar.g.isEmpty()) {
            return false;
        }
        l2a m = this.w.m((TL_iv.pageTableCell) this.J.g.get(0));
        if (m == null) {
            return false;
        }
        pw9 pw9Var = m.a;
        pw9Var.P();
        pw9Var.setSelection(0);
        return true;
    }

    public final boolean u(l2a l2aVar, boolean z) {
        int indexOf;
        int i;
        f2c f2cVar = this.J;
        if (f2cVar != null && (indexOf = f2cVar.g.indexOf(l2aVar.b)) >= 0) {
            if (z) {
                i = indexOf - 1;
            } else {
                i = indexOf + 1;
            }
            if (i >= 0 && i < this.J.g.size()) {
                l2a m = this.w.m((TL_iv.pageTableCell) this.J.g.get(i));
                if (m != null) {
                    pw9 pw9Var = m.a;
                    pw9Var.P();
                    pw9Var.setSelection(pw9Var.length());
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
        k2a k2aVar;
        pw9 pw9Var = this.r;
        pw9Var.updateColors();
        int i = d7c.A6;
        z6c z6cVar = this.n;
        int u0 = d7c.u0(i, z6cVar);
        pw9Var.setTextColor(u0);
        pw9Var.setHintTextColor(d7c.q1(0.35f, u0));
        int i2 = 0;
        while (true) {
            k2aVar = this.w;
            if (i2 >= k2aVar.getChildCount()) {
                break;
            }
            View childAt = k2aVar.getChildAt(i2);
            if (childAt instanceof l2a) {
                ((l2a) childAt).a.updateColors();
            }
            i2++;
        }
        k2aVar.b();
        try {
            if (getBackground() instanceof hx9) {
                ((hx9) getBackground()).a(d7c.u0(d7c.X5, z6cVar));
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void v() {
        z();
        f2a f2aVar = this.M;
        if (f2aVar != null) {
            az9 az9Var = ((ay9) f2aVar).a;
            if (this == az9Var.t4) {
                if (this.L.isEmpty()) {
                    az9Var.R2();
                } else if (!az9Var.M3) {
                    az9Var.Q4(this);
                }
            }
        }
    }

    public final void w() {
        mn0 mn0Var = this.a;
        if (mn0Var != null) {
            TL_iv.PageBlock pageBlock = mn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = x2a.f(this.r.getText());
            }
        }
    }

    public final void x() {
        k2a k2aVar = this.w;
        k2aVar.s();
        k2aVar.requestLayout();
        k2aVar.invalidate();
        A();
        hy9 hy9Var = this.I;
        if (hy9Var != null && this.a != null) {
            hy9Var.a();
        }
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        f2c f2cVar = this.J;
        if (f2cVar != null && pagetablecell != null) {
            int b = f2cVar.b(pagetablecell);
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
                            f2c f2cVar2 = this.J;
                            TL_iv.pageTableCell pagetablecell3 = f2cVar2.d[min][min2];
                            int i11 = f2cVar2.e[min][min2];
                            int i12 = f2cVar2.f[min][min2];
                            int min5 = Math.min(f2cVar2.b - 1, (f2c.o(pagetablecell3) + i11) - 1);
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
            M = cn.M(1.0f);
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
