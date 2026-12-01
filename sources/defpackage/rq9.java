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
public final class rq9 extends uj9 implements xsb, frb {
    public boolean E;
    public qm9 F;
    public eob G;
    public boolean H;
    public final LinkedHashSet I;
    public oq9 J;
    public final q82 K;
    public final atb n;
    public final xk9 r;
    public final mn9 s;
    public final tq9 w;
    public final qq9 x;
    public final ArrayList y;

    public rq9(Context context, atb atbVar) {
        super(context);
        this.y = new ArrayList();
        this.I = new LinkedHashSet();
        this.K = new q82(this, (byte) 4);
        this.n = atbVar;
        setClipChildren(false);
        setClipToPadding(false);
        xk9 xk9Var = new xk9(context, atbVar);
        this.r = xk9Var;
        xk9Var.setAllowNewlines(false);
        xk9Var.setInputType(147457);
        xk9Var.setGravity(49);
        xk9Var.setTextSize(1, Math.max(8, wja.S0 - 2));
        xk9Var.setIncludeFontPadding(false);
        xk9Var.setMinHeight(0);
        xk9Var.setBackground(null);
        xk9Var.setPadding(gl.M(2.0f), gl.M(4.0f), gl.M(2.0f), 0);
        xk9Var.setHint(ue6.M0(2131753974, null));
        xk9Var.setCenterEmptyHint(true);
        xk9Var.setListener(new bc9(this, (byte) 6));
        xk9Var.setDelegate(new tj9(this, (byte) 8));
        addView(xk9Var);
        mn9 mn9Var = new mn9(this, context, (byte) 1);
        this.s = mn9Var;
        mn9Var.setClipChildren(false);
        mn9Var.setClipToPadding(false);
        mn9Var.setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
        addView(mn9Var, vxe.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        tq9 tq9Var = new tq9(context, atbVar);
        this.w = tq9Var;
        qq9 qq9Var = new qq9(this, context);
        this.x = qq9Var;
        qq9Var.addView(tq9Var);
        mn9Var.addView(qq9Var, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            tq9 tq9Var = this.w;
            if (i < tq9Var.getChildCount()) {
                View childAt = tq9Var.getChildAt(i);
                if (childAt instanceof uq9) {
                    uq9 uq9Var = (uq9) childAt;
                    xk9 xk9Var = uq9Var.a;
                    xk9Var.setListener(new lq9(this, uq9Var));
                    xk9Var.setDelegate(new wc8(this, uq9Var, (byte) 25));
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.d6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        grb grbVar;
        super.dispatchDraw(canvas);
        if (this.G != null) {
            qm9 qm9Var = this.F;
            if (qm9Var != null) {
                grbVar = qm9Var.a.getTextSelectionHelper();
            } else {
                grbVar = null;
            }
            if (grbVar != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                k(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    qrb qrbVar = (qrb) arrayList.get(i);
                    canvas.save();
                    canvas.translate(qrbVar.getX(), qrbVar.getY());
                    grbVar.Y(canvas, this, i);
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
        eob eobVar = this.G;
        if (eobVar == null || i <= 0 || i - 1 >= eobVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.G.g.get(i2);
    }

    public tq9 getGrid() {
        return this.w;
    }

    public eob getModel() {
        return this.G;
    }

    public xk0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.I;
    }

    public xk9 getTitleEditText() {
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
                        i = Math.max(i, eob.n(pagetablecell) + this.G.a(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                eob eobVar = this.G;
                if (eobVar.b != 0 && (i2 = eobVar.c) != 0) {
                    if (i < 0) {
                        i3 = 0;
                    } else {
                        i3 = i;
                    }
                    if (i3 <= i2) {
                        i2 = i3;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[eobVar.b];
                    ArrayList arrayList = eobVar.g;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = eobVar.b(pagetablecell2);
                        int a = eobVar.a(pagetablecell2);
                        int o = eob.o(pagetablecell2);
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
                            for (int i9 = b; i9 < b + o && i9 < eobVar.b; i9++) {
                                zArr[i9] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{b, i6, o, i8});
                    }
                    int i10 = 1;
                    int i11 = 0;
                    while (true) {
                        i4 = eobVar.b;
                        if (i11 >= i4) {
                            break;
                        }
                        if (zArr[i11]) {
                            i5 = i10;
                        } else {
                            i5 = i10;
                            identityHashMap.put(eob.f(), new int[]{i11, i2, i5, i5});
                        }
                        i11++;
                        i10 = i5;
                    }
                    eobVar.j(identityHashMap, i4);
                    eobVar.i();
                } else {
                    TL_iv.pageBlockTable pageblocktable = eobVar.a;
                    if (pageblocktable.rows.isEmpty()) {
                        TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                        ArrayList<TL_iv.pageTableCell> arrayList2 = new ArrayList<>();
                        pagetablerow.cells = arrayList2;
                        arrayList2.add(eob.f());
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
                            arrayList4.add(eob.f());
                        }
                    }
                    eobVar.i();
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
        tq9 tq9Var = this.w;
        if (tq9Var != null) {
            tq9Var.invalidate();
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
                        i = Math.max(i, eob.o(pagetablecell) + this.G.b(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                eob eobVar = this.G;
                int i5 = eobVar.b;
                if (i5 != 0 && eobVar.c != 0) {
                    if (i < 0) {
                        i2 = 0;
                    } else {
                        i2 = i;
                    }
                    if (i2 <= i5) {
                        i5 = i2;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[eobVar.c];
                    ArrayList arrayList = eobVar.g;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = eobVar.b(pagetablecell2);
                        int a = eobVar.a(pagetablecell2);
                        int o = eob.o(pagetablecell2);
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
                            for (int i8 = a; i8 < a + i7 && i8 < eobVar.c; i8++) {
                                zArr[i8] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{i4, a, o, i7});
                    }
                    int i9 = 1;
                    int i10 = 0;
                    while (i10 < eobVar.c) {
                        if (zArr[i10]) {
                            i3 = i9;
                        } else {
                            i3 = i9;
                            identityHashMap.put(eob.f(), new int[]{i5, i10, i3, i3});
                        }
                        i10++;
                        i9 = i3;
                    }
                    eobVar.j(identityHashMap, eobVar.b + i9);
                    eobVar.i();
                } else {
                    TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                    pagetablerow.cells = new ArrayList<>();
                    int max = Math.max(eobVar.c, 1);
                    for (int i11 = 0; i11 < max; i11++) {
                        pagetablerow.cells.add(eob.f());
                    }
                    eobVar.a.rows.add(pagetablerow);
                    eobVar.i();
                }
                x();
                s(i, 0);
                v();
            }
        }
    }

    @Override
    public final void k(ArrayList arrayList) {
        xk9 xk9Var;
        Layout layout;
        if (this.G != null) {
            xk9 xk9Var2 = this.r;
            Layout layout2 = xk9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new mq9(this, layout2, xk9Var2.getPaddingLeft() + xk9Var2.getLeft(), xk9Var2.getPaddingTop() + xk9Var2.getTop()));
            }
            int size = this.G.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.G.g.get(i);
                tq9 tq9Var = this.w;
                uq9 m = tq9Var.m(pagetablecell);
                if (m != null && (layout = (xk9Var = m.a).getLayout()) != null) {
                    mn9 mn9Var = this.s;
                    int left = mn9Var.getLeft();
                    qq9 qq9Var = this.x;
                    int paddingLeft = xk9Var.getPaddingLeft() + xk9Var.getLeft() + m.getLeft() + ((tq9Var.getLeft() + (qq9Var.getLeft() + left)) - mn9Var.getScrollX());
                    int top = mn9Var.getTop();
                    arrayList.add(new nq9(layout, paddingLeft, xk9Var.getPaddingTop() + xk9Var.getTop() + m.getTop() + tq9Var.getTop() + qq9Var.getTop() + top, this.G.b(pagetablecell) + 10, pagetablecell));
                }
            }
        }
    }

    public final int m(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        eob eobVar = this.G;
        if (eobVar == null || (indexOf = eobVar.g.indexOf(pagetablecell)) < 0) {
            return -1;
        }
        return indexOf + 1;
    }

    public final xk9 n(int i) {
        uq9 m;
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
            mn9 mn9Var = this.s;
            int left = i - mn9Var.getLeft();
            qq9 qq9Var = this.x;
            tq9 tq9Var = this.w;
            int scrollX = mn9Var.getScrollX() + ((left - qq9Var.getLeft()) - tq9Var.getLeft());
            int top = ((i2 - mn9Var.getTop()) - qq9Var.getTop()) - tq9Var.getTop();
            for (int i3 = 0; i3 < tq9Var.getChildCount(); i3++) {
                View childAt = tq9Var.getChildAt(i3);
                if (childAt instanceof uq9) {
                    uq9 uq9Var = (uq9) childAt;
                    if (scrollX >= uq9Var.getLeft() && scrollX < uq9Var.getRight() && top >= uq9Var.getTop() && top < uq9Var.getBottom()) {
                        return uq9Var.b;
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
        int d = n3f.d(this.a);
        if (!this.E) {
            d = i7;
            i7 = d;
        }
        xk9 xk9Var = this.r;
        int measuredHeight = xk9Var.getMeasuredHeight();
        xk0 xk0Var = this.a;
        int i8 = 0;
        if (xk0Var != null && (i5 = xk0Var.l) > 0) {
            i8 = gl.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        xk9Var.layout(gl.M(16.0f) + d, i8, m00.d(16.0f, i9, gl.M(16.0f) + d), i10);
        int M = gl.M(9.0f) + i10;
        mn9 mn9Var = this.s;
        mn9Var.layout(d, M, i9, mn9Var.getMeasuredHeight() + M);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        int i6 = 0;
        int max = Math.max(0, (size - this.c) - n3f.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (gl.M(16.0f) << 1)), 1073741824);
        xk9 xk9Var = this.r;
        xk9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = xk9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        mn9 mn9Var = this.s;
        mn9Var.measure(makeMeasureSpec2, 0);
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
        setMeasuredDimension(size, mn9Var.getMeasuredHeight() + gl.M(9.0f) + i6 + i3 + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.G != null) {
            mn9 mn9Var = this.s;
            int left = i - mn9Var.getLeft();
            qq9 qq9Var = this.x;
            tq9 tq9Var = this.w;
            int scrollX = mn9Var.getScrollX() + ((left - qq9Var.getLeft()) - tq9Var.getLeft());
            int top = ((i2 - mn9Var.getTop()) - qq9Var.getTop()) - tq9Var.getTop();
            eob eobVar = tq9Var.a;
            if (eobVar != null && top >= (i3 = tq9Var.f[eobVar.b])) {
                if (top < gl.M(4.0f) + gl.M(16.0f) + i3) {
                    int i4 = 1;
                    if (tq9Var.u()) {
                        int j = tq9Var.j();
                        int q = tq9Var.q();
                        if (j >= 0) {
                            int[] iArr = tq9Var.e;
                            if (scrollX >= iArr[j] && scrollX < iArr[q + 1]) {
                                return j;
                            }
                            return -1;
                        }
                        return -1;
                    }
                    TL_iv.pageTableCell a2 = tq9Var.a();
                    if (a2 != null && (a = tq9Var.a.a(a2)) >= 0) {
                        int i5 = a2.colspan;
                        if (i5 != 0) {
                            i4 = i5;
                        }
                        int[] iArr2 = tq9Var.e;
                        int i6 = iArr2[a];
                        int i7 = iArr2[Math.min(i4 + a, tq9Var.a.c)];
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

    public final uq9 q(xk9 xk9Var) {
        for (ViewParent parent = xk9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof uq9) {
                return (uq9) parent;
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
            mn9 mn9Var = this.s;
            int left = i - mn9Var.getLeft();
            qq9 qq9Var = this.x;
            tq9 tq9Var = this.w;
            int scrollX = mn9Var.getScrollX() + ((left - qq9Var.getLeft()) - tq9Var.getLeft());
            int top = ((i2 - mn9Var.getTop()) - qq9Var.getTop()) - tq9Var.getTop();
            if (tq9Var.a != null && scrollX >= (tq9Var.e[0] - gl.M(16.0f)) - gl.M(4.0f) && scrollX < tq9Var.e[0]) {
                int i3 = 1;
                if (tq9Var.v()) {
                    int k = tq9Var.k();
                    int r = tq9Var.r();
                    if (k >= 0) {
                        int[] iArr = tq9Var.f;
                        if (top >= iArr[k] && top < iArr[r + 1]) {
                            return k;
                        }
                        return -1;
                    }
                    return -1;
                }
                TL_iv.pageTableCell a = tq9Var.a();
                if (a != null && (b = tq9Var.a.b(a)) >= 0) {
                    int i4 = a.rowspan;
                    if (i4 != 0) {
                        i3 = i4;
                    }
                    int[] iArr2 = tq9Var.f;
                    int i5 = iArr2[b];
                    int i6 = iArr2[Math.min(i3 + b, tq9Var.a.b)];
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
        eob eobVar = this.G;
        if (eobVar != null && (i3 = eobVar.b) != 0 && eobVar.c != 0) {
            TL_iv.pageTableCell pagetablecell = this.G.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.G.c - 1))];
            if (pagetablecell != null) {
                post(new ko9(this, pagetablecell, (byte) 1));
            }
        }
    }

    public void setCellSelectionListener(oq9 oq9Var) {
        this.J = oq9Var;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            tq9 tq9Var = this.w;
            if (i < tq9Var.getChildCount()) {
                View childAt = tq9Var.getChildAt(i);
                if (childAt instanceof uq9) {
                    ((uq9) childAt).setLocked(z);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean t() {
        eob eobVar = this.G;
        if (eobVar == null || eobVar.g.isEmpty()) {
            return false;
        }
        uq9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(0));
        if (m == null) {
            return false;
        }
        xk9 xk9Var = m.a;
        xk9Var.O();
        xk9Var.setSelection(0);
        return true;
    }

    public final boolean u(uq9 uq9Var, boolean z) {
        int indexOf;
        int i;
        eob eobVar = this.G;
        if (eobVar != null && (indexOf = eobVar.g.indexOf(uq9Var.b)) >= 0) {
            if (z) {
                i = indexOf - 1;
            } else {
                i = indexOf + 1;
            }
            if (i >= 0 && i < this.G.g.size()) {
                uq9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(i));
                if (m != null) {
                    xk9 xk9Var = m.a;
                    xk9Var.O();
                    xk9Var.setSelection(xk9Var.length());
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
        tq9 tq9Var;
        xk9 xk9Var = this.r;
        xk9Var.updateColors();
        int i = etb.G6;
        atb atbVar = this.n;
        int v0 = etb.v0(i, atbVar);
        xk9Var.setTextColor(v0);
        xk9Var.setHintTextColor(etb.p1(0.35f, v0));
        int i2 = 0;
        while (true) {
            tq9Var = this.w;
            if (i2 >= tq9Var.getChildCount()) {
                break;
            }
            View childAt = tq9Var.getChildAt(i2);
            if (childAt instanceof uq9) {
                ((uq9) childAt).a.updateColors();
            }
            i2++;
        }
        tq9Var.b();
        try {
            if (getBackground() instanceof ol9) {
                ((ol9) getBackground()).a(etb.v0(etb.d6, atbVar));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    public final void v() {
        z();
        oq9 oq9Var = this.J;
        if (oq9Var != null) {
            in9 in9Var = ((hm9) oq9Var).a;
            if (this == in9Var.q4) {
                if (this.I.isEmpty()) {
                    in9Var.O2();
                } else if (!in9Var.J3) {
                    in9Var.N4(this);
                }
            }
        }
    }

    public final void w() {
        xk0 xk0Var = this.a;
        if (xk0Var != null) {
            TL_iv.PageBlock pageBlock = xk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = gr9.f(this.r.getText());
            }
        }
    }

    public final void x() {
        tq9 tq9Var = this.w;
        tq9Var.s();
        tq9Var.requestLayout();
        tq9Var.invalidate();
        A();
        qm9 qm9Var = this.F;
        if (qm9Var != null && this.a != null) {
            qm9Var.a();
        }
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        eob eobVar = this.G;
        if (eobVar != null && pagetablecell != null) {
            int b = eobVar.b(pagetablecell);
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
                            eob eobVar2 = this.G;
                            TL_iv.pageTableCell pagetablecell3 = eobVar2.d[min][min2];
                            int i11 = eobVar2.e[min][min2];
                            int i12 = eobVar2.f[min][min2];
                            int min5 = Math.min(eobVar2.b - 1, (eob.o(pagetablecell3) + i11) - 1);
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
