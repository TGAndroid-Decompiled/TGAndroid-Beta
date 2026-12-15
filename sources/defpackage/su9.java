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
public final class su9 extends un9 implements vxb, ewb {
    public boolean E;
    public rq9 F;
    public dtb G;
    public boolean H;
    public final LinkedHashSet I;
    public pu9 J;
    public final k92 K;
    public final yxb n;
    public final yo9 r;
    public final nr9 s;
    public final uu9 w;
    public final ru9 x;
    public final ArrayList y;

    public su9(Context context, yxb yxbVar) {
        super(context);
        this.y = new ArrayList();
        this.I = new LinkedHashSet();
        this.K = new k92(this, (byte) 4);
        this.n = yxbVar;
        setClipChildren(false);
        setClipToPadding(false);
        yo9 yo9Var = new yo9(context, yxbVar);
        this.r = yo9Var;
        yo9Var.setAllowNewlines(false);
        yo9Var.setInputType(147457);
        yo9Var.setGravity(49);
        yo9Var.setTextSize(1, Math.max(8, goa.S0 - 2));
        yo9Var.setIncludeFontPadding(false);
        yo9Var.setMinHeight(0);
        yo9Var.setBackground(null);
        yo9Var.setPadding(bm.M(2.0f), bm.M(4.0f), bm.M(2.0f), 0);
        yo9Var.setHint(hi6.M0(2131753974, null));
        yo9Var.setCenterEmptyHint(true);
        yo9Var.setListener(new kx8(this, (byte) 11));
        yo9Var.setDelegate(new tn9(this, (byte) 8));
        addView(yo9Var);
        nr9 nr9Var = new nr9(this, context, (byte) 1);
        this.s = nr9Var;
        nr9Var.setClipChildren(false);
        nr9Var.setClipToPadding(false);
        nr9Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        addView(nr9Var, h3f.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        uu9 uu9Var = new uu9(context, yxbVar);
        this.w = uu9Var;
        ru9 ru9Var = new ru9(this, context);
        this.x = ru9Var;
        ru9Var.addView(uu9Var);
        nr9Var.addView(ru9Var, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            uu9 uu9Var = this.w;
            if (i < uu9Var.getChildCount()) {
                View childAt = uu9Var.getChildAt(i);
                if (childAt instanceof vu9) {
                    vu9 vu9Var = (vu9) childAt;
                    yo9 yo9Var = vu9Var.a;
                    yo9Var.setListener(new mu9(this, vu9Var));
                    yo9Var.setDelegate(new pe8(this, vu9Var, (byte) 26));
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.X5));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        fwb fwbVar;
        super.dispatchDraw(canvas);
        if (this.G != null) {
            rq9 rq9Var = this.F;
            if (rq9Var != null) {
                fwbVar = rq9Var.a.getTextSelectionHelper();
            } else {
                fwbVar = null;
            }
            if (fwbVar != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                j(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    pwb pwbVar = (pwb) arrayList.get(i);
                    canvas.save();
                    canvas.translate(pwbVar.getX(), pwbVar.getY());
                    fwbVar.Y(canvas, this, i);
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
        dtb dtbVar = this.G;
        if (dtbVar == null || i <= 0 || i - 1 >= dtbVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.G.g.get(i2);
    }

    public uu9 getGrid() {
        return this.w;
    }

    public dtb getModel() {
        return this.G;
    }

    public wl0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.I;
    }

    public yo9 getTitleEditText() {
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
                        i = Math.max(i, dtb.n(pagetablecell) + this.G.a(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                dtb dtbVar = this.G;
                if (dtbVar.b != 0 && (i2 = dtbVar.c) != 0) {
                    if (i < 0) {
                        i3 = 0;
                    } else {
                        i3 = i;
                    }
                    if (i3 <= i2) {
                        i2 = i3;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[dtbVar.b];
                    ArrayList arrayList = dtbVar.g;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = dtbVar.b(pagetablecell2);
                        int a = dtbVar.a(pagetablecell2);
                        int o = dtb.o(pagetablecell2);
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
                            for (int i9 = b; i9 < b + o && i9 < dtbVar.b; i9++) {
                                zArr[i9] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{b, i6, o, i8});
                    }
                    int i10 = 1;
                    int i11 = 0;
                    while (true) {
                        i4 = dtbVar.b;
                        if (i11 >= i4) {
                            break;
                        }
                        if (zArr[i11]) {
                            i5 = i10;
                        } else {
                            i5 = i10;
                            identityHashMap.put(dtb.f(), new int[]{i11, i2, i5, i5});
                        }
                        i11++;
                        i10 = i5;
                    }
                    dtbVar.j(identityHashMap, i4);
                    dtbVar.i();
                } else {
                    TL_iv.pageBlockTable pageblocktable = dtbVar.a;
                    if (pageblocktable.rows.isEmpty()) {
                        TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                        ArrayList<TL_iv.pageTableCell> arrayList2 = new ArrayList<>();
                        pagetablerow.cells = arrayList2;
                        arrayList2.add(dtb.f());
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
                            arrayList4.add(dtb.f());
                        }
                    }
                    dtbVar.i();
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
        uu9 uu9Var = this.w;
        if (uu9Var != null) {
            uu9Var.invalidate();
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        yo9 yo9Var;
        Layout layout;
        if (this.G != null) {
            yo9 yo9Var2 = this.r;
            Layout layout2 = yo9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new nu9(this, layout2, yo9Var2.getPaddingLeft() + yo9Var2.getLeft(), yo9Var2.getPaddingTop() + yo9Var2.getTop()));
            }
            int size = this.G.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.G.g.get(i);
                uu9 uu9Var = this.w;
                vu9 m = uu9Var.m(pagetablecell);
                if (m != null && (layout = (yo9Var = m.a).getLayout()) != null) {
                    nr9 nr9Var = this.s;
                    int left = nr9Var.getLeft();
                    ru9 ru9Var = this.x;
                    int paddingLeft = yo9Var.getPaddingLeft() + yo9Var.getLeft() + m.getLeft() + ((uu9Var.getLeft() + (ru9Var.getLeft() + left)) - nr9Var.getScrollX());
                    int top = nr9Var.getTop();
                    arrayList.add(new ou9(layout, paddingLeft, yo9Var.getPaddingTop() + yo9Var.getTop() + m.getTop() + uu9Var.getTop() + ru9Var.getTop() + top, this.G.b(pagetablecell) + 10, pagetablecell));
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
                        i = Math.max(i, dtb.o(pagetablecell) + this.G.b(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                dtb dtbVar = this.G;
                int i5 = dtbVar.b;
                if (i5 != 0 && dtbVar.c != 0) {
                    if (i < 0) {
                        i2 = 0;
                    } else {
                        i2 = i;
                    }
                    if (i2 <= i5) {
                        i5 = i2;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[dtbVar.c];
                    ArrayList arrayList = dtbVar.g;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = dtbVar.b(pagetablecell2);
                        int a = dtbVar.a(pagetablecell2);
                        int o = dtb.o(pagetablecell2);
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
                            for (int i8 = a; i8 < a + i7 && i8 < dtbVar.c; i8++) {
                                zArr[i8] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{i4, a, o, i7});
                    }
                    int i9 = 1;
                    int i10 = 0;
                    while (i10 < dtbVar.c) {
                        if (zArr[i10]) {
                            i3 = i9;
                        } else {
                            i3 = i9;
                            identityHashMap.put(dtb.f(), new int[]{i5, i10, i3, i3});
                        }
                        i10++;
                        i9 = i3;
                    }
                    dtbVar.j(identityHashMap, dtbVar.b + i9);
                    dtbVar.i();
                } else {
                    TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                    pagetablerow.cells = new ArrayList<>();
                    int max = Math.max(dtbVar.c, 1);
                    for (int i11 = 0; i11 < max; i11++) {
                        pagetablerow.cells.add(dtb.f());
                    }
                    dtbVar.a.rows.add(pagetablerow);
                    dtbVar.i();
                }
                x();
                s(i, 0);
                v();
            }
        }
    }

    public final int l(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        dtb dtbVar = this.G;
        if (dtbVar == null || (indexOf = dtbVar.g.indexOf(pagetablecell)) < 0) {
            return -1;
        }
        return indexOf + 1;
    }

    public final yo9 n(int i) {
        vu9 m;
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
            nr9 nr9Var = this.s;
            int left = i - nr9Var.getLeft();
            ru9 ru9Var = this.x;
            uu9 uu9Var = this.w;
            int scrollX = nr9Var.getScrollX() + ((left - ru9Var.getLeft()) - uu9Var.getLeft());
            int top = ((i2 - nr9Var.getTop()) - ru9Var.getTop()) - uu9Var.getTop();
            for (int i3 = 0; i3 < uu9Var.getChildCount(); i3++) {
                View childAt = uu9Var.getChildAt(i3);
                if (childAt instanceof vu9) {
                    vu9 vu9Var = (vu9) childAt;
                    if (scrollX >= vu9Var.getLeft() && scrollX < vu9Var.getRight() && top >= vu9Var.getTop() && top < vu9Var.getBottom()) {
                        return vu9Var.b;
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
        int d = c9f.d(this.a);
        if (!this.E) {
            d = i7;
            i7 = d;
        }
        yo9 yo9Var = this.r;
        int measuredHeight = yo9Var.getMeasuredHeight();
        wl0 wl0Var = this.a;
        int i8 = 0;
        if (wl0Var != null && (i5 = wl0Var.l) > 0) {
            i8 = bm.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        yo9Var.layout(bm.M(16.0f) + d, i8, o40.d(16.0f, i9, bm.M(16.0f) + d), i10);
        int M = bm.M(9.0f) + i10;
        nr9 nr9Var = this.s;
        nr9Var.layout(d, M, i9, nr9Var.getMeasuredHeight() + M);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        int i6 = 0;
        int max = Math.max(0, (size - this.c) - c9f.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (bm.M(16.0f) << 1)), 1073741824);
        yo9 yo9Var = this.r;
        yo9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = yo9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        nr9 nr9Var = this.s;
        nr9Var.measure(makeMeasureSpec2, 0);
        wl0 wl0Var = this.a;
        if (wl0Var == null || (i5 = wl0Var.l) <= 0) {
            i3 = 0;
        } else {
            i3 = bm.M(((i5 - 1) << 4) + 10);
        }
        wl0 wl0Var2 = this.a;
        if (wl0Var2 != null && (i4 = wl0Var2.m) > 0) {
            i6 = bm.M(((i4 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, nr9Var.getMeasuredHeight() + bm.M(9.0f) + i6 + i3 + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.G != null) {
            nr9 nr9Var = this.s;
            int left = i - nr9Var.getLeft();
            ru9 ru9Var = this.x;
            uu9 uu9Var = this.w;
            int scrollX = nr9Var.getScrollX() + ((left - ru9Var.getLeft()) - uu9Var.getLeft());
            int top = ((i2 - nr9Var.getTop()) - ru9Var.getTop()) - uu9Var.getTop();
            dtb dtbVar = uu9Var.a;
            if (dtbVar != null && top >= (i3 = uu9Var.f[dtbVar.b])) {
                if (top < bm.M(4.0f) + bm.M(16.0f) + i3) {
                    int i4 = 1;
                    if (uu9Var.u()) {
                        int j = uu9Var.j();
                        int q = uu9Var.q();
                        if (j >= 0) {
                            int[] iArr = uu9Var.e;
                            if (scrollX >= iArr[j] && scrollX < iArr[q + 1]) {
                                return j;
                            }
                            return -1;
                        }
                        return -1;
                    }
                    TL_iv.pageTableCell a2 = uu9Var.a();
                    if (a2 != null && (a = uu9Var.a.a(a2)) >= 0) {
                        int i5 = a2.colspan;
                        if (i5 != 0) {
                            i4 = i5;
                        }
                        int[] iArr2 = uu9Var.e;
                        int i6 = iArr2[a];
                        int i7 = iArr2[Math.min(i4 + a, uu9Var.a.c)];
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

    public final vu9 q(yo9 yo9Var) {
        for (ViewParent parent = yo9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof vu9) {
                return (vu9) parent;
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
            nr9 nr9Var = this.s;
            int left = i - nr9Var.getLeft();
            ru9 ru9Var = this.x;
            uu9 uu9Var = this.w;
            int scrollX = nr9Var.getScrollX() + ((left - ru9Var.getLeft()) - uu9Var.getLeft());
            int top = ((i2 - nr9Var.getTop()) - ru9Var.getTop()) - uu9Var.getTop();
            if (uu9Var.a != null && scrollX >= (uu9Var.e[0] - bm.M(16.0f)) - bm.M(4.0f) && scrollX < uu9Var.e[0]) {
                int i3 = 1;
                if (uu9Var.v()) {
                    int k = uu9Var.k();
                    int r = uu9Var.r();
                    if (k >= 0) {
                        int[] iArr = uu9Var.f;
                        if (top >= iArr[k] && top < iArr[r + 1]) {
                            return k;
                        }
                        return -1;
                    }
                    return -1;
                }
                TL_iv.pageTableCell a = uu9Var.a();
                if (a != null && (b = uu9Var.a.b(a)) >= 0) {
                    int i4 = a.rowspan;
                    if (i4 != 0) {
                        i3 = i4;
                    }
                    int[] iArr2 = uu9Var.f;
                    int i5 = iArr2[b];
                    int i6 = iArr2[Math.min(i3 + b, uu9Var.a.b)];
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
        dtb dtbVar = this.G;
        if (dtbVar != null && (i3 = dtbVar.b) != 0 && dtbVar.c != 0) {
            TL_iv.pageTableCell pagetablecell = this.G.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.G.c - 1))];
            if (pagetablecell != null) {
                post(new dk9(this, pagetablecell, (byte) 20));
            }
        }
    }

    public void setCellSelectionListener(pu9 pu9Var) {
        this.J = pu9Var;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            uu9 uu9Var = this.w;
            if (i < uu9Var.getChildCount()) {
                View childAt = uu9Var.getChildAt(i);
                if (childAt instanceof vu9) {
                    ((vu9) childAt).setLocked(z);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean t() {
        dtb dtbVar = this.G;
        if (dtbVar == null || dtbVar.g.isEmpty()) {
            return false;
        }
        vu9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(0));
        if (m == null) {
            return false;
        }
        yo9 yo9Var = m.a;
        yo9Var.P();
        yo9Var.setSelection(0);
        return true;
    }

    public final boolean u(vu9 vu9Var, boolean z) {
        int indexOf;
        int i;
        dtb dtbVar = this.G;
        if (dtbVar != null && (indexOf = dtbVar.g.indexOf(vu9Var.b)) >= 0) {
            if (z) {
                i = indexOf - 1;
            } else {
                i = indexOf + 1;
            }
            if (i >= 0 && i < this.G.g.size()) {
                vu9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(i));
                if (m != null) {
                    yo9 yo9Var = m.a;
                    yo9Var.P();
                    yo9Var.setSelection(yo9Var.length());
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
        uu9 uu9Var;
        yo9 yo9Var = this.r;
        yo9Var.updateColors();
        int i = cyb.A6;
        yxb yxbVar = this.n;
        int u0 = cyb.u0(i, yxbVar);
        yo9Var.setTextColor(u0);
        yo9Var.setHintTextColor(cyb.p1(0.35f, u0));
        int i2 = 0;
        while (true) {
            uu9Var = this.w;
            if (i2 >= uu9Var.getChildCount()) {
                break;
            }
            View childAt = uu9Var.getChildAt(i2);
            if (childAt instanceof vu9) {
                ((vu9) childAt).a.updateColors();
            }
            i2++;
        }
        uu9Var.b();
        try {
            if (getBackground() instanceof qp9) {
                ((qp9) getBackground()).a(cyb.u0(cyb.X5, yxbVar));
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    public final void v() {
        z();
        pu9 pu9Var = this.J;
        if (pu9Var != null) {
            jr9 jr9Var = ((kq9) pu9Var).a;
            if (this == jr9Var.r4) {
                if (this.I.isEmpty()) {
                    jr9Var.P2();
                } else if (!jr9Var.K3) {
                    jr9Var.O4(this);
                }
            }
        }
    }

    public final void w() {
        wl0 wl0Var = this.a;
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = hv9.f(this.r.getText());
            }
        }
    }

    public final void x() {
        uu9 uu9Var = this.w;
        uu9Var.s();
        uu9Var.requestLayout();
        uu9Var.invalidate();
        A();
        rq9 rq9Var = this.F;
        if (rq9Var != null && this.a != null) {
            rq9Var.a();
        }
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        dtb dtbVar = this.G;
        if (dtbVar != null && pagetablecell != null) {
            int b = dtbVar.b(pagetablecell);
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
                            dtb dtbVar2 = this.G;
                            TL_iv.pageTableCell pagetablecell3 = dtbVar2.d[min][min2];
                            int i11 = dtbVar2.e[min][min2];
                            int i12 = dtbVar2.f[min][min2];
                            int min5 = Math.min(dtbVar2.b - 1, (dtb.o(pagetablecell3) + i11) - 1);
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
