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
public final class c3a extends fw9 implements hrd, ppd {
    public boolean H;
    public cz9 I;
    public qmd J;
    public boolean K;
    public final LinkedHashSet L;
    public z2a M;
    public final db2 N;
    public final krd n;
    public final ix9 r;
    public final yz9 s;
    public final e3a w;
    public final b3a x;
    public final ArrayList y;

    public c3a(Context context, krd krdVar) {
        super(context);
        this.y = new ArrayList();
        this.L = new LinkedHashSet();
        this.N = new db2(this, (byte) 4);
        this.n = krdVar;
        setClipChildren(false);
        setClipToPadding(false);
        ix9 ix9Var = new ix9(context, krdVar);
        this.r = ix9Var;
        ix9Var.setAllowNewlines(false);
        ix9Var.setInputType(147457);
        ix9Var.setGravity(49);
        ix9Var.setTextSize(1, Math.max(8, pxa.S0 - 2));
        ix9Var.setIncludeFontPadding(false);
        ix9Var.setMinHeight(0);
        ix9Var.setBackground(null);
        ix9Var.setPadding(an.M(2.0f), an.M(4.0f), an.M(2.0f), 0);
        ix9Var.setHint(qo6.M0(2131753942, null));
        ix9Var.setCenterEmptyHint(true);
        ix9Var.setListener(new kc5(this, (byte) 29));
        ix9Var.setDelegate(new ui9(this, (byte) 14));
        addView(ix9Var);
        yz9 yz9Var = new yz9(this, context, (byte) 1);
        this.s = yz9Var;
        yz9Var.setClipChildren(false);
        yz9Var.setClipToPadding(false);
        yz9Var.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
        addView(yz9Var, tzg.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        e3a e3aVar = new e3a(context, krdVar);
        this.w = e3aVar;
        b3a b3aVar = new b3a(this, context);
        this.x = b3aVar;
        b3aVar.addView(e3aVar);
        yz9Var.addView(b3aVar, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            e3a e3aVar = this.w;
            if (i < e3aVar.getChildCount()) {
                View childAt = e3aVar.getChildAt(i);
                if (childAt instanceof f3a) {
                    f3a f3aVar = (f3a) childAt;
                    ix9 ix9Var = f3aVar.a;
                    ix9Var.setListener(new w2a(this, f3aVar));
                    ix9Var.setDelegate(new il8(this, f3aVar, (byte) 29));
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        qpd qpdVar;
        super.dispatchDraw(canvas);
        if (this.J != null) {
            cz9 cz9Var = this.I;
            if (cz9Var != null) {
                qpdVar = cz9Var.a.getTextSelectionHelper();
            } else {
                qpdVar = null;
            }
            if (qpdVar != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                g(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    aqd aqdVar = (aqd) arrayList.get(i);
                    canvas.save();
                    canvas.translate(aqdVar.getX(), aqdVar.getY());
                    qpdVar.Y(canvas, this, i);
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
        ix9 ix9Var;
        Layout layout;
        if (this.J != null) {
            ix9 ix9Var2 = this.r;
            Layout layout2 = ix9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new x2a(this, layout2, ix9Var2.getPaddingLeft() + ix9Var2.getLeft(), ix9Var2.getPaddingTop() + ix9Var2.getTop()));
            }
            int size = this.J.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.J.g.get(i);
                e3a e3aVar = this.w;
                f3a m = e3aVar.m(pagetablecell);
                if (m != null && (layout = (ix9Var = m.a).getLayout()) != null) {
                    yz9 yz9Var = this.s;
                    int left = yz9Var.getLeft();
                    b3a b3aVar = this.x;
                    int paddingLeft = ix9Var.getPaddingLeft() + ix9Var.getLeft() + m.getLeft() + ((e3aVar.getLeft() + (b3aVar.getLeft() + left)) - yz9Var.getScrollX());
                    int top = yz9Var.getTop();
                    arrayList.add(new y2a(layout, paddingLeft, ix9Var.getPaddingTop() + ix9Var.getTop() + m.getTop() + e3aVar.getTop() + b3aVar.getTop() + top, this.J.b(pagetablecell) + 10, pagetablecell));
                }
            }
        }
    }

    public e3a getGrid() {
        return this.w;
    }

    public qmd getModel() {
        return this.J;
    }

    public jn0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.L;
    }

    public ix9 getTitleEditText() {
        return this.r;
    }

    public final TL_iv.pageTableCell h(int i) {
        int i2;
        qmd qmdVar = this.J;
        if (qmdVar == null || i <= 0 || i - 1 >= qmdVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.J.g.get(i2);
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        e3a e3aVar = this.w;
        if (e3aVar != null) {
            e3aVar.invalidate();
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
                        i = Math.max(i, qmd.n(pagetablecell) + this.J.a(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                qmd qmdVar = this.J;
                if (qmdVar.b != 0 && (i2 = qmdVar.c) != 0) {
                    if (i < 0) {
                        i3 = 0;
                    } else {
                        i3 = i;
                    }
                    if (i3 <= i2) {
                        i2 = i3;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[qmdVar.b];
                    ArrayList arrayList = qmdVar.g;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = qmdVar.b(pagetablecell2);
                        int a = qmdVar.a(pagetablecell2);
                        int o = qmd.o(pagetablecell2);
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
                            for (int i9 = b; i9 < b + o && i9 < qmdVar.b; i9++) {
                                zArr[i9] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{b, i6, o, i8});
                    }
                    int i10 = 1;
                    int i11 = 0;
                    while (true) {
                        i4 = qmdVar.b;
                        if (i11 >= i4) {
                            break;
                        }
                        if (zArr[i11]) {
                            i5 = i10;
                        } else {
                            i5 = i10;
                            identityHashMap.put(qmd.f(), new int[]{i11, i2, i5, i5});
                        }
                        i11++;
                        i10 = i5;
                    }
                    qmdVar.j(identityHashMap, i4);
                    qmdVar.i();
                } else {
                    TL_iv.pageBlockTable pageblocktable = qmdVar.a;
                    if (pageblocktable.rows.isEmpty()) {
                        l6c l6cVar = new l6c();
                        ArrayList<TL_iv.pageTableCell> arrayList2 = new ArrayList<>();
                        l6cVar.cells = arrayList2;
                        arrayList2.add(qmd.f());
                        pageblocktable.rows.add(l6cVar);
                    } else {
                        ArrayList<l6c> arrayList3 = pageblocktable.rows;
                        int size2 = arrayList3.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            l6c l6cVar2 = arrayList3.get(i12);
                            i12++;
                            l6c l6cVar3 = l6cVar2;
                            ArrayList<TL_iv.pageTableCell> arrayList4 = l6cVar3.cells;
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList<>();
                                l6cVar3.cells = arrayList4;
                            }
                            arrayList4.add(qmd.f());
                        }
                    }
                    qmdVar.i();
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
                        i = Math.max(i, qmd.o(pagetablecell) + this.J.b(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                qmd qmdVar = this.J;
                int i5 = qmdVar.b;
                if (i5 != 0 && qmdVar.c != 0) {
                    if (i < 0) {
                        i2 = 0;
                    } else {
                        i2 = i;
                    }
                    if (i2 <= i5) {
                        i5 = i2;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[qmdVar.c];
                    ArrayList arrayList = qmdVar.g;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = qmdVar.b(pagetablecell2);
                        int a = qmdVar.a(pagetablecell2);
                        int o = qmd.o(pagetablecell2);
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
                            for (int i8 = a; i8 < a + i7 && i8 < qmdVar.c; i8++) {
                                zArr[i8] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{i4, a, o, i7});
                    }
                    int i9 = 1;
                    int i10 = 0;
                    while (i10 < qmdVar.c) {
                        if (zArr[i10]) {
                            i3 = i9;
                        } else {
                            i3 = i9;
                            identityHashMap.put(qmd.f(), new int[]{i5, i10, i3, i3});
                        }
                        i10++;
                        i9 = i3;
                    }
                    qmdVar.j(identityHashMap, qmdVar.b + i9);
                    qmdVar.i();
                } else {
                    l6c l6cVar = new l6c();
                    l6cVar.cells = new ArrayList<>();
                    int max = Math.max(qmdVar.c, 1);
                    for (int i11 = 0; i11 < max; i11++) {
                        l6cVar.cells.add(qmd.f());
                    }
                    qmdVar.a.rows.add(l6cVar);
                    qmdVar.i();
                }
                x();
                s(i, 0);
                v();
            }
        }
    }

    public final int l(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        qmd qmdVar = this.J;
        if (qmdVar == null || (indexOf = qmdVar.g.indexOf(pagetablecell)) < 0) {
            return -1;
        }
        return indexOf + 1;
    }

    public final ix9 m(int i) {
        f3a m;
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
            yz9 yz9Var = this.s;
            int left = i - yz9Var.getLeft();
            b3a b3aVar = this.x;
            e3a e3aVar = this.w;
            int scrollX = yz9Var.getScrollX() + ((left - b3aVar.getLeft()) - e3aVar.getLeft());
            int top = ((i2 - yz9Var.getTop()) - b3aVar.getTop()) - e3aVar.getTop();
            for (int i3 = 0; i3 < e3aVar.getChildCount(); i3++) {
                View childAt = e3aVar.getChildAt(i3);
                if (childAt instanceof f3a) {
                    f3a f3aVar = (f3a) childAt;
                    if (scrollX >= f3aVar.getLeft() && scrollX < f3aVar.getRight() && top >= f3aVar.getTop() && top < f3aVar.getBottom()) {
                        return f3aVar.b;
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
        int d = r5h.d(this.a);
        if (!this.H) {
            d = i7;
            i7 = d;
        }
        ix9 ix9Var = this.r;
        int measuredHeight = ix9Var.getMeasuredHeight();
        jn0 jn0Var = this.a;
        int i8 = 0;
        if (jn0Var != null && (i5 = jn0Var.l) > 0) {
            i8 = an.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        ix9Var.layout(an.M(16.0f) + d, i8, w50.d(16.0f, i9, an.M(16.0f) + d), i10);
        int M = an.M(9.0f) + i10;
        yz9 yz9Var = this.s;
        yz9Var.layout(d, M, i9, yz9Var.getMeasuredHeight() + M);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        int i6 = 0;
        int max = Math.max(0, (size - this.c) - r5h.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (an.M(16.0f) << 1)), 1073741824);
        ix9 ix9Var = this.r;
        ix9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = ix9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        yz9 yz9Var = this.s;
        yz9Var.measure(makeMeasureSpec2, 0);
        jn0 jn0Var = this.a;
        if (jn0Var == null || (i5 = jn0Var.l) <= 0) {
            i3 = 0;
        } else {
            i3 = an.M(((i5 - 1) << 4) + 10);
        }
        jn0 jn0Var2 = this.a;
        if (jn0Var2 != null && (i4 = jn0Var2.m) > 0) {
            i6 = an.M(((i4 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, yz9Var.getMeasuredHeight() + an.M(9.0f) + i6 + i3 + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.J != null) {
            yz9 yz9Var = this.s;
            int left = i - yz9Var.getLeft();
            b3a b3aVar = this.x;
            e3a e3aVar = this.w;
            int scrollX = yz9Var.getScrollX() + ((left - b3aVar.getLeft()) - e3aVar.getLeft());
            int top = ((i2 - yz9Var.getTop()) - b3aVar.getTop()) - e3aVar.getTop();
            qmd qmdVar = e3aVar.a;
            if (qmdVar != null && top >= (i3 = e3aVar.f[qmdVar.b])) {
                if (top < an.M(4.0f) + an.M(16.0f) + i3) {
                    int i4 = 1;
                    if (e3aVar.u()) {
                        int j = e3aVar.j();
                        int q = e3aVar.q();
                        if (j >= 0) {
                            int[] iArr = e3aVar.e;
                            if (scrollX >= iArr[j] && scrollX < iArr[q + 1]) {
                                return j;
                            }
                            return -1;
                        }
                        return -1;
                    }
                    TL_iv.pageTableCell a2 = e3aVar.a();
                    if (a2 != null && (a = e3aVar.a.a(a2)) >= 0) {
                        int i5 = a2.colspan;
                        if (i5 != 0) {
                            i4 = i5;
                        }
                        int[] iArr2 = e3aVar.e;
                        int i6 = iArr2[a];
                        int i7 = iArr2[Math.min(i4 + a, e3aVar.a.c)];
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

    public final f3a q(ix9 ix9Var) {
        for (ViewParent parent = ix9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof f3a) {
                return (f3a) parent;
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
            yz9 yz9Var = this.s;
            int left = i - yz9Var.getLeft();
            b3a b3aVar = this.x;
            e3a e3aVar = this.w;
            int scrollX = yz9Var.getScrollX() + ((left - b3aVar.getLeft()) - e3aVar.getLeft());
            int top = ((i2 - yz9Var.getTop()) - b3aVar.getTop()) - e3aVar.getTop();
            if (e3aVar.a != null && scrollX >= (e3aVar.e[0] - an.M(16.0f)) - an.M(4.0f) && scrollX < e3aVar.e[0]) {
                int i3 = 1;
                if (e3aVar.v()) {
                    int k = e3aVar.k();
                    int r = e3aVar.r();
                    if (k >= 0) {
                        int[] iArr = e3aVar.f;
                        if (top >= iArr[k] && top < iArr[r + 1]) {
                            return k;
                        }
                        return -1;
                    }
                    return -1;
                }
                TL_iv.pageTableCell a = e3aVar.a();
                if (a != null && (b = e3aVar.a.b(a)) >= 0) {
                    int i4 = a.rowspan;
                    if (i4 != 0) {
                        i3 = i4;
                    }
                    int[] iArr2 = e3aVar.f;
                    int i5 = iArr2[b];
                    int i6 = iArr2[Math.min(i3 + b, e3aVar.a.b)];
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
        qmd qmdVar = this.J;
        if (qmdVar != null && (i3 = qmdVar.b) != 0 && qmdVar.c != 0) {
            TL_iv.pageTableCell pagetablecell = this.J.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.J.c - 1))];
            if (pagetablecell != null) {
                post(new wy9(this, pagetablecell, (byte) 5));
            }
        }
    }

    public void setCellSelectionListener(z2a z2aVar) {
        this.M = z2aVar;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            e3a e3aVar = this.w;
            if (i < e3aVar.getChildCount()) {
                View childAt = e3aVar.getChildAt(i);
                if (childAt instanceof f3a) {
                    ((f3a) childAt).setLocked(z);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean t() {
        qmd qmdVar = this.J;
        if (qmdVar == null || qmdVar.g.isEmpty()) {
            return false;
        }
        f3a m = this.w.m((TL_iv.pageTableCell) this.J.g.get(0));
        if (m == null) {
            return false;
        }
        ix9 ix9Var = m.a;
        ix9Var.P();
        ix9Var.setSelection(0);
        return true;
    }

    public final boolean u(f3a f3aVar, boolean z) {
        int indexOf;
        int i;
        qmd qmdVar = this.J;
        if (qmdVar != null && (indexOf = qmdVar.g.indexOf(f3aVar.b)) >= 0) {
            if (z) {
                i = indexOf - 1;
            } else {
                i = indexOf + 1;
            }
            if (i >= 0 && i < this.J.g.size()) {
                f3a m = this.w.m((TL_iv.pageTableCell) this.J.g.get(i));
                if (m != null) {
                    ix9 ix9Var = m.a;
                    ix9Var.P();
                    ix9Var.setSelection(ix9Var.length());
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
        e3a e3aVar;
        ix9 ix9Var = this.r;
        ix9Var.updateColors();
        int i = ord.A6;
        krd krdVar = this.n;
        int u0 = ord.u0(i, krdVar);
        ix9Var.setTextColor(u0);
        ix9Var.setHintTextColor(ord.q1(0.35f, u0));
        int i2 = 0;
        while (true) {
            e3aVar = this.w;
            if (i2 >= e3aVar.getChildCount()) {
                break;
            }
            View childAt = e3aVar.getChildAt(i2);
            if (childAt instanceof f3a) {
                ((f3a) childAt).a.updateColors();
            }
            i2++;
        }
        e3aVar.b();
        try {
            if (getBackground() instanceof by9) {
                ((by9) getBackground()).a(ord.u0(ord.X5, krdVar));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void v() {
        z();
        z2a z2aVar = this.M;
        if (z2aVar != null) {
            uz9 uz9Var = ((uy9) z2aVar).a;
            if (this == uz9Var.t4) {
                if (this.L.isEmpty()) {
                    uz9Var.R2();
                } else if (!uz9Var.M3) {
                    uz9Var.Q4(this);
                }
            }
        }
    }

    public final void w() {
        jn0 jn0Var = this.a;
        if (jn0Var != null) {
            TL_iv.PageBlock pageBlock = jn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = r3a.f(this.r.getText());
            }
        }
    }

    public final void x() {
        e3a e3aVar = this.w;
        e3aVar.s();
        e3aVar.requestLayout();
        e3aVar.invalidate();
        A();
        cz9 cz9Var = this.I;
        if (cz9Var != null && this.a != null) {
            cz9Var.a();
        }
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        qmd qmdVar = this.J;
        if (qmdVar != null && pagetablecell != null) {
            int b = qmdVar.b(pagetablecell);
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
                            qmd qmdVar2 = this.J;
                            TL_iv.pageTableCell pagetablecell3 = qmdVar2.d[min][min2];
                            int i11 = qmdVar2.e[min][min2];
                            int i12 = qmdVar2.f[min][min2];
                            int min5 = Math.min(qmdVar2.b - 1, (qmd.o(pagetablecell3) + i11) - 1);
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
            M = an.M(1.0f);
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
