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
public final class qw9 extends sp9 implements h0c, pyb {
    public boolean E;
    public ps9 F;
    public pvb G;
    public boolean H;
    public final LinkedHashSet I;
    public nw9 J;
    public final f92 K;
    public final k0c n;
    public final wq9 r;
    public final lt9 s;
    public final sw9 w;
    public final pw9 x;
    public final ArrayList y;

    public qw9(Context context, k0c k0cVar) {
        super(context);
        this.y = new ArrayList();
        this.I = new LinkedHashSet();
        this.K = new f92(this, (byte) 4);
        this.n = k0cVar;
        setClipChildren(false);
        setClipToPadding(false);
        wq9 wq9Var = new wq9(context, k0cVar);
        this.r = wq9Var;
        wq9Var.setAllowNewlines(false);
        wq9Var.setInputType(147457);
        wq9Var.setGravity(49);
        wq9Var.setTextSize(1, Math.max(8, hqa.T0 - 2));
        wq9Var.setIncludeFontPadding(false);
        wq9Var.setMinHeight(0);
        wq9Var.setBackground(null);
        wq9Var.setPadding(bm.M(2.0f), bm.M(4.0f), bm.M(2.0f), 0);
        wq9Var.setHint(wi6.M0(2131753974, null));
        wq9Var.setCenterEmptyHint(true);
        wq9Var.setListener(new wh8(this, (byte) 12));
        wq9Var.setDelegate(new gh9(this, (byte) 11));
        addView(wq9Var);
        lt9 lt9Var = new lt9(this, context, (byte) 1);
        this.s = lt9Var;
        lt9Var.setClipChildren(false);
        lt9Var.setClipToPadding(false);
        lt9Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        addView(lt9Var, n6f.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        sw9 sw9Var = new sw9(context, k0cVar);
        this.w = sw9Var;
        pw9 pw9Var = new pw9(this, context);
        this.x = pw9Var;
        pw9Var.addView(sw9Var);
        lt9Var.addView(pw9Var, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            sw9 sw9Var = this.w;
            if (i < sw9Var.getChildCount()) {
                View childAt = sw9Var.getChildAt(i);
                if (childAt instanceof tw9) {
                    tw9 tw9Var = (tw9) childAt;
                    wq9 wq9Var = tw9Var.a;
                    wq9Var.setListener(new kw9(this, tw9Var));
                    wq9Var.setDelegate(new if8(this, tw9Var, (byte) 27));
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.X5));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        qyb qybVar;
        super.dispatchDraw(canvas);
        if (this.G != null) {
            ps9 ps9Var = this.F;
            if (ps9Var != null) {
                qybVar = ps9Var.a.getTextSelectionHelper();
            } else {
                qybVar = null;
            }
            if (qybVar != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                j(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    azb azbVar = (azb) arrayList.get(i);
                    canvas.save();
                    canvas.translate(azbVar.getX(), azbVar.getY());
                    qybVar.Y(canvas, this, i);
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
        pvb pvbVar = this.G;
        if (pvbVar == null || i <= 0 || i - 1 >= pvbVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.G.g.get(i2);
    }

    public sw9 getGrid() {
        return this.w;
    }

    public pvb getModel() {
        return this.G;
    }

    public vl0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.I;
    }

    public wq9 getTitleEditText() {
        return this.r;
    }

    public final void i(boolean z) {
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
                        i = Math.max(i, pvb.n(pagetablecell) + this.G.a(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                pvb pvbVar = this.G;
                if (pvbVar.b != 0 && (i2 = pvbVar.c) != 0) {
                    if (i < 0) {
                        i3 = 0;
                    } else {
                        i3 = i;
                    }
                    if (i3 <= i2) {
                        i2 = i3;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[pvbVar.b];
                    ArrayList arrayList = pvbVar.g;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = pvbVar.b(pagetablecell2);
                        int a = pvbVar.a(pagetablecell2);
                        int o = pvb.o(pagetablecell2);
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
                            for (int i9 = b; i9 < b + o && i9 < pvbVar.b; i9++) {
                                zArr[i9] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{b, i6, o, i8});
                    }
                    int i10 = 1;
                    int i11 = 0;
                    while (true) {
                        i4 = pvbVar.b;
                        if (i11 >= i4) {
                            break;
                        }
                        if (zArr[i11]) {
                            i5 = i10;
                        } else {
                            i5 = i10;
                            identityHashMap.put(pvb.f(), new int[]{i11, i2, i5, i5});
                        }
                        i11++;
                        i10 = i5;
                    }
                    pvbVar.j(identityHashMap, i4);
                    pvbVar.i();
                } else {
                    TL_iv.pageBlockTable pageblocktable = pvbVar.a;
                    if (pageblocktable.rows.isEmpty()) {
                        TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                        ArrayList<TL_iv.pageTableCell> arrayList2 = new ArrayList<>();
                        pagetablerow.cells = arrayList2;
                        arrayList2.add(pvb.f());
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
                            arrayList4.add(pvb.f());
                        }
                    }
                    pvbVar.i();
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
        sw9 sw9Var = this.w;
        if (sw9Var != null) {
            sw9Var.invalidate();
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        wq9 wq9Var;
        Layout layout;
        if (this.G != null) {
            wq9 wq9Var2 = this.r;
            Layout layout2 = wq9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new lw9(this, layout2, wq9Var2.getPaddingLeft() + wq9Var2.getLeft(), wq9Var2.getPaddingTop() + wq9Var2.getTop()));
            }
            int size = this.G.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.G.g.get(i);
                sw9 sw9Var = this.w;
                tw9 m = sw9Var.m(pagetablecell);
                if (m != null && (layout = (wq9Var = m.a).getLayout()) != null) {
                    lt9 lt9Var = this.s;
                    int left = lt9Var.getLeft();
                    pw9 pw9Var = this.x;
                    int paddingLeft = wq9Var.getPaddingLeft() + wq9Var.getLeft() + m.getLeft() + ((sw9Var.getLeft() + (pw9Var.getLeft() + left)) - lt9Var.getScrollX());
                    int top = lt9Var.getTop();
                    arrayList.add(new mw9(layout, paddingLeft, wq9Var.getPaddingTop() + wq9Var.getTop() + m.getTop() + sw9Var.getTop() + pw9Var.getTop() + top, this.G.b(pagetablecell) + 10, pagetablecell));
                }
            }
        }
    }

    public final void k(boolean z) {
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
                        i = Math.max(i, pvb.o(pagetablecell) + this.G.b(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                pvb pvbVar = this.G;
                int i5 = pvbVar.b;
                if (i5 != 0 && pvbVar.c != 0) {
                    if (i < 0) {
                        i2 = 0;
                    } else {
                        i2 = i;
                    }
                    if (i2 <= i5) {
                        i5 = i2;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[pvbVar.c];
                    ArrayList arrayList = pvbVar.g;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = pvbVar.b(pagetablecell2);
                        int a = pvbVar.a(pagetablecell2);
                        int o = pvb.o(pagetablecell2);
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
                            for (int i8 = a; i8 < a + i7 && i8 < pvbVar.c; i8++) {
                                zArr[i8] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{i4, a, o, i7});
                    }
                    int i9 = 1;
                    int i10 = 0;
                    while (i10 < pvbVar.c) {
                        if (zArr[i10]) {
                            i3 = i9;
                        } else {
                            i3 = i9;
                            identityHashMap.put(pvb.f(), new int[]{i5, i10, i3, i3});
                        }
                        i10++;
                        i9 = i3;
                    }
                    pvbVar.j(identityHashMap, pvbVar.b + i9);
                    pvbVar.i();
                } else {
                    TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                    pagetablerow.cells = new ArrayList<>();
                    int max = Math.max(pvbVar.c, 1);
                    for (int i11 = 0; i11 < max; i11++) {
                        pagetablerow.cells.add(pvb.f());
                    }
                    pvbVar.a.rows.add(pagetablerow);
                    pvbVar.i();
                }
                x();
                s(i, 0);
                v();
            }
        }
    }

    public final int l(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        pvb pvbVar = this.G;
        if (pvbVar == null || (indexOf = pvbVar.g.indexOf(pagetablecell)) < 0) {
            return -1;
        }
        return indexOf + 1;
    }

    public final wq9 n(int i) {
        tw9 m;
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
            lt9 lt9Var = this.s;
            int left = i - lt9Var.getLeft();
            pw9 pw9Var = this.x;
            sw9 sw9Var = this.w;
            int scrollX = lt9Var.getScrollX() + ((left - pw9Var.getLeft()) - sw9Var.getLeft());
            int top = ((i2 - lt9Var.getTop()) - pw9Var.getTop()) - sw9Var.getTop();
            for (int i3 = 0; i3 < sw9Var.getChildCount(); i3++) {
                View childAt = sw9Var.getChildAt(i3);
                if (childAt instanceof tw9) {
                    tw9 tw9Var = (tw9) childAt;
                    if (scrollX >= tw9Var.getLeft() && scrollX < tw9Var.getRight() && top >= tw9Var.getTop() && top < tw9Var.getBottom()) {
                        return tw9Var.b;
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
        int d = lcf.d(this.a);
        if (!this.E) {
            d = i7;
            i7 = d;
        }
        wq9 wq9Var = this.r;
        int measuredHeight = wq9Var.getMeasuredHeight();
        vl0 vl0Var = this.a;
        int i8 = 0;
        if (vl0Var != null && (i5 = vl0Var.l) > 0) {
            i8 = bm.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        wq9Var.layout(bm.M(16.0f) + d, i8, o40.d(16.0f, i9, bm.M(16.0f) + d), i10);
        int M = bm.M(9.0f) + i10;
        lt9 lt9Var = this.s;
        lt9Var.layout(d, M, i9, lt9Var.getMeasuredHeight() + M);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        int i6 = 0;
        int max = Math.max(0, (size - this.c) - lcf.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (bm.M(16.0f) << 1)), 1073741824);
        wq9 wq9Var = this.r;
        wq9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = wq9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        lt9 lt9Var = this.s;
        lt9Var.measure(makeMeasureSpec2, 0);
        vl0 vl0Var = this.a;
        if (vl0Var == null || (i5 = vl0Var.l) <= 0) {
            i3 = 0;
        } else {
            i3 = bm.M(((i5 - 1) << 4) + 10);
        }
        vl0 vl0Var2 = this.a;
        if (vl0Var2 != null && (i4 = vl0Var2.m) > 0) {
            i6 = bm.M(((i4 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, lt9Var.getMeasuredHeight() + bm.M(9.0f) + i6 + i3 + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.G != null) {
            lt9 lt9Var = this.s;
            int left = i - lt9Var.getLeft();
            pw9 pw9Var = this.x;
            sw9 sw9Var = this.w;
            int scrollX = lt9Var.getScrollX() + ((left - pw9Var.getLeft()) - sw9Var.getLeft());
            int top = ((i2 - lt9Var.getTop()) - pw9Var.getTop()) - sw9Var.getTop();
            pvb pvbVar = sw9Var.a;
            if (pvbVar != null && top >= (i3 = sw9Var.f[pvbVar.b])) {
                if (top < bm.M(4.0f) + bm.M(16.0f) + i3) {
                    int i4 = 1;
                    if (sw9Var.u()) {
                        int j = sw9Var.j();
                        int q = sw9Var.q();
                        if (j >= 0) {
                            int[] iArr = sw9Var.e;
                            if (scrollX >= iArr[j] && scrollX < iArr[q + 1]) {
                                return j;
                            }
                            return -1;
                        }
                        return -1;
                    }
                    TL_iv.pageTableCell a2 = sw9Var.a();
                    if (a2 != null && (a = sw9Var.a.a(a2)) >= 0) {
                        int i5 = a2.colspan;
                        if (i5 != 0) {
                            i4 = i5;
                        }
                        int[] iArr2 = sw9Var.e;
                        int i6 = iArr2[a];
                        int i7 = iArr2[Math.min(i4 + a, sw9Var.a.c)];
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

    public final tw9 q(wq9 wq9Var) {
        for (ViewParent parent = wq9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof tw9) {
                return (tw9) parent;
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
            lt9 lt9Var = this.s;
            int left = i - lt9Var.getLeft();
            pw9 pw9Var = this.x;
            sw9 sw9Var = this.w;
            int scrollX = lt9Var.getScrollX() + ((left - pw9Var.getLeft()) - sw9Var.getLeft());
            int top = ((i2 - lt9Var.getTop()) - pw9Var.getTop()) - sw9Var.getTop();
            if (sw9Var.a != null && scrollX >= (sw9Var.e[0] - bm.M(16.0f)) - bm.M(4.0f) && scrollX < sw9Var.e[0]) {
                int i3 = 1;
                if (sw9Var.v()) {
                    int k = sw9Var.k();
                    int r = sw9Var.r();
                    if (k >= 0) {
                        int[] iArr = sw9Var.f;
                        if (top >= iArr[k] && top < iArr[r + 1]) {
                            return k;
                        }
                        return -1;
                    }
                    return -1;
                }
                TL_iv.pageTableCell a = sw9Var.a();
                if (a != null && (b = sw9Var.a.b(a)) >= 0) {
                    int i4 = a.rowspan;
                    if (i4 != 0) {
                        i3 = i4;
                    }
                    int[] iArr2 = sw9Var.f;
                    int i5 = iArr2[b];
                    int i6 = iArr2[Math.min(i3 + b, sw9Var.a.b)];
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
        pvb pvbVar = this.G;
        if (pvbVar != null && (i3 = pvbVar.b) != 0 && pvbVar.c != 0) {
            TL_iv.pageTableCell pagetablecell = this.G.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.G.c - 1))];
            if (pagetablecell != null) {
                post(new yc9(this, pagetablecell, (byte) 25));
            }
        }
    }

    public void setCellSelectionListener(nw9 nw9Var) {
        this.J = nw9Var;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            sw9 sw9Var = this.w;
            if (i < sw9Var.getChildCount()) {
                View childAt = sw9Var.getChildAt(i);
                if (childAt instanceof tw9) {
                    ((tw9) childAt).setLocked(z);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean t() {
        pvb pvbVar = this.G;
        if (pvbVar == null || pvbVar.g.isEmpty()) {
            return false;
        }
        tw9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(0));
        if (m == null) {
            return false;
        }
        wq9 wq9Var = m.a;
        wq9Var.P();
        wq9Var.setSelection(0);
        return true;
    }

    public final boolean u(tw9 tw9Var, boolean z) {
        int indexOf;
        int i;
        pvb pvbVar = this.G;
        if (pvbVar != null && (indexOf = pvbVar.g.indexOf(tw9Var.b)) >= 0) {
            if (z) {
                i = indexOf - 1;
            } else {
                i = indexOf + 1;
            }
            if (i >= 0 && i < this.G.g.size()) {
                tw9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(i));
                if (m != null) {
                    wq9 wq9Var = m.a;
                    wq9Var.P();
                    wq9Var.setSelection(wq9Var.length());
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
        sw9 sw9Var;
        wq9 wq9Var = this.r;
        wq9Var.updateColors();
        int i = p0c.A6;
        k0c k0cVar = this.n;
        int u0 = p0c.u0(i, k0cVar);
        wq9Var.setTextColor(u0);
        wq9Var.setHintTextColor(p0c.p1(0.35f, u0));
        int i2 = 0;
        while (true) {
            sw9Var = this.w;
            if (i2 >= sw9Var.getChildCount()) {
                break;
            }
            View childAt = sw9Var.getChildAt(i2);
            if (childAt instanceof tw9) {
                ((tw9) childAt).a.updateColors();
            }
            i2++;
        }
        sw9Var.b();
        try {
            if (getBackground() instanceof pr9) {
                ((pr9) getBackground()).a(p0c.u0(p0c.X5, k0cVar));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void v() {
        z();
        nw9 nw9Var = this.J;
        if (nw9Var != null) {
            ht9 ht9Var = ((is9) nw9Var).a;
            if (this == ht9Var.q4) {
                if (this.I.isEmpty()) {
                    ht9Var.Q2();
                } else if (!ht9Var.J3) {
                    ht9Var.P4(this);
                }
            }
        }
    }

    public final void w() {
        vl0 vl0Var = this.a;
        if (vl0Var != null) {
            TL_iv.PageBlock pageBlock = vl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = fx9.f(this.r.getText());
            }
        }
    }

    public final void x() {
        sw9 sw9Var = this.w;
        sw9Var.s();
        sw9Var.requestLayout();
        sw9Var.invalidate();
        A();
        ps9 ps9Var = this.F;
        if (ps9Var != null && this.a != null) {
            ps9Var.a();
        }
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        pvb pvbVar = this.G;
        if (pvbVar != null && pagetablecell != null) {
            int b = pvbVar.b(pagetablecell);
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
                            pvb pvbVar2 = this.G;
                            TL_iv.pageTableCell pagetablecell3 = pvbVar2.d[min][min2];
                            int i11 = pvbVar2.e[min][min2];
                            int i12 = pvbVar2.f[min][min2];
                            int min5 = Math.min(pvbVar2.b - 1, (pvb.o(pagetablecell3) + i11) - 1);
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
            M = bm.M(1.0f);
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
