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
public final class nq9 extends qj9 implements ssb, arb {
    public boolean E;
    public mm9 F;
    public aob G;
    public boolean H;
    public final LinkedHashSet I;
    public kq9 J;
    public final q82 K;
    public final vsb n;
    public final tk9 r;
    public final in9 s;
    public final pq9 w;
    public final mq9 x;
    public final ArrayList y;

    public nq9(Context context, vsb vsbVar) {
        super(context);
        this.y = new ArrayList();
        this.I = new LinkedHashSet();
        this.K = new q82(this, (byte) 4);
        this.n = vsbVar;
        setClipChildren(false);
        setClipToPadding(false);
        tk9 tk9Var = new tk9(context, vsbVar);
        this.r = tk9Var;
        tk9Var.setAllowNewlines(false);
        tk9Var.setInputType(147457);
        tk9Var.setGravity(49);
        tk9Var.setTextSize(1, Math.max(8, sja.S0 - 2));
        tk9Var.setIncludeFontPadding(false);
        tk9Var.setMinHeight(0);
        tk9Var.setBackground(null);
        tk9Var.setPadding(gl.M(2.0f), gl.M(4.0f), gl.M(2.0f), 0);
        tk9Var.setHint(ue6.M0(2131753974, null));
        tk9Var.setCenterEmptyHint(true);
        tk9Var.setListener(new xb9(this, (byte) 6));
        tk9Var.setDelegate(new cg9(this, (byte) 9));
        addView(tk9Var);
        in9 in9Var = new in9(this, context, (byte) 1);
        this.s = in9Var;
        in9Var.setClipChildren(false);
        in9Var.setClipToPadding(false);
        in9Var.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
        addView(in9Var, rxe.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        pq9 pq9Var = new pq9(context, vsbVar);
        this.w = pq9Var;
        mq9 mq9Var = new mq9(this, context);
        this.x = mq9Var;
        mq9Var.addView(pq9Var);
        in9Var.addView(mq9Var, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            pq9 pq9Var = this.w;
            if (i < pq9Var.getChildCount()) {
                View childAt = pq9Var.getChildAt(i);
                if (childAt instanceof qq9) {
                    qq9 qq9Var = (qq9) childAt;
                    tk9 tk9Var = qq9Var.a;
                    tk9Var.setListener(new hq9(this, qq9Var));
                    tk9Var.setDelegate(new sc8(this, qq9Var, (byte) 25));
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.G6));
        hashSet.add(Integer.valueOf(zsb.d6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        brb brbVar;
        super.dispatchDraw(canvas);
        if (this.G != null) {
            mm9 mm9Var = this.F;
            if (mm9Var != null) {
                brbVar = mm9Var.a.getTextSelectionHelper();
            } else {
                brbVar = null;
            }
            if (brbVar != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                k(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    lrb lrbVar = (lrb) arrayList.get(i);
                    canvas.save();
                    canvas.translate(lrbVar.getX(), lrbVar.getY());
                    brbVar.Y(canvas, this, i);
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
        aob aobVar = this.G;
        if (aobVar == null || i <= 0 || i - 1 >= aobVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.G.g.get(i2);
    }

    public pq9 getGrid() {
        return this.w;
    }

    public aob getModel() {
        return this.G;
    }

    public xk0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.I;
    }

    public tk9 getTitleEditText() {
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
                        i = Math.max(i, aob.n(pagetablecell) + this.G.a(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                aob aobVar = this.G;
                if (aobVar.b != 0 && (i2 = aobVar.c) != 0) {
                    if (i < 0) {
                        i3 = 0;
                    } else {
                        i3 = i;
                    }
                    if (i3 <= i2) {
                        i2 = i3;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[aobVar.b];
                    ArrayList arrayList = aobVar.g;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = aobVar.b(pagetablecell2);
                        int a = aobVar.a(pagetablecell2);
                        int o = aob.o(pagetablecell2);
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
                            for (int i9 = b; i9 < b + o && i9 < aobVar.b; i9++) {
                                zArr[i9] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{b, i6, o, i8});
                    }
                    int i10 = 1;
                    int i11 = 0;
                    while (true) {
                        i4 = aobVar.b;
                        if (i11 >= i4) {
                            break;
                        }
                        if (zArr[i11]) {
                            i5 = i10;
                        } else {
                            i5 = i10;
                            identityHashMap.put(aob.f(), new int[]{i11, i2, i5, i5});
                        }
                        i11++;
                        i10 = i5;
                    }
                    aobVar.j(identityHashMap, i4);
                    aobVar.i();
                } else {
                    TL_iv.pageBlockTable pageblocktable = aobVar.a;
                    if (pageblocktable.rows.isEmpty()) {
                        TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                        ArrayList<TL_iv.pageTableCell> arrayList2 = new ArrayList<>();
                        pagetablerow.cells = arrayList2;
                        arrayList2.add(aob.f());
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
                            arrayList4.add(aob.f());
                        }
                    }
                    aobVar.i();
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
        pq9 pq9Var = this.w;
        if (pq9Var != null) {
            pq9Var.invalidate();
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
                        i = Math.max(i, aob.o(pagetablecell) + this.G.b(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                aob aobVar = this.G;
                int i5 = aobVar.b;
                if (i5 != 0 && aobVar.c != 0) {
                    if (i < 0) {
                        i2 = 0;
                    } else {
                        i2 = i;
                    }
                    if (i2 <= i5) {
                        i5 = i2;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[aobVar.c];
                    ArrayList arrayList = aobVar.g;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = aobVar.b(pagetablecell2);
                        int a = aobVar.a(pagetablecell2);
                        int o = aob.o(pagetablecell2);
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
                            for (int i8 = a; i8 < a + i7 && i8 < aobVar.c; i8++) {
                                zArr[i8] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{i4, a, o, i7});
                    }
                    int i9 = 1;
                    int i10 = 0;
                    while (i10 < aobVar.c) {
                        if (zArr[i10]) {
                            i3 = i9;
                        } else {
                            i3 = i9;
                            identityHashMap.put(aob.f(), new int[]{i5, i10, i3, i3});
                        }
                        i10++;
                        i9 = i3;
                    }
                    aobVar.j(identityHashMap, aobVar.b + i9);
                    aobVar.i();
                } else {
                    TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                    pagetablerow.cells = new ArrayList<>();
                    int max = Math.max(aobVar.c, 1);
                    for (int i11 = 0; i11 < max; i11++) {
                        pagetablerow.cells.add(aob.f());
                    }
                    aobVar.a.rows.add(pagetablerow);
                    aobVar.i();
                }
                x();
                s(i, 0);
                v();
            }
        }
    }

    @Override
    public final void k(ArrayList arrayList) {
        tk9 tk9Var;
        Layout layout;
        if (this.G != null) {
            tk9 tk9Var2 = this.r;
            Layout layout2 = tk9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new iq9(this, layout2, tk9Var2.getPaddingLeft() + tk9Var2.getLeft(), tk9Var2.getPaddingTop() + tk9Var2.getTop()));
            }
            int size = this.G.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.G.g.get(i);
                pq9 pq9Var = this.w;
                qq9 m = pq9Var.m(pagetablecell);
                if (m != null && (layout = (tk9Var = m.a).getLayout()) != null) {
                    in9 in9Var = this.s;
                    int left = in9Var.getLeft();
                    mq9 mq9Var = this.x;
                    int paddingLeft = tk9Var.getPaddingLeft() + tk9Var.getLeft() + m.getLeft() + ((pq9Var.getLeft() + (mq9Var.getLeft() + left)) - in9Var.getScrollX());
                    int top = in9Var.getTop();
                    arrayList.add(new jq9(layout, paddingLeft, tk9Var.getPaddingTop() + tk9Var.getTop() + m.getTop() + pq9Var.getTop() + mq9Var.getTop() + top, this.G.b(pagetablecell) + 10, pagetablecell));
                }
            }
        }
    }

    public final int m(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        aob aobVar = this.G;
        if (aobVar == null || (indexOf = aobVar.g.indexOf(pagetablecell)) < 0) {
            return -1;
        }
        return indexOf + 1;
    }

    public final tk9 n(int i) {
        qq9 m;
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
            in9 in9Var = this.s;
            int left = i - in9Var.getLeft();
            mq9 mq9Var = this.x;
            pq9 pq9Var = this.w;
            int scrollX = in9Var.getScrollX() + ((left - mq9Var.getLeft()) - pq9Var.getLeft());
            int top = ((i2 - in9Var.getTop()) - mq9Var.getTop()) - pq9Var.getTop();
            for (int i3 = 0; i3 < pq9Var.getChildCount(); i3++) {
                View childAt = pq9Var.getChildAt(i3);
                if (childAt instanceof qq9) {
                    qq9 qq9Var = (qq9) childAt;
                    if (scrollX >= qq9Var.getLeft() && scrollX < qq9Var.getRight() && top >= qq9Var.getTop() && top < qq9Var.getBottom()) {
                        return qq9Var.b;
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
        int d = j3f.d(this.a);
        if (!this.E) {
            d = i7;
            i7 = d;
        }
        tk9 tk9Var = this.r;
        int measuredHeight = tk9Var.getMeasuredHeight();
        xk0 xk0Var = this.a;
        int i8 = 0;
        if (xk0Var != null && (i5 = xk0Var.l) > 0) {
            i8 = gl.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        tk9Var.layout(gl.M(16.0f) + d, i8, m00.d(16.0f, i9, gl.M(16.0f) + d), i10);
        int M = gl.M(9.0f) + i10;
        in9 in9Var = this.s;
        in9Var.layout(d, M, i9, in9Var.getMeasuredHeight() + M);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        int i6 = 0;
        int max = Math.max(0, (size - this.c) - j3f.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (gl.M(16.0f) << 1)), 1073741824);
        tk9 tk9Var = this.r;
        tk9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = tk9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        in9 in9Var = this.s;
        in9Var.measure(makeMeasureSpec2, 0);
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
        setMeasuredDimension(size, in9Var.getMeasuredHeight() + gl.M(9.0f) + i6 + i3 + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.G != null) {
            in9 in9Var = this.s;
            int left = i - in9Var.getLeft();
            mq9 mq9Var = this.x;
            pq9 pq9Var = this.w;
            int scrollX = in9Var.getScrollX() + ((left - mq9Var.getLeft()) - pq9Var.getLeft());
            int top = ((i2 - in9Var.getTop()) - mq9Var.getTop()) - pq9Var.getTop();
            aob aobVar = pq9Var.a;
            if (aobVar != null && top >= (i3 = pq9Var.f[aobVar.b])) {
                if (top < gl.M(4.0f) + gl.M(16.0f) + i3) {
                    int i4 = 1;
                    if (pq9Var.u()) {
                        int j = pq9Var.j();
                        int q = pq9Var.q();
                        if (j >= 0) {
                            int[] iArr = pq9Var.e;
                            if (scrollX >= iArr[j] && scrollX < iArr[q + 1]) {
                                return j;
                            }
                            return -1;
                        }
                        return -1;
                    }
                    TL_iv.pageTableCell a2 = pq9Var.a();
                    if (a2 != null && (a = pq9Var.a.a(a2)) >= 0) {
                        int i5 = a2.colspan;
                        if (i5 != 0) {
                            i4 = i5;
                        }
                        int[] iArr2 = pq9Var.e;
                        int i6 = iArr2[a];
                        int i7 = iArr2[Math.min(i4 + a, pq9Var.a.c)];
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

    public final qq9 q(tk9 tk9Var) {
        for (ViewParent parent = tk9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof qq9) {
                return (qq9) parent;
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
            in9 in9Var = this.s;
            int left = i - in9Var.getLeft();
            mq9 mq9Var = this.x;
            pq9 pq9Var = this.w;
            int scrollX = in9Var.getScrollX() + ((left - mq9Var.getLeft()) - pq9Var.getLeft());
            int top = ((i2 - in9Var.getTop()) - mq9Var.getTop()) - pq9Var.getTop();
            if (pq9Var.a != null && scrollX >= (pq9Var.e[0] - gl.M(16.0f)) - gl.M(4.0f) && scrollX < pq9Var.e[0]) {
                int i3 = 1;
                if (pq9Var.v()) {
                    int k = pq9Var.k();
                    int r = pq9Var.r();
                    if (k >= 0) {
                        int[] iArr = pq9Var.f;
                        if (top >= iArr[k] && top < iArr[r + 1]) {
                            return k;
                        }
                        return -1;
                    }
                    return -1;
                }
                TL_iv.pageTableCell a = pq9Var.a();
                if (a != null && (b = pq9Var.a.b(a)) >= 0) {
                    int i4 = a.rowspan;
                    if (i4 != 0) {
                        i3 = i4;
                    }
                    int[] iArr2 = pq9Var.f;
                    int i5 = iArr2[b];
                    int i6 = iArr2[Math.min(i3 + b, pq9Var.a.b)];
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
        aob aobVar = this.G;
        if (aobVar != null && (i3 = aobVar.b) != 0 && aobVar.c != 0) {
            TL_iv.pageTableCell pagetablecell = this.G.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.G.c - 1))];
            if (pagetablecell != null) {
                post(new fq9(this, pagetablecell, (byte) 0));
            }
        }
    }

    public void setCellSelectionListener(kq9 kq9Var) {
        this.J = kq9Var;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            pq9 pq9Var = this.w;
            if (i < pq9Var.getChildCount()) {
                View childAt = pq9Var.getChildAt(i);
                if (childAt instanceof qq9) {
                    ((qq9) childAt).setLocked(z);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean t() {
        aob aobVar = this.G;
        if (aobVar == null || aobVar.g.isEmpty()) {
            return false;
        }
        qq9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(0));
        if (m == null) {
            return false;
        }
        tk9 tk9Var = m.a;
        tk9Var.O();
        tk9Var.setSelection(0);
        return true;
    }

    public final boolean u(qq9 qq9Var, boolean z) {
        int indexOf;
        int i;
        aob aobVar = this.G;
        if (aobVar != null && (indexOf = aobVar.g.indexOf(qq9Var.b)) >= 0) {
            if (z) {
                i = indexOf - 1;
            } else {
                i = indexOf + 1;
            }
            if (i >= 0 && i < this.G.g.size()) {
                qq9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(i));
                if (m != null) {
                    tk9 tk9Var = m.a;
                    tk9Var.O();
                    tk9Var.setSelection(tk9Var.length());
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
        pq9 pq9Var;
        tk9 tk9Var = this.r;
        tk9Var.updateColors();
        int i = zsb.G6;
        vsb vsbVar = this.n;
        int v0 = zsb.v0(i, vsbVar);
        tk9Var.setTextColor(v0);
        tk9Var.setHintTextColor(zsb.p1(0.35f, v0));
        int i2 = 0;
        while (true) {
            pq9Var = this.w;
            if (i2 >= pq9Var.getChildCount()) {
                break;
            }
            View childAt = pq9Var.getChildAt(i2);
            if (childAt instanceof qq9) {
                ((qq9) childAt).a.updateColors();
            }
            i2++;
        }
        pq9Var.b();
        try {
            if (getBackground() instanceof kl9) {
                ((kl9) getBackground()).a(zsb.v0(zsb.d6, vsbVar));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void v() {
        z();
        kq9 kq9Var = this.J;
        if (kq9Var != null) {
            en9 en9Var = ((dm9) kq9Var).a;
            if (this == en9Var.q4) {
                if (this.I.isEmpty()) {
                    en9Var.O2();
                } else if (!en9Var.J3) {
                    en9Var.N4(this);
                }
            }
        }
    }

    public final void w() {
        xk0 xk0Var = this.a;
        if (xk0Var != null) {
            TL_iv.PageBlock pageBlock = xk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = cr9.f(this.r.getText());
            }
        }
    }

    public final void x() {
        pq9 pq9Var = this.w;
        pq9Var.s();
        pq9Var.requestLayout();
        pq9Var.invalidate();
        A();
        mm9 mm9Var = this.F;
        if (mm9Var != null && this.a != null) {
            mm9Var.a();
        }
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        aob aobVar = this.G;
        if (aobVar != null && pagetablecell != null) {
            int b = aobVar.b(pagetablecell);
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
                            aob aobVar2 = this.G;
                            TL_iv.pageTableCell pagetablecell3 = aobVar2.d[min][min2];
                            int i11 = aobVar2.e[min][min2];
                            int i12 = aobVar2.f[min][min2];
                            int min5 = Math.min(aobVar2.b - 1, (aob.o(pagetablecell3) + i11) - 1);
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
