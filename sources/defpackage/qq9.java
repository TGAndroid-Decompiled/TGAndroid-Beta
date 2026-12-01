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
public final class qq9 extends tj9 implements vsb, drb {
    public boolean E;
    public pm9 F;
    public dob G;
    public boolean H;
    public final LinkedHashSet I;
    public nq9 J;
    public final q82 K;
    public final ysb n;
    public final wk9 r;
    public final ln9 s;
    public final sq9 w;
    public final pq9 x;
    public final ArrayList y;

    public qq9(Context context, ysb ysbVar) {
        super(context);
        this.y = new ArrayList();
        this.I = new LinkedHashSet();
        this.K = new q82(this, (byte) 4);
        this.n = ysbVar;
        setClipChildren(false);
        setClipToPadding(false);
        wk9 wk9Var = new wk9(context, ysbVar);
        this.r = wk9Var;
        wk9Var.setAllowNewlines(false);
        wk9Var.setInputType(147457);
        wk9Var.setGravity(49);
        wk9Var.setTextSize(1, Math.max(8, vja.S0 - 2));
        wk9Var.setIncludeFontPadding(false);
        wk9Var.setMinHeight(0);
        wk9Var.setBackground(null);
        wk9Var.setPadding(gl.M(2.0f), gl.M(4.0f), gl.M(2.0f), 0);
        wk9Var.setHint(ve6.M0(2131753974, null));
        wk9Var.setCenterEmptyHint(true);
        wk9Var.setListener(new ac9(this, (byte) 6));
        wk9Var.setDelegate(new fg9(this, (byte) 9));
        addView(wk9Var);
        ln9 ln9Var = new ln9(this, context, (byte) 1);
        this.s = ln9Var;
        ln9Var.setClipChildren(false);
        ln9Var.setClipToPadding(false);
        ln9Var.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
        addView(ln9Var, uxe.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        sq9 sq9Var = new sq9(context, ysbVar);
        this.w = sq9Var;
        pq9 pq9Var = new pq9(this, context);
        this.x = pq9Var;
        pq9Var.addView(sq9Var);
        ln9Var.addView(pq9Var, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            sq9 sq9Var = this.w;
            if (i < sq9Var.getChildCount()) {
                View childAt = sq9Var.getChildAt(i);
                if (childAt instanceof tq9) {
                    tq9 tq9Var = (tq9) childAt;
                    wk9 wk9Var = tq9Var.a;
                    wk9Var.setListener(new kq9(this, tq9Var));
                    wk9Var.setDelegate(new vc8(this, tq9Var, (byte) 25));
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.d6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        erb erbVar;
        super.dispatchDraw(canvas);
        if (this.G != null) {
            pm9 pm9Var = this.F;
            if (pm9Var != null) {
                erbVar = pm9Var.a.getTextSelectionHelper();
            } else {
                erbVar = null;
            }
            if (erbVar != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                k(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    orb orbVar = (orb) arrayList.get(i);
                    canvas.save();
                    canvas.translate(orbVar.getX(), orbVar.getY());
                    erbVar.Y(canvas, this, i);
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
        dob dobVar = this.G;
        if (dobVar == null || i <= 0 || i - 1 >= dobVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.G.g.get(i2);
    }

    public sq9 getGrid() {
        return this.w;
    }

    public dob getModel() {
        return this.G;
    }

    public xk0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.I;
    }

    public wk9 getTitleEditText() {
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
                        i = Math.max(i, dob.n(pagetablecell) + this.G.a(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                dob dobVar = this.G;
                if (dobVar.b != 0 && (i2 = dobVar.c) != 0) {
                    if (i < 0) {
                        i3 = 0;
                    } else {
                        i3 = i;
                    }
                    if (i3 <= i2) {
                        i2 = i3;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[dobVar.b];
                    ArrayList arrayList = dobVar.g;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = dobVar.b(pagetablecell2);
                        int a = dobVar.a(pagetablecell2);
                        int o = dob.o(pagetablecell2);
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
                            for (int i9 = b; i9 < b + o && i9 < dobVar.b; i9++) {
                                zArr[i9] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{b, i6, o, i8});
                    }
                    int i10 = 1;
                    int i11 = 0;
                    while (true) {
                        i4 = dobVar.b;
                        if (i11 >= i4) {
                            break;
                        }
                        if (zArr[i11]) {
                            i5 = i10;
                        } else {
                            i5 = i10;
                            identityHashMap.put(dob.f(), new int[]{i11, i2, i5, i5});
                        }
                        i11++;
                        i10 = i5;
                    }
                    dobVar.j(identityHashMap, i4);
                    dobVar.i();
                } else {
                    TL_iv.pageBlockTable pageblocktable = dobVar.a;
                    if (pageblocktable.rows.isEmpty()) {
                        TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                        ArrayList<TL_iv.pageTableCell> arrayList2 = new ArrayList<>();
                        pagetablerow.cells = arrayList2;
                        arrayList2.add(dob.f());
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
                            arrayList4.add(dob.f());
                        }
                    }
                    dobVar.i();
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
        sq9 sq9Var = this.w;
        if (sq9Var != null) {
            sq9Var.invalidate();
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
                        i = Math.max(i, dob.o(pagetablecell) + this.G.b(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                dob dobVar = this.G;
                int i5 = dobVar.b;
                if (i5 != 0 && dobVar.c != 0) {
                    if (i < 0) {
                        i2 = 0;
                    } else {
                        i2 = i;
                    }
                    if (i2 <= i5) {
                        i5 = i2;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[dobVar.c];
                    ArrayList arrayList = dobVar.g;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = dobVar.b(pagetablecell2);
                        int a = dobVar.a(pagetablecell2);
                        int o = dob.o(pagetablecell2);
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
                            for (int i8 = a; i8 < a + i7 && i8 < dobVar.c; i8++) {
                                zArr[i8] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{i4, a, o, i7});
                    }
                    int i9 = 1;
                    int i10 = 0;
                    while (i10 < dobVar.c) {
                        if (zArr[i10]) {
                            i3 = i9;
                        } else {
                            i3 = i9;
                            identityHashMap.put(dob.f(), new int[]{i5, i10, i3, i3});
                        }
                        i10++;
                        i9 = i3;
                    }
                    dobVar.j(identityHashMap, dobVar.b + i9);
                    dobVar.i();
                } else {
                    TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                    pagetablerow.cells = new ArrayList<>();
                    int max = Math.max(dobVar.c, 1);
                    for (int i11 = 0; i11 < max; i11++) {
                        pagetablerow.cells.add(dob.f());
                    }
                    dobVar.a.rows.add(pagetablerow);
                    dobVar.i();
                }
                x();
                s(i, 0);
                v();
            }
        }
    }

    @Override
    public final void k(ArrayList arrayList) {
        wk9 wk9Var;
        Layout layout;
        if (this.G != null) {
            wk9 wk9Var2 = this.r;
            Layout layout2 = wk9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new lq9(this, layout2, wk9Var2.getPaddingLeft() + wk9Var2.getLeft(), wk9Var2.getPaddingTop() + wk9Var2.getTop()));
            }
            int size = this.G.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.G.g.get(i);
                sq9 sq9Var = this.w;
                tq9 m = sq9Var.m(pagetablecell);
                if (m != null && (layout = (wk9Var = m.a).getLayout()) != null) {
                    ln9 ln9Var = this.s;
                    int left = ln9Var.getLeft();
                    pq9 pq9Var = this.x;
                    int paddingLeft = wk9Var.getPaddingLeft() + wk9Var.getLeft() + m.getLeft() + ((sq9Var.getLeft() + (pq9Var.getLeft() + left)) - ln9Var.getScrollX());
                    int top = ln9Var.getTop();
                    arrayList.add(new mq9(layout, paddingLeft, wk9Var.getPaddingTop() + wk9Var.getTop() + m.getTop() + sq9Var.getTop() + pq9Var.getTop() + top, this.G.b(pagetablecell) + 10, pagetablecell));
                }
            }
        }
    }

    public final int m(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        dob dobVar = this.G;
        if (dobVar == null || (indexOf = dobVar.g.indexOf(pagetablecell)) < 0) {
            return -1;
        }
        return indexOf + 1;
    }

    public final wk9 n(int i) {
        tq9 m;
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
            ln9 ln9Var = this.s;
            int left = i - ln9Var.getLeft();
            pq9 pq9Var = this.x;
            sq9 sq9Var = this.w;
            int scrollX = ln9Var.getScrollX() + ((left - pq9Var.getLeft()) - sq9Var.getLeft());
            int top = ((i2 - ln9Var.getTop()) - pq9Var.getTop()) - sq9Var.getTop();
            for (int i3 = 0; i3 < sq9Var.getChildCount(); i3++) {
                View childAt = sq9Var.getChildAt(i3);
                if (childAt instanceof tq9) {
                    tq9 tq9Var = (tq9) childAt;
                    if (scrollX >= tq9Var.getLeft() && scrollX < tq9Var.getRight() && top >= tq9Var.getTop() && top < tq9Var.getBottom()) {
                        return tq9Var.b;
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
        int d = m3f.d(this.a);
        if (!this.E) {
            d = i7;
            i7 = d;
        }
        wk9 wk9Var = this.r;
        int measuredHeight = wk9Var.getMeasuredHeight();
        xk0 xk0Var = this.a;
        int i8 = 0;
        if (xk0Var != null && (i5 = xk0Var.l) > 0) {
            i8 = gl.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        wk9Var.layout(gl.M(16.0f) + d, i8, m00.d(16.0f, i9, gl.M(16.0f) + d), i10);
        int M = gl.M(9.0f) + i10;
        ln9 ln9Var = this.s;
        ln9Var.layout(d, M, i9, ln9Var.getMeasuredHeight() + M);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        int i6 = 0;
        int max = Math.max(0, (size - this.c) - m3f.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (gl.M(16.0f) << 1)), 1073741824);
        wk9 wk9Var = this.r;
        wk9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = wk9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        ln9 ln9Var = this.s;
        ln9Var.measure(makeMeasureSpec2, 0);
        xk0 xk0Var = this.a;
        if (xk0Var == null || (i5 = xk0Var.l) <= 0) {
            i3 = 0;
        } else {
            i3 = gl.M(((i5 - 1) << 4) + 10);
        }
        xk0 xk0Var2 = this.a;
        if (xk0Var2 != null && (i4 = xk0Var2.m) > 0) {
            i6 = gl.M(((i4 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, ln9Var.getMeasuredHeight() + gl.M(9.0f) + i6 + i3 + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.G != null) {
            ln9 ln9Var = this.s;
            int left = i - ln9Var.getLeft();
            pq9 pq9Var = this.x;
            sq9 sq9Var = this.w;
            int scrollX = ln9Var.getScrollX() + ((left - pq9Var.getLeft()) - sq9Var.getLeft());
            int top = ((i2 - ln9Var.getTop()) - pq9Var.getTop()) - sq9Var.getTop();
            dob dobVar = sq9Var.a;
            if (dobVar != null && top >= (i3 = sq9Var.f[dobVar.b])) {
                if (top < gl.M(4.0f) + gl.M(16.0f) + i3) {
                    int i4 = 1;
                    if (sq9Var.u()) {
                        int j = sq9Var.j();
                        int q = sq9Var.q();
                        if (j >= 0) {
                            int[] iArr = sq9Var.e;
                            if (scrollX >= iArr[j] && scrollX < iArr[q + 1]) {
                                return j;
                            }
                            return -1;
                        }
                        return -1;
                    }
                    TL_iv.pageTableCell a2 = sq9Var.a();
                    if (a2 != null && (a = sq9Var.a.a(a2)) >= 0) {
                        int i5 = a2.colspan;
                        if (i5 != 0) {
                            i4 = i5;
                        }
                        int[] iArr2 = sq9Var.e;
                        int i6 = iArr2[a];
                        int i7 = iArr2[Math.min(i4 + a, sq9Var.a.c)];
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

    public final tq9 q(wk9 wk9Var) {
        for (ViewParent parent = wk9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof tq9) {
                return (tq9) parent;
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
            ln9 ln9Var = this.s;
            int left = i - ln9Var.getLeft();
            pq9 pq9Var = this.x;
            sq9 sq9Var = this.w;
            int scrollX = ln9Var.getScrollX() + ((left - pq9Var.getLeft()) - sq9Var.getLeft());
            int top = ((i2 - ln9Var.getTop()) - pq9Var.getTop()) - sq9Var.getTop();
            if (sq9Var.a != null && scrollX >= (sq9Var.e[0] - gl.M(16.0f)) - gl.M(4.0f) && scrollX < sq9Var.e[0]) {
                int i3 = 1;
                if (sq9Var.v()) {
                    int k = sq9Var.k();
                    int r = sq9Var.r();
                    if (k >= 0) {
                        int[] iArr = sq9Var.f;
                        if (top >= iArr[k] && top < iArr[r + 1]) {
                            return k;
                        }
                        return -1;
                    }
                    return -1;
                }
                TL_iv.pageTableCell a = sq9Var.a();
                if (a != null && (b = sq9Var.a.b(a)) >= 0) {
                    int i4 = a.rowspan;
                    if (i4 != 0) {
                        i3 = i4;
                    }
                    int[] iArr2 = sq9Var.f;
                    int i5 = iArr2[b];
                    int i6 = iArr2[Math.min(i3 + b, sq9Var.a.b)];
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
        dob dobVar = this.G;
        if (dobVar != null && (i3 = dobVar.b) != 0 && dobVar.c != 0) {
            TL_iv.pageTableCell pagetablecell = this.G.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.G.c - 1))];
            if (pagetablecell != null) {
                post(new iq9(this, pagetablecell, (byte) 0));
            }
        }
    }

    public void setCellSelectionListener(nq9 nq9Var) {
        this.J = nq9Var;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            sq9 sq9Var = this.w;
            if (i < sq9Var.getChildCount()) {
                View childAt = sq9Var.getChildAt(i);
                if (childAt instanceof tq9) {
                    ((tq9) childAt).setLocked(z);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean t() {
        dob dobVar = this.G;
        if (dobVar == null || dobVar.g.isEmpty()) {
            return false;
        }
        tq9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(0));
        if (m == null) {
            return false;
        }
        wk9 wk9Var = m.a;
        wk9Var.O();
        wk9Var.setSelection(0);
        return true;
    }

    public final boolean u(tq9 tq9Var, boolean z) {
        int indexOf;
        int i;
        dob dobVar = this.G;
        if (dobVar != null && (indexOf = dobVar.g.indexOf(tq9Var.b)) >= 0) {
            if (z) {
                i = indexOf - 1;
            } else {
                i = indexOf + 1;
            }
            if (i >= 0 && i < this.G.g.size()) {
                tq9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(i));
                if (m != null) {
                    wk9 wk9Var = m.a;
                    wk9Var.O();
                    wk9Var.setSelection(wk9Var.length());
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
        sq9 sq9Var;
        wk9 wk9Var = this.r;
        wk9Var.updateColors();
        int i = ctb.G6;
        ysb ysbVar = this.n;
        int v0 = ctb.v0(i, ysbVar);
        wk9Var.setTextColor(v0);
        wk9Var.setHintTextColor(ctb.p1(0.35f, v0));
        int i2 = 0;
        while (true) {
            sq9Var = this.w;
            if (i2 >= sq9Var.getChildCount()) {
                break;
            }
            View childAt = sq9Var.getChildAt(i2);
            if (childAt instanceof tq9) {
                ((tq9) childAt).a.updateColors();
            }
            i2++;
        }
        sq9Var.b();
        try {
            if (getBackground() instanceof nl9) {
                ((nl9) getBackground()).a(ctb.v0(ctb.d6, ysbVar));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public final void v() {
        z();
        nq9 nq9Var = this.J;
        if (nq9Var != null) {
            hn9 hn9Var = ((gm9) nq9Var).a;
            if (this == hn9Var.q4) {
                if (this.I.isEmpty()) {
                    hn9Var.O2();
                } else if (!hn9Var.J3) {
                    hn9Var.N4(this);
                }
            }
        }
    }

    public final void w() {
        xk0 xk0Var = this.a;
        if (xk0Var != null) {
            TL_iv.PageBlock pageBlock = xk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = fr9.f(this.r.getText());
            }
        }
    }

    public final void x() {
        sq9 sq9Var = this.w;
        sq9Var.s();
        sq9Var.requestLayout();
        sq9Var.invalidate();
        A();
        pm9 pm9Var = this.F;
        if (pm9Var != null && this.a != null) {
            pm9Var.a();
        }
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        dob dobVar = this.G;
        if (dobVar != null && pagetablecell != null) {
            int b = dobVar.b(pagetablecell);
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
                            dob dobVar2 = this.G;
                            TL_iv.pageTableCell pagetablecell3 = dobVar2.d[min][min2];
                            int i11 = dobVar2.e[min][min2];
                            int i12 = dobVar2.f[min][min2];
                            int min5 = Math.min(dobVar2.b - 1, (dob.o(pagetablecell3) + i11) - 1);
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
