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
public final class ls9 extends ql9 implements evb, ltb {
    public boolean E;
    public lo9 F;
    public kqb G;
    public boolean H;
    public final LinkedHashSet I;
    public is9 J;
    public final d92 K;
    public final hvb n;
    public final tm9 r;
    public final hp9 s;
    public final ns9 w;
    public final ks9 x;
    public final ArrayList y;

    public ls9(Context context, hvb hvbVar) {
        super(context);
        this.y = new ArrayList();
        this.I = new LinkedHashSet();
        this.K = new d92(this, (byte) 4);
        this.n = hvbVar;
        setClipChildren(false);
        setClipToPadding(false);
        tm9 tm9Var = new tm9(context, hvbVar);
        this.r = tm9Var;
        tm9Var.setAllowNewlines(false);
        tm9Var.setInputType(147457);
        tm9Var.setGravity(49);
        tm9Var.setTextSize(1, Math.max(8, tla.R0 - 2));
        tm9Var.setIncludeFontPadding(false);
        tm9Var.setMinHeight(0);
        tm9Var.setBackground(null);
        tm9Var.setPadding(pl.M(2.0f), pl.M(4.0f), pl.M(2.0f), 0);
        tm9Var.setHint(ag6.M0(2131753974, null));
        tm9Var.setCenterEmptyHint(true);
        tm9Var.setListener(new e59(this, (byte) 8));
        tm9Var.setDelegate(new pl9(this, (byte) 8));
        addView(tm9Var);
        hp9 hp9Var = new hp9(this, context, (byte) 1);
        this.s = hp9Var;
        hp9Var.setClipChildren(false);
        hp9Var.setClipToPadding(false);
        hp9Var.setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
        addView(hp9Var, j0f.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        ns9 ns9Var = new ns9(context, hvbVar);
        this.w = ns9Var;
        ks9 ks9Var = new ks9(this, context);
        this.x = ks9Var;
        ks9Var.addView(ns9Var);
        hp9Var.addView(ks9Var, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            ns9 ns9Var = this.w;
            if (i < ns9Var.getChildCount()) {
                View childAt = ns9Var.getChildAt(i);
                if (childAt instanceof os9) {
                    os9 os9Var = (os9) childAt;
                    tm9 tm9Var = os9Var.a;
                    tm9Var.setListener(new fs9(this, os9Var));
                    tm9Var.setDelegate(new ue8(this, os9Var, (byte) 25));
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.d6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        mtb mtbVar;
        super.dispatchDraw(canvas);
        if (this.G != null) {
            lo9 lo9Var = this.F;
            if (lo9Var != null) {
                mtbVar = lo9Var.a.getTextSelectionHelper();
            } else {
                mtbVar = null;
            }
            if (mtbVar != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                k(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    wtb wtbVar = (wtb) arrayList.get(i);
                    canvas.save();
                    canvas.translate(wtbVar.getX(), wtbVar.getY());
                    mtbVar.Y(canvas, this, i);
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
        kqb kqbVar = this.G;
        if (kqbVar == null || i <= 0 || i - 1 >= kqbVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.G.g.get(i2);
    }

    public ns9 getGrid() {
        return this.w;
    }

    public kqb getModel() {
        return this.G;
    }

    public kl0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.I;
    }

    public tm9 getTitleEditText() {
        return this.r;
    }

    public final void h(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (this.G != null) {
            LinkedHashSet linkedHashSet = this.I;
            if (!linkedHashSet.isEmpty()) {
                if (z) {
                    Iterator it = linkedHashSet.iterator();
                    i = Integer.MAX_VALUE;
                    while (it.hasNext()) {
                        i = Math.min(i, this.G.a((TL_iv.pageTableCell) it.next()));
                    }
                } else {
                    Iterator it2 = linkedHashSet.iterator();
                    i = 0;
                    while (it2.hasNext()) {
                        TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it2.next();
                        i = Math.max(i, kqb.n(pagetablecell) + this.G.a(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                kqb kqbVar = this.G;
                if (kqbVar.b != 0 && (i2 = kqbVar.c) != 0) {
                    if (i < 0) {
                        i3 = 0;
                    } else {
                        i3 = i;
                    }
                    if (i3 <= i2) {
                        i2 = i3;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[kqbVar.b];
                    ArrayList arrayList = kqbVar.g;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = kqbVar.b(pagetablecell2);
                        int a = kqbVar.a(pagetablecell2);
                        int o = kqb.o(pagetablecell2);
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
                            for (int i9 = b; i9 < b + o && i9 < kqbVar.b; i9++) {
                                zArr[i9] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{b, i6, o, i8});
                    }
                    int i10 = 1;
                    int i11 = 0;
                    while (true) {
                        i4 = kqbVar.b;
                        if (i11 >= i4) {
                            break;
                        }
                        if (zArr[i11]) {
                            i5 = i10;
                        } else {
                            i5 = i10;
                            identityHashMap.put(kqb.f(), new int[]{i11, i2, i5, i5});
                        }
                        i11++;
                        i10 = i5;
                    }
                    kqbVar.j(identityHashMap, i4);
                    kqbVar.i();
                } else {
                    TL_iv.pageBlockTable pageblocktable = kqbVar.a;
                    if (pageblocktable.rows.isEmpty()) {
                        TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                        ArrayList<TL_iv.pageTableCell> arrayList2 = new ArrayList<>();
                        pagetablerow.cells = arrayList2;
                        arrayList2.add(kqb.f());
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
                            arrayList4.add(kqb.f());
                        }
                    }
                    kqbVar.i();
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
        ns9 ns9Var = this.w;
        if (ns9Var != null) {
            ns9Var.invalidate();
        }
    }

    public final void j(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.G != null) {
            LinkedHashSet linkedHashSet = this.I;
            if (!linkedHashSet.isEmpty()) {
                if (z) {
                    Iterator it = linkedHashSet.iterator();
                    i = Integer.MAX_VALUE;
                    while (it.hasNext()) {
                        i = Math.min(i, this.G.b((TL_iv.pageTableCell) it.next()));
                    }
                } else {
                    Iterator it2 = linkedHashSet.iterator();
                    i = 0;
                    while (it2.hasNext()) {
                        TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it2.next();
                        i = Math.max(i, kqb.o(pagetablecell) + this.G.b(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                kqb kqbVar = this.G;
                int i5 = kqbVar.b;
                if (i5 != 0 && kqbVar.c != 0) {
                    if (i < 0) {
                        i2 = 0;
                    } else {
                        i2 = i;
                    }
                    if (i2 <= i5) {
                        i5 = i2;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[kqbVar.c];
                    ArrayList arrayList = kqbVar.g;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = kqbVar.b(pagetablecell2);
                        int a = kqbVar.a(pagetablecell2);
                        int o = kqb.o(pagetablecell2);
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
                            for (int i8 = a; i8 < a + i7 && i8 < kqbVar.c; i8++) {
                                zArr[i8] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{i4, a, o, i7});
                    }
                    int i9 = 1;
                    int i10 = 0;
                    while (i10 < kqbVar.c) {
                        if (zArr[i10]) {
                            i3 = i9;
                        } else {
                            i3 = i9;
                            identityHashMap.put(kqb.f(), new int[]{i5, i10, i3, i3});
                        }
                        i10++;
                        i9 = i3;
                    }
                    kqbVar.j(identityHashMap, kqbVar.b + i9);
                    kqbVar.i();
                } else {
                    TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                    pagetablerow.cells = new ArrayList<>();
                    int max = Math.max(kqbVar.c, 1);
                    for (int i11 = 0; i11 < max; i11++) {
                        pagetablerow.cells.add(kqb.f());
                    }
                    kqbVar.a.rows.add(pagetablerow);
                    kqbVar.i();
                }
                x();
                s(i, 0);
                v();
            }
        }
    }

    @Override
    public final void k(ArrayList arrayList) {
        tm9 tm9Var;
        Layout layout;
        if (this.G != null) {
            tm9 tm9Var2 = this.r;
            Layout layout2 = tm9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new gs9(this, layout2, tm9Var2.getPaddingLeft() + tm9Var2.getLeft(), tm9Var2.getPaddingTop() + tm9Var2.getTop()));
            }
            int size = this.G.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.G.g.get(i);
                ns9 ns9Var = this.w;
                os9 m = ns9Var.m(pagetablecell);
                if (m != null && (layout = (tm9Var = m.a).getLayout()) != null) {
                    hp9 hp9Var = this.s;
                    int left = hp9Var.getLeft();
                    ks9 ks9Var = this.x;
                    int paddingLeft = tm9Var.getPaddingLeft() + tm9Var.getLeft() + m.getLeft() + ((ns9Var.getLeft() + (ks9Var.getLeft() + left)) - hp9Var.getScrollX());
                    int top = hp9Var.getTop();
                    arrayList.add(new hs9(layout, paddingLeft, tm9Var.getPaddingTop() + tm9Var.getTop() + m.getTop() + ns9Var.getTop() + ks9Var.getTop() + top, this.G.b(pagetablecell) + 10, pagetablecell));
                }
            }
        }
    }

    public final int l(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        kqb kqbVar = this.G;
        if (kqbVar == null || (indexOf = kqbVar.g.indexOf(pagetablecell)) < 0) {
            return -1;
        }
        return indexOf + 1;
    }

    public final tm9 n(int i) {
        os9 m;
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
        if (this.G != null) {
            hp9 hp9Var = this.s;
            int left = i - hp9Var.getLeft();
            ks9 ks9Var = this.x;
            ns9 ns9Var = this.w;
            int scrollX = hp9Var.getScrollX() + ((left - ks9Var.getLeft()) - ns9Var.getLeft());
            int top = ((i2 - hp9Var.getTop()) - ks9Var.getTop()) - ns9Var.getTop();
            for (int i3 = 0; i3 < ns9Var.getChildCount(); i3++) {
                View childAt = ns9Var.getChildAt(i3);
                if (childAt instanceof os9) {
                    os9 os9Var = (os9) childAt;
                    if (scrollX >= os9Var.getLeft() && scrollX < os9Var.getRight() && top >= os9Var.getTop() && top < os9Var.getBottom()) {
                        return os9Var.b;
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
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.K);
    }

    @Override
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.K);
        super.onDetachedFromWindow();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int i7 = this.c;
        int d = h6f.d(this.a);
        if (!this.E) {
            d = i7;
            i7 = d;
        }
        tm9 tm9Var = this.r;
        int measuredHeight = tm9Var.getMeasuredHeight();
        kl0 kl0Var = this.a;
        int i8 = 0;
        if (kl0Var != null && (i5 = kl0Var.l) > 0) {
            i8 = pl.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        tm9Var.layout(pl.M(16.0f) + d, i8, a10.d(16.0f, i9, pl.M(16.0f) + d), i10);
        int M = pl.M(9.0f) + i10;
        hp9 hp9Var = this.s;
        hp9Var.layout(d, M, i9, hp9Var.getMeasuredHeight() + M);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        int i6 = 0;
        int max = Math.max(0, (size - this.c) - h6f.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (pl.M(16.0f) << 1)), 1073741824);
        tm9 tm9Var = this.r;
        tm9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = tm9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        hp9 hp9Var = this.s;
        hp9Var.measure(makeMeasureSpec2, 0);
        kl0 kl0Var = this.a;
        if (kl0Var == null || (i5 = kl0Var.l) <= 0) {
            i3 = 0;
        } else {
            i3 = pl.M(((i5 - 1) << 4) + 10);
        }
        kl0 kl0Var2 = this.a;
        if (kl0Var2 != null && (i4 = kl0Var2.m) > 0) {
            i6 = pl.M(((i4 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, hp9Var.getMeasuredHeight() + pl.M(9.0f) + i6 + i3 + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.G != null) {
            hp9 hp9Var = this.s;
            int left = i - hp9Var.getLeft();
            ks9 ks9Var = this.x;
            ns9 ns9Var = this.w;
            int scrollX = hp9Var.getScrollX() + ((left - ks9Var.getLeft()) - ns9Var.getLeft());
            int top = ((i2 - hp9Var.getTop()) - ks9Var.getTop()) - ns9Var.getTop();
            kqb kqbVar = ns9Var.a;
            if (kqbVar != null && top >= (i3 = ns9Var.f[kqbVar.b])) {
                if (top < pl.M(4.0f) + pl.M(16.0f) + i3) {
                    int i4 = 1;
                    if (ns9Var.u()) {
                        int j = ns9Var.j();
                        int q = ns9Var.q();
                        if (j >= 0) {
                            int[] iArr = ns9Var.e;
                            if (scrollX >= iArr[j] && scrollX < iArr[q + 1]) {
                                return j;
                            }
                            return -1;
                        }
                        return -1;
                    }
                    TL_iv.pageTableCell a2 = ns9Var.a();
                    if (a2 != null && (a = ns9Var.a.a(a2)) >= 0) {
                        int i5 = a2.colspan;
                        if (i5 != 0) {
                            i4 = i5;
                        }
                        int[] iArr2 = ns9Var.e;
                        int i6 = iArr2[a];
                        int i7 = iArr2[Math.min(i4 + a, ns9Var.a.c)];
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

    public final os9 q(tm9 tm9Var) {
        for (ViewParent parent = tm9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof os9) {
                return (os9) parent;
            }
            if (parent == this) {
                return null;
            }
        }
        return null;
    }

    public final int r(int i, int i2) {
        int b;
        if (this.G != null) {
            hp9 hp9Var = this.s;
            int left = i - hp9Var.getLeft();
            ks9 ks9Var = this.x;
            ns9 ns9Var = this.w;
            int scrollX = hp9Var.getScrollX() + ((left - ks9Var.getLeft()) - ns9Var.getLeft());
            int top = ((i2 - hp9Var.getTop()) - ks9Var.getTop()) - ns9Var.getTop();
            if (ns9Var.a != null && scrollX >= (ns9Var.e[0] - pl.M(16.0f)) - pl.M(4.0f) && scrollX < ns9Var.e[0]) {
                int i3 = 1;
                if (ns9Var.v()) {
                    int k = ns9Var.k();
                    int r = ns9Var.r();
                    if (k >= 0) {
                        int[] iArr = ns9Var.f;
                        if (top >= iArr[k] && top < iArr[r + 1]) {
                            return k;
                        }
                        return -1;
                    }
                    return -1;
                }
                TL_iv.pageTableCell a = ns9Var.a();
                if (a != null && (b = ns9Var.a.b(a)) >= 0) {
                    int i4 = a.rowspan;
                    if (i4 != 0) {
                        i3 = i4;
                    }
                    int[] iArr2 = ns9Var.f;
                    int i5 = iArr2[b];
                    int i6 = iArr2[Math.min(i3 + b, ns9Var.a.b)];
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
        kqb kqbVar = this.G;
        if (kqbVar != null && (i3 = kqbVar.b) != 0 && kqbVar.c != 0) {
            TL_iv.pageTableCell pagetablecell = this.G.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.G.c - 1))];
            if (pagetablecell != null) {
                post(new hi9(this, pagetablecell, (byte) 11));
            }
        }
    }

    public void setCellSelectionListener(is9 is9Var) {
        this.J = is9Var;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            ns9 ns9Var = this.w;
            if (i < ns9Var.getChildCount()) {
                View childAt = ns9Var.getChildAt(i);
                if (childAt instanceof os9) {
                    ((os9) childAt).setLocked(z);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean t() {
        kqb kqbVar = this.G;
        if (kqbVar == null || kqbVar.g.isEmpty()) {
            return false;
        }
        os9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(0));
        if (m == null) {
            return false;
        }
        tm9 tm9Var = m.a;
        tm9Var.P();
        tm9Var.setSelection(0);
        return true;
    }

    public final boolean u(os9 os9Var, boolean z) {
        int indexOf;
        int i;
        kqb kqbVar = this.G;
        if (kqbVar != null && (indexOf = kqbVar.g.indexOf(os9Var.b)) >= 0) {
            if (z) {
                i = indexOf - 1;
            } else {
                i = indexOf + 1;
            }
            if (i >= 0 && i < this.G.g.size()) {
                os9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(i));
                if (m != null) {
                    tm9 tm9Var = m.a;
                    tm9Var.P();
                    tm9Var.setSelection(tm9Var.length());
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
        ns9 ns9Var;
        tm9 tm9Var = this.r;
        tm9Var.updateColors();
        int i = lvb.G6;
        hvb hvbVar = this.n;
        int v0 = lvb.v0(i, hvbVar);
        tm9Var.setTextColor(v0);
        tm9Var.setHintTextColor(lvb.p1(0.35f, v0));
        int i2 = 0;
        while (true) {
            ns9Var = this.w;
            if (i2 >= ns9Var.getChildCount()) {
                break;
            }
            View childAt = ns9Var.getChildAt(i2);
            if (childAt instanceof os9) {
                ((os9) childAt).a.updateColors();
            }
            i2++;
        }
        ns9Var.b();
        try {
            if (getBackground() instanceof kn9) {
                ((kn9) getBackground()).a(lvb.v0(lvb.d6, hvbVar));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void v() {
        z();
        is9 is9Var = this.J;
        if (is9Var != null) {
            dp9 dp9Var = ((do9) is9Var).a;
            if (this == dp9Var.q4) {
                if (this.I.isEmpty()) {
                    dp9Var.O2();
                } else if (!dp9Var.J3) {
                    dp9Var.N4(this);
                }
            }
        }
    }

    public final void w() {
        kl0 kl0Var = this.a;
        if (kl0Var != null) {
            TL_iv.PageBlock pageBlock = kl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = bt9.f(this.r.getText());
            }
        }
    }

    public final void x() {
        ns9 ns9Var = this.w;
        ns9Var.s();
        ns9Var.requestLayout();
        ns9Var.invalidate();
        A();
        lo9 lo9Var = this.F;
        if (lo9Var != null && this.a != null) {
            lo9Var.a();
        }
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        kqb kqbVar = this.G;
        if (kqbVar != null && pagetablecell != null) {
            int b = kqbVar.b(pagetablecell);
            int a = this.G.a(pagetablecell);
            int b2 = this.G.b(pagetablecell2);
            int a2 = this.G.a(pagetablecell2);
            if (b >= 0 && a >= 0 && b2 >= 0 && a2 >= 0) {
                int min = Math.min(b, b2);
                int min2 = Math.min(a, a2);
                int i2 = this.G.b - 1;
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
                int i6 = this.G.c - 1;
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
                            kqb kqbVar2 = this.G;
                            TL_iv.pageTableCell pagetablecell3 = kqbVar2.d[min][min2];
                            int i11 = kqbVar2.e[min][min2];
                            int i12 = kqbVar2.f[min][min2];
                            int min5 = Math.min(kqbVar2.b - 1, (kqb.o(pagetablecell3) + i11) - 1);
                            int i13 = this.G.c - 1;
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
                        linkedHashSet.add(this.G.d[i][i15]);
                    }
                    i++;
                }
                LinkedHashSet linkedHashSet2 = this.I;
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
        if (this.I.isEmpty() && !this.w.hasFocus()) {
            M = 0.0f;
        } else {
            M = pl.M(1.0f);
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
