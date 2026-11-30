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
public final class np9 extends qi9 implements qrb, xpb {
    public boolean E;
    public ml9 F;
    public xmb G;
    public boolean H;
    public final LinkedHashSet I;
    public kp9 J;
    public final v72 K;
    public final trb n;
    public final tj9 r;
    public final im9 s;
    public final pp9 w;
    public final mp9 x;
    public final ArrayList y;

    public np9(Context context, trb trbVar) {
        super(context);
        this.y = new ArrayList();
        this.I = new LinkedHashSet();
        this.K = new v72(this, (byte) 4);
        this.n = trbVar;
        setClipChildren(false);
        setClipToPadding(false);
        tj9 tj9Var = new tj9(context, trbVar);
        this.r = tj9Var;
        tj9Var.setAllowNewlines(false);
        tj9Var.setInputType(147457);
        tj9Var.setGravity(49);
        tj9Var.setTextSize(1, Math.max(8, qia.S0 - 2));
        tj9Var.setIncludeFontPadding(false);
        tj9Var.setMinHeight(0);
        tj9Var.setBackground(null);
        tj9Var.setPadding(hl.M(2.0f), hl.M(4.0f), hl.M(2.0f), 0);
        tj9Var.setHint(xd6.M0(2131753974, null));
        tj9Var.setCenterEmptyHint(true);
        tj9Var.setListener(new eb9(this, (byte) 5));
        tj9Var.setDelegate(new pi9(this, (byte) 8));
        addView(tj9Var);
        im9 im9Var = new im9(this, context, (byte) 1);
        this.s = im9Var;
        im9Var.setClipChildren(false);
        im9Var.setClipToPadding(false);
        im9Var.setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
        addView(im9Var, rwe.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        pp9 pp9Var = new pp9(context, trbVar);
        this.w = pp9Var;
        mp9 mp9Var = new mp9(this, context);
        this.x = mp9Var;
        mp9Var.addView(pp9Var);
        im9Var.addView(mp9Var, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void B() {
        int i = 0;
        while (true) {
            pp9 pp9Var = this.w;
            if (i < pp9Var.getChildCount()) {
                View childAt = pp9Var.getChildAt(i);
                if (childAt instanceof qp9) {
                    qp9 qp9Var = (qp9) childAt;
                    tj9 tj9Var = qp9Var.a;
                    tj9Var.setListener(new hp9(this, qp9Var));
                    tj9Var.setDelegate(new rb8(this, qp9Var, (byte) 25));
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ypb ypbVar;
        super.dispatchDraw(canvas);
        if (this.G != null) {
            ml9 ml9Var = this.F;
            if (ml9Var != null) {
                ypbVar = ml9Var.a.getTextSelectionHelper();
            } else {
                ypbVar = null;
            }
            if (ypbVar != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                k(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    iqb iqbVar = (iqb) arrayList.get(i);
                    canvas.save();
                    canvas.translate(iqbVar.getX(), iqbVar.getY());
                    ypbVar.Y(canvas, this, i);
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
        xmb xmbVar = this.G;
        if (xmbVar == null || i <= 0 || i - 1 >= xmbVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.G.g.get(i2);
    }

    public pp9 getGrid() {
        return this.w;
    }

    public xmb getModel() {
        return this.G;
    }

    public mk0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.I;
    }

    public tj9 getTitleEditText() {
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
                        i = Math.max(i, xmb.n(pagetablecell) + this.G.a(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                xmb xmbVar = this.G;
                if (xmbVar.b != 0 && (i2 = xmbVar.c) != 0) {
                    if (i < 0) {
                        i3 = 0;
                    } else {
                        i3 = i;
                    }
                    if (i3 <= i2) {
                        i2 = i3;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[xmbVar.b];
                    ArrayList arrayList = xmbVar.g;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = xmbVar.b(pagetablecell2);
                        int a = xmbVar.a(pagetablecell2);
                        int o = xmb.o(pagetablecell2);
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
                            for (int i9 = b; i9 < b + o && i9 < xmbVar.b; i9++) {
                                zArr[i9] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{b, i6, o, i8});
                    }
                    int i10 = 1;
                    int i11 = 0;
                    while (true) {
                        i4 = xmbVar.b;
                        if (i11 >= i4) {
                            break;
                        }
                        if (zArr[i11]) {
                            i5 = i10;
                        } else {
                            i5 = i10;
                            identityHashMap.put(xmb.f(), new int[]{i11, i2, i5, i5});
                        }
                        i11++;
                        i10 = i5;
                    }
                    xmbVar.j(identityHashMap, i4);
                    xmbVar.i();
                } else {
                    TL_iv.pageBlockTable pageblocktable = xmbVar.a;
                    if (pageblocktable.rows.isEmpty()) {
                        TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                        ArrayList<TL_iv.pageTableCell> arrayList2 = new ArrayList<>();
                        pagetablerow.cells = arrayList2;
                        arrayList2.add(xmb.f());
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
                            arrayList4.add(xmb.f());
                        }
                    }
                    xmbVar.i();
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
        pp9 pp9Var = this.w;
        if (pp9Var != null) {
            pp9Var.invalidate();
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
                        i = Math.max(i, xmb.o(pagetablecell) + this.G.b(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                xmb xmbVar = this.G;
                int i5 = xmbVar.b;
                if (i5 != 0 && xmbVar.c != 0) {
                    if (i < 0) {
                        i2 = 0;
                    } else {
                        i2 = i;
                    }
                    if (i2 <= i5) {
                        i5 = i2;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[xmbVar.c];
                    ArrayList arrayList = xmbVar.g;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = xmbVar.b(pagetablecell2);
                        int a = xmbVar.a(pagetablecell2);
                        int o = xmb.o(pagetablecell2);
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
                            for (int i8 = a; i8 < a + i7 && i8 < xmbVar.c; i8++) {
                                zArr[i8] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{i4, a, o, i7});
                    }
                    int i9 = 1;
                    int i10 = 0;
                    while (i10 < xmbVar.c) {
                        if (zArr[i10]) {
                            i3 = i9;
                        } else {
                            i3 = i9;
                            identityHashMap.put(xmb.f(), new int[]{i5, i10, i3, i3});
                        }
                        i10++;
                        i9 = i3;
                    }
                    xmbVar.j(identityHashMap, xmbVar.b + i9);
                    xmbVar.i();
                } else {
                    TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                    pagetablerow.cells = new ArrayList<>();
                    int max = Math.max(xmbVar.c, 1);
                    for (int i11 = 0; i11 < max; i11++) {
                        pagetablerow.cells.add(xmb.f());
                    }
                    xmbVar.a.rows.add(pagetablerow);
                    xmbVar.i();
                }
                x();
                s(i, 0);
                v();
            }
        }
    }

    @Override
    public final void k(ArrayList arrayList) {
        tj9 tj9Var;
        Layout layout;
        if (this.G != null) {
            tj9 tj9Var2 = this.r;
            Layout layout2 = tj9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new ip9(this, layout2, tj9Var2.getPaddingLeft() + tj9Var2.getLeft(), tj9Var2.getPaddingTop() + tj9Var2.getTop()));
            }
            int size = this.G.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.G.g.get(i);
                pp9 pp9Var = this.w;
                qp9 m = pp9Var.m(pagetablecell);
                if (m != null && (layout = (tj9Var = m.a).getLayout()) != null) {
                    im9 im9Var = this.s;
                    int left = im9Var.getLeft();
                    mp9 mp9Var = this.x;
                    int paddingLeft = tj9Var.getPaddingLeft() + tj9Var.getLeft() + m.getLeft() + ((pp9Var.getLeft() + (mp9Var.getLeft() + left)) - im9Var.getScrollX());
                    int top = im9Var.getTop();
                    arrayList.add(new jp9(layout, paddingLeft, tj9Var.getPaddingTop() + tj9Var.getTop() + m.getTop() + pp9Var.getTop() + mp9Var.getTop() + top, this.G.b(pagetablecell) + 10, pagetablecell));
                }
            }
        }
    }

    public final int m(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        xmb xmbVar = this.G;
        if (xmbVar == null || (indexOf = xmbVar.g.indexOf(pagetablecell)) < 0) {
            return -1;
        }
        return indexOf + 1;
    }

    public final tj9 n(int i) {
        qp9 m;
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
            im9 im9Var = this.s;
            int left = i - im9Var.getLeft();
            mp9 mp9Var = this.x;
            pp9 pp9Var = this.w;
            int scrollX = im9Var.getScrollX() + ((left - mp9Var.getLeft()) - pp9Var.getLeft());
            int top = ((i2 - im9Var.getTop()) - mp9Var.getTop()) - pp9Var.getTop();
            for (int i3 = 0; i3 < pp9Var.getChildCount(); i3++) {
                View childAt = pp9Var.getChildAt(i3);
                if (childAt instanceof qp9) {
                    qp9 qp9Var = (qp9) childAt;
                    if (scrollX >= qp9Var.getLeft() && scrollX < qp9Var.getRight() && top >= qp9Var.getTop() && top < qp9Var.getBottom()) {
                        return qp9Var.b;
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
        int d = j2f.d(this.a);
        if (!this.E) {
            d = i7;
            i7 = d;
        }
        tj9 tj9Var = this.r;
        int measuredHeight = tj9Var.getMeasuredHeight();
        mk0 mk0Var = this.a;
        int i8 = 0;
        if (mk0Var != null && (i5 = mk0Var.l) > 0) {
            i8 = hl.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        tj9Var.layout(hl.M(16.0f) + d, i8, b00.d(16.0f, i9, hl.M(16.0f) + d), i10);
        int M = hl.M(9.0f) + i10;
        im9 im9Var = this.s;
        im9Var.layout(d, M, i9, im9Var.getMeasuredHeight() + M);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        int i6 = 0;
        int max = Math.max(0, (size - this.c) - j2f.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (hl.M(16.0f) << 1)), 1073741824);
        tj9 tj9Var = this.r;
        tj9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = tj9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        im9 im9Var = this.s;
        im9Var.measure(makeMeasureSpec2, 0);
        mk0 mk0Var = this.a;
        if (mk0Var == null || (i5 = mk0Var.l) <= 0) {
            i3 = 0;
        } else {
            i3 = hl.M(((i5 - 1) << 4) + 10);
        }
        mk0 mk0Var2 = this.a;
        if (mk0Var2 != null && (i4 = mk0Var2.m) > 0) {
            i6 = hl.M(((i4 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, im9Var.getMeasuredHeight() + hl.M(9.0f) + i6 + i3 + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.G != null) {
            im9 im9Var = this.s;
            int left = i - im9Var.getLeft();
            mp9 mp9Var = this.x;
            pp9 pp9Var = this.w;
            int scrollX = im9Var.getScrollX() + ((left - mp9Var.getLeft()) - pp9Var.getLeft());
            int top = ((i2 - im9Var.getTop()) - mp9Var.getTop()) - pp9Var.getTop();
            xmb xmbVar = pp9Var.a;
            if (xmbVar != null && top >= (i3 = pp9Var.f[xmbVar.b])) {
                if (top < hl.M(4.0f) + hl.M(16.0f) + i3) {
                    int i4 = 1;
                    if (pp9Var.u()) {
                        int j = pp9Var.j();
                        int q = pp9Var.q();
                        if (j >= 0) {
                            int[] iArr = pp9Var.e;
                            if (scrollX >= iArr[j] && scrollX < iArr[q + 1]) {
                                return j;
                            }
                            return -1;
                        }
                        return -1;
                    }
                    TL_iv.pageTableCell a2 = pp9Var.a();
                    if (a2 != null && (a = pp9Var.a.a(a2)) >= 0) {
                        int i5 = a2.colspan;
                        if (i5 != 0) {
                            i4 = i5;
                        }
                        int[] iArr2 = pp9Var.e;
                        int i6 = iArr2[a];
                        int i7 = iArr2[Math.min(i4 + a, pp9Var.a.c)];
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

    public final qp9 q(tj9 tj9Var) {
        for (ViewParent parent = tj9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof qp9) {
                return (qp9) parent;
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
            im9 im9Var = this.s;
            int left = i - im9Var.getLeft();
            mp9 mp9Var = this.x;
            pp9 pp9Var = this.w;
            int scrollX = im9Var.getScrollX() + ((left - mp9Var.getLeft()) - pp9Var.getLeft());
            int top = ((i2 - im9Var.getTop()) - mp9Var.getTop()) - pp9Var.getTop();
            if (pp9Var.a != null && scrollX >= (pp9Var.e[0] - hl.M(16.0f)) - hl.M(4.0f) && scrollX < pp9Var.e[0]) {
                int i3 = 1;
                if (pp9Var.v()) {
                    int k = pp9Var.k();
                    int r = pp9Var.r();
                    if (k >= 0) {
                        int[] iArr = pp9Var.f;
                        if (top >= iArr[k] && top < iArr[r + 1]) {
                            return k;
                        }
                        return -1;
                    }
                    return -1;
                }
                TL_iv.pageTableCell a = pp9Var.a();
                if (a != null && (b = pp9Var.a.b(a)) >= 0) {
                    int i4 = a.rowspan;
                    if (i4 != 0) {
                        i3 = i4;
                    }
                    int[] iArr2 = pp9Var.f;
                    int i5 = iArr2[b];
                    int i6 = iArr2[Math.min(i3 + b, pp9Var.a.b)];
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
        xmb xmbVar = this.G;
        if (xmbVar != null && (i3 = xmbVar.b) != 0 && xmbVar.c != 0) {
            TL_iv.pageTableCell pagetablecell = this.G.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.G.c - 1))];
            if (pagetablecell != null) {
                post(new fp9(this, pagetablecell, (byte) 0));
            }
        }
    }

    public void setCellSelectionListener(kp9 kp9Var) {
        this.J = kp9Var;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            pp9 pp9Var = this.w;
            if (i < pp9Var.getChildCount()) {
                View childAt = pp9Var.getChildAt(i);
                if (childAt instanceof qp9) {
                    ((qp9) childAt).setLocked(z);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean t() {
        xmb xmbVar = this.G;
        if (xmbVar == null || xmbVar.g.isEmpty()) {
            return false;
        }
        qp9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(0));
        if (m == null) {
            return false;
        }
        tj9 tj9Var = m.a;
        tj9Var.O();
        tj9Var.setSelection(0);
        return true;
    }

    public final boolean u(qp9 qp9Var, boolean z) {
        int indexOf;
        int i;
        xmb xmbVar = this.G;
        if (xmbVar != null && (indexOf = xmbVar.g.indexOf(qp9Var.b)) >= 0) {
            if (z) {
                i = indexOf - 1;
            } else {
                i = indexOf + 1;
            }
            if (i >= 0 && i < this.G.g.size()) {
                qp9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(i));
                if (m != null) {
                    tj9 tj9Var = m.a;
                    tj9Var.O();
                    tj9Var.setSelection(tj9Var.length());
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
        pp9 pp9Var;
        tj9 tj9Var = this.r;
        tj9Var.updateColors();
        int i = xrb.G6;
        trb trbVar = this.n;
        int v0 = xrb.v0(i, trbVar);
        tj9Var.setTextColor(v0);
        tj9Var.setHintTextColor(xrb.p1(0.35f, v0));
        int i2 = 0;
        while (true) {
            pp9Var = this.w;
            if (i2 >= pp9Var.getChildCount()) {
                break;
            }
            View childAt = pp9Var.getChildAt(i2);
            if (childAt instanceof qp9) {
                ((qp9) childAt).a.updateColors();
            }
            i2++;
        }
        pp9Var.b();
        try {
            if (getBackground() instanceof kk9) {
                ((kk9) getBackground()).a(xrb.v0(xrb.d6, trbVar));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void v() {
        z();
        kp9 kp9Var = this.J;
        if (kp9Var != null) {
            em9 em9Var = ((dl9) kp9Var).a;
            if (this == em9Var.q4) {
                if (this.I.isEmpty()) {
                    em9Var.L2();
                } else if (!em9Var.J3) {
                    em9Var.K4(this);
                }
            }
        }
    }

    public final void w() {
        mk0 mk0Var = this.a;
        if (mk0Var != null) {
            TL_iv.PageBlock pageBlock = mk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = cq9.f(this.r.getText());
            }
        }
    }

    public final void x() {
        pp9 pp9Var = this.w;
        pp9Var.s();
        pp9Var.requestLayout();
        pp9Var.invalidate();
        B();
        ml9 ml9Var = this.F;
        if (ml9Var != null && this.a != null) {
            ml9Var.a();
        }
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        xmb xmbVar = this.G;
        if (xmbVar != null && pagetablecell != null) {
            int b = xmbVar.b(pagetablecell);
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
                            xmb xmbVar2 = this.G;
                            TL_iv.pageTableCell pagetablecell3 = xmbVar2.d[min][min2];
                            int i11 = xmbVar2.e[min][min2];
                            int i12 = xmbVar2.f[min][min2];
                            int min5 = Math.min(xmbVar2.b - 1, (xmb.o(pagetablecell3) + i11) - 1);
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
            M = hl.M(1.0f);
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
