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
public final class fo9 extends jh9 implements hqb, pob {
    public boolean E;
    public fk9 F;
    public plb G;
    public boolean H;
    public final LinkedHashSet I;
    public co9 J;
    public final u72 K;
    public final kqb n;
    public final mi9 r;
    public final bl9 s;
    public final ho9 w;
    public final eo9 x;
    public final ArrayList y;

    public fo9(Context context, kqb kqbVar) {
        super(context);
        this.y = new ArrayList();
        this.I = new LinkedHashSet();
        this.K = new u72(this, (byte) 4);
        this.n = kqbVar;
        setClipChildren(false);
        setClipToPadding(false);
        mi9 mi9Var = new mi9(context, kqbVar);
        this.r = mi9Var;
        mi9Var.setAllowNewlines(false);
        mi9Var.setInputType(147457);
        mi9Var.setGravity(49);
        mi9Var.setTextSize(1, Math.max(8, kha.S0 - 2));
        mi9Var.setIncludeFontPadding(false);
        mi9Var.setMinHeight(0);
        mi9Var.setBackground(null);
        mi9Var.setPadding(gl.M(2.0f), gl.M(4.0f), gl.M(2.0f), 0);
        mi9Var.setHint(sc6.M0(2131753974, null));
        mi9Var.setCenterEmptyHint(true);
        mi9Var.setListener(new r29(this, (byte) 7));
        mi9Var.setDelegate(new ud9(this, (byte) 9));
        addView(mi9Var);
        bl9 bl9Var = new bl9(this, context, (byte) 1);
        this.s = bl9Var;
        bl9Var.setClipChildren(false);
        bl9Var.setClipToPadding(false);
        bl9Var.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
        addView(bl9Var, que.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        ho9 ho9Var = new ho9(context, kqbVar);
        this.w = ho9Var;
        eo9 eo9Var = new eo9(this, context);
        this.x = eo9Var;
        eo9Var.addView(ho9Var);
        bl9Var.addView(eo9Var, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            ho9 ho9Var = this.w;
            if (i < ho9Var.getChildCount()) {
                View childAt = ho9Var.getChildAt(i);
                if (childAt instanceof io9) {
                    io9 io9Var = (io9) childAt;
                    mi9 mi9Var = io9Var.a;
                    mi9Var.setListener(new zn9(this, io9Var));
                    mi9Var.setDelegate(new ka8(this, io9Var, (byte) 25));
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.d6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        qob qobVar;
        super.dispatchDraw(canvas);
        if (this.G != null) {
            fk9 fk9Var = this.F;
            if (fk9Var != null) {
                qobVar = fk9Var.a.getTextSelectionHelper();
            } else {
                qobVar = null;
            }
            if (qobVar != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                k(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    apb apbVar = (apb) arrayList.get(i);
                    canvas.save();
                    canvas.translate(apbVar.getX(), apbVar.getY());
                    qobVar.Y(canvas, this, i);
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
        plb plbVar = this.G;
        if (plbVar == null || i <= 0 || i - 1 >= plbVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.G.g.get(i2);
    }

    public ho9 getGrid() {
        return this.w;
    }

    public plb getModel() {
        return this.G;
    }

    public mk0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.I;
    }

    public mi9 getTitleEditText() {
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
                        i = Math.max(i, plb.n(pagetablecell) + this.G.a(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                plb plbVar = this.G;
                if (plbVar.b != 0 && (i2 = plbVar.c) != 0) {
                    if (i < 0) {
                        i3 = 0;
                    } else {
                        i3 = i;
                    }
                    if (i3 <= i2) {
                        i2 = i3;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[plbVar.b];
                    ArrayList arrayList = plbVar.g;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = plbVar.b(pagetablecell2);
                        int a = plbVar.a(pagetablecell2);
                        int o = plb.o(pagetablecell2);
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
                            for (int i9 = b; i9 < b + o && i9 < plbVar.b; i9++) {
                                zArr[i9] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{b, i6, o, i8});
                    }
                    int i10 = 1;
                    int i11 = 0;
                    while (true) {
                        i4 = plbVar.b;
                        if (i11 >= i4) {
                            break;
                        }
                        if (zArr[i11]) {
                            i5 = i10;
                        } else {
                            i5 = i10;
                            identityHashMap.put(plb.f(), new int[]{i11, i2, i5, i5});
                        }
                        i11++;
                        i10 = i5;
                    }
                    plbVar.j(identityHashMap, i4);
                    plbVar.i();
                } else {
                    TL_iv.pageBlockTable pageblocktable = plbVar.a;
                    if (pageblocktable.rows.isEmpty()) {
                        TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                        ArrayList<TL_iv.pageTableCell> arrayList2 = new ArrayList<>();
                        pagetablerow.cells = arrayList2;
                        arrayList2.add(plb.f());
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
                            arrayList4.add(plb.f());
                        }
                    }
                    plbVar.i();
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
        ho9 ho9Var = this.w;
        if (ho9Var != null) {
            ho9Var.invalidate();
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
                        i = Math.max(i, plb.o(pagetablecell) + this.G.b(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                plb plbVar = this.G;
                int i5 = plbVar.b;
                if (i5 != 0 && plbVar.c != 0) {
                    if (i < 0) {
                        i2 = 0;
                    } else {
                        i2 = i;
                    }
                    if (i2 <= i5) {
                        i5 = i2;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[plbVar.c];
                    ArrayList arrayList = plbVar.g;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = plbVar.b(pagetablecell2);
                        int a = plbVar.a(pagetablecell2);
                        int o = plb.o(pagetablecell2);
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
                            for (int i8 = a; i8 < a + i7 && i8 < plbVar.c; i8++) {
                                zArr[i8] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{i4, a, o, i7});
                    }
                    int i9 = 1;
                    int i10 = 0;
                    while (i10 < plbVar.c) {
                        if (zArr[i10]) {
                            i3 = i9;
                        } else {
                            i3 = i9;
                            identityHashMap.put(plb.f(), new int[]{i5, i10, i3, i3});
                        }
                        i10++;
                        i9 = i3;
                    }
                    plbVar.j(identityHashMap, plbVar.b + i9);
                    plbVar.i();
                } else {
                    TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                    pagetablerow.cells = new ArrayList<>();
                    int max = Math.max(plbVar.c, 1);
                    for (int i11 = 0; i11 < max; i11++) {
                        pagetablerow.cells.add(plb.f());
                    }
                    plbVar.a.rows.add(pagetablerow);
                    plbVar.i();
                }
                x();
                s(i, 0);
                v();
            }
        }
    }

    @Override
    public final void k(ArrayList arrayList) {
        mi9 mi9Var;
        Layout layout;
        if (this.G != null) {
            mi9 mi9Var2 = this.r;
            Layout layout2 = mi9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new ao9(this, layout2, mi9Var2.getPaddingLeft() + mi9Var2.getLeft(), mi9Var2.getPaddingTop() + mi9Var2.getTop()));
            }
            int size = this.G.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.G.g.get(i);
                ho9 ho9Var = this.w;
                io9 m = ho9Var.m(pagetablecell);
                if (m != null && (layout = (mi9Var = m.a).getLayout()) != null) {
                    bl9 bl9Var = this.s;
                    int left = bl9Var.getLeft();
                    eo9 eo9Var = this.x;
                    int paddingLeft = mi9Var.getPaddingLeft() + mi9Var.getLeft() + m.getLeft() + ((ho9Var.getLeft() + (eo9Var.getLeft() + left)) - bl9Var.getScrollX());
                    int top = bl9Var.getTop();
                    arrayList.add(new bo9(layout, paddingLeft, mi9Var.getPaddingTop() + mi9Var.getTop() + m.getTop() + ho9Var.getTop() + eo9Var.getTop() + top, this.G.b(pagetablecell) + 10, pagetablecell));
                }
            }
        }
    }

    public final int m(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        plb plbVar = this.G;
        if (plbVar == null || (indexOf = plbVar.g.indexOf(pagetablecell)) < 0) {
            return -1;
        }
        return indexOf + 1;
    }

    public final mi9 n(int i) {
        io9 m;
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
            bl9 bl9Var = this.s;
            int left = i - bl9Var.getLeft();
            eo9 eo9Var = this.x;
            ho9 ho9Var = this.w;
            int scrollX = bl9Var.getScrollX() + ((left - eo9Var.getLeft()) - ho9Var.getLeft());
            int top = ((i2 - bl9Var.getTop()) - eo9Var.getTop()) - ho9Var.getTop();
            for (int i3 = 0; i3 < ho9Var.getChildCount(); i3++) {
                View childAt = ho9Var.getChildAt(i3);
                if (childAt instanceof io9) {
                    io9 io9Var = (io9) childAt;
                    if (scrollX >= io9Var.getLeft() && scrollX < io9Var.getRight() && top >= io9Var.getTop() && top < io9Var.getBottom()) {
                        return io9Var.b;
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
        int d = l0f.d(this.a);
        if (!this.E) {
            d = i7;
            i7 = d;
        }
        mi9 mi9Var = this.r;
        int measuredHeight = mi9Var.getMeasuredHeight();
        mk0 mk0Var = this.a;
        int i8 = 0;
        if (mk0Var != null && (i5 = mk0Var.l) > 0) {
            i8 = gl.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        mi9Var.layout(gl.M(16.0f) + d, i8, b00.d(16.0f, i9, gl.M(16.0f) + d), i10);
        int M = gl.M(9.0f) + i10;
        bl9 bl9Var = this.s;
        bl9Var.layout(d, M, i9, bl9Var.getMeasuredHeight() + M);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        int i6 = 0;
        int max = Math.max(0, (size - this.c) - l0f.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (gl.M(16.0f) << 1)), 1073741824);
        mi9 mi9Var = this.r;
        mi9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = mi9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        bl9 bl9Var = this.s;
        bl9Var.measure(makeMeasureSpec2, 0);
        mk0 mk0Var = this.a;
        if (mk0Var == null || (i5 = mk0Var.l) <= 0) {
            i3 = 0;
        } else {
            i3 = gl.M(((i5 - 1) << 4) + 10);
        }
        mk0 mk0Var2 = this.a;
        if (mk0Var2 != null && (i4 = mk0Var2.m) > 0) {
            i6 = gl.M(((i4 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, bl9Var.getMeasuredHeight() + gl.M(9.0f) + i6 + i3 + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.G != null) {
            bl9 bl9Var = this.s;
            int left = i - bl9Var.getLeft();
            eo9 eo9Var = this.x;
            ho9 ho9Var = this.w;
            int scrollX = bl9Var.getScrollX() + ((left - eo9Var.getLeft()) - ho9Var.getLeft());
            int top = ((i2 - bl9Var.getTop()) - eo9Var.getTop()) - ho9Var.getTop();
            plb plbVar = ho9Var.a;
            if (plbVar != null && top >= (i3 = ho9Var.f[plbVar.b])) {
                if (top < gl.M(4.0f) + gl.M(16.0f) + i3) {
                    int i4 = 1;
                    if (ho9Var.u()) {
                        int j = ho9Var.j();
                        int q = ho9Var.q();
                        if (j >= 0) {
                            int[] iArr = ho9Var.e;
                            if (scrollX >= iArr[j] && scrollX < iArr[q + 1]) {
                                return j;
                            }
                            return -1;
                        }
                        return -1;
                    }
                    TL_iv.pageTableCell a2 = ho9Var.a();
                    if (a2 != null && (a = ho9Var.a.a(a2)) >= 0) {
                        int i5 = a2.colspan;
                        if (i5 != 0) {
                            i4 = i5;
                        }
                        int[] iArr2 = ho9Var.e;
                        int i6 = iArr2[a];
                        int i7 = iArr2[Math.min(i4 + a, ho9Var.a.c)];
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

    public final io9 q(mi9 mi9Var) {
        for (ViewParent parent = mi9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof io9) {
                return (io9) parent;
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
            bl9 bl9Var = this.s;
            int left = i - bl9Var.getLeft();
            eo9 eo9Var = this.x;
            ho9 ho9Var = this.w;
            int scrollX = bl9Var.getScrollX() + ((left - eo9Var.getLeft()) - ho9Var.getLeft());
            int top = ((i2 - bl9Var.getTop()) - eo9Var.getTop()) - ho9Var.getTop();
            if (ho9Var.a != null && scrollX >= (ho9Var.e[0] - gl.M(16.0f)) - gl.M(4.0f) && scrollX < ho9Var.e[0]) {
                int i3 = 1;
                if (ho9Var.v()) {
                    int k = ho9Var.k();
                    int r = ho9Var.r();
                    if (k >= 0) {
                        int[] iArr = ho9Var.f;
                        if (top >= iArr[k] && top < iArr[r + 1]) {
                            return k;
                        }
                        return -1;
                    }
                    return -1;
                }
                TL_iv.pageTableCell a = ho9Var.a();
                if (a != null && (b = ho9Var.a.b(a)) >= 0) {
                    int i4 = a.rowspan;
                    if (i4 != 0) {
                        i3 = i4;
                    }
                    int[] iArr2 = ho9Var.f;
                    int i5 = iArr2[b];
                    int i6 = iArr2[Math.min(i3 + b, ho9Var.a.b)];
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
        plb plbVar = this.G;
        if (plbVar != null && (i3 = plbVar.b) != 0 && plbVar.c != 0) {
            TL_iv.pageTableCell pagetablecell = this.G.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.G.c - 1))];
            if (pagetablecell != null) {
                post(new v19(this, pagetablecell, (byte) 29));
            }
        }
    }

    public void setCellSelectionListener(co9 co9Var) {
        this.J = co9Var;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            ho9 ho9Var = this.w;
            if (i < ho9Var.getChildCount()) {
                View childAt = ho9Var.getChildAt(i);
                if (childAt instanceof io9) {
                    ((io9) childAt).setLocked(z);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean t() {
        plb plbVar = this.G;
        if (plbVar == null || plbVar.g.isEmpty()) {
            return false;
        }
        io9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(0));
        if (m == null) {
            return false;
        }
        mi9 mi9Var = m.a;
        mi9Var.O();
        mi9Var.setSelection(0);
        return true;
    }

    public final boolean u(io9 io9Var, boolean z) {
        int indexOf;
        int i;
        plb plbVar = this.G;
        if (plbVar != null && (indexOf = plbVar.g.indexOf(io9Var.b)) >= 0) {
            if (z) {
                i = indexOf - 1;
            } else {
                i = indexOf + 1;
            }
            if (i >= 0 && i < this.G.g.size()) {
                io9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(i));
                if (m != null) {
                    mi9 mi9Var = m.a;
                    mi9Var.O();
                    mi9Var.setSelection(mi9Var.length());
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
        ho9 ho9Var;
        mi9 mi9Var = this.r;
        mi9Var.updateColors();
        int i = pqb.G6;
        kqb kqbVar = this.n;
        int v0 = pqb.v0(i, kqbVar);
        mi9Var.setTextColor(v0);
        mi9Var.setHintTextColor(pqb.p1(0.35f, v0));
        int i2 = 0;
        while (true) {
            ho9Var = this.w;
            if (i2 >= ho9Var.getChildCount()) {
                break;
            }
            View childAt = ho9Var.getChildAt(i2);
            if (childAt instanceof io9) {
                ((io9) childAt).a.updateColors();
            }
            i2++;
        }
        ho9Var.b();
        try {
            if (getBackground() instanceof dj9) {
                ((dj9) getBackground()).a(pqb.v0(pqb.d6, kqbVar));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void v() {
        z();
        co9 co9Var = this.J;
        if (co9Var != null) {
            xk9 xk9Var = ((wj9) co9Var).a;
            if (this == xk9Var.q4) {
                if (this.I.isEmpty()) {
                    xk9Var.L2();
                } else if (!xk9Var.J3) {
                    xk9Var.K4(this);
                }
            }
        }
    }

    public final void w() {
        mk0 mk0Var = this.a;
        if (mk0Var != null) {
            TL_iv.PageBlock pageBlock = mk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = uo9.f(this.r.getText());
            }
        }
    }

    public final void x() {
        ho9 ho9Var = this.w;
        ho9Var.s();
        ho9Var.requestLayout();
        ho9Var.invalidate();
        A();
        fk9 fk9Var = this.F;
        if (fk9Var != null && this.a != null) {
            fk9Var.a();
        }
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        plb plbVar = this.G;
        if (plbVar != null && pagetablecell != null) {
            int b = plbVar.b(pagetablecell);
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
                            plb plbVar2 = this.G;
                            TL_iv.pageTableCell pagetablecell3 = plbVar2.d[min][min2];
                            int i11 = plbVar2.e[min][min2];
                            int i12 = plbVar2.f[min][min2];
                            int min5 = Math.min(plbVar2.b - 1, (plb.o(pagetablecell3) + i11) - 1);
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
            M = gl.M(1.0f);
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
