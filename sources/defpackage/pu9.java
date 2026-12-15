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
public final class pu9 extends rn9 implements oxb, xvb {
    public boolean E;
    public oq9 F;
    public wsb G;
    public boolean H;
    public final LinkedHashSet I;
    public mu9 J;
    public final k92 K;
    public final rxb n;
    public final vo9 r;
    public final kr9 s;
    public final ru9 w;
    public final ou9 x;
    public final ArrayList y;

    public pu9(Context context, rxb rxbVar) {
        super(context);
        this.y = new ArrayList();
        this.I = new LinkedHashSet();
        this.K = new k92(this, (byte) 4);
        this.n = rxbVar;
        setClipChildren(false);
        setClipToPadding(false);
        vo9 vo9Var = new vo9(context, rxbVar);
        this.r = vo9Var;
        vo9Var.setAllowNewlines(false);
        vo9Var.setInputType(147457);
        vo9Var.setGravity(49);
        vo9Var.setTextSize(1, Math.max(8, doa.S0 - 2));
        vo9Var.setIncludeFontPadding(false);
        vo9Var.setMinHeight(0);
        vo9Var.setBackground(null);
        vo9Var.setPadding(bm.M(2.0f), bm.M(4.0f), bm.M(2.0f), 0);
        vo9Var.setHint(fi6.M0(2131753974, null));
        vo9Var.setCenterEmptyHint(true);
        vo9Var.setListener(new hx8(this, (byte) 11));
        vo9Var.setDelegate(new qn9(this, (byte) 8));
        addView(vo9Var);
        kr9 kr9Var = new kr9(this, context, (byte) 1);
        this.s = kr9Var;
        kr9Var.setClipChildren(false);
        kr9Var.setClipToPadding(false);
        kr9Var.setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
        addView(kr9Var, x2f.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        ru9 ru9Var = new ru9(context, rxbVar);
        this.w = ru9Var;
        ou9 ou9Var = new ou9(this, context);
        this.x = ou9Var;
        ou9Var.addView(ru9Var);
        kr9Var.addView(ou9Var, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            ru9 ru9Var = this.w;
            if (i < ru9Var.getChildCount()) {
                View childAt = ru9Var.getChildAt(i);
                if (childAt instanceof su9) {
                    su9 su9Var = (su9) childAt;
                    vo9 vo9Var = su9Var.a;
                    vo9Var.setListener(new ju9(this, su9Var));
                    vo9Var.setDelegate(new me8(this, su9Var, (byte) 26));
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.X5));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yvb yvbVar;
        super.dispatchDraw(canvas);
        if (this.G != null) {
            oq9 oq9Var = this.F;
            if (oq9Var != null) {
                yvbVar = oq9Var.a.getTextSelectionHelper();
            } else {
                yvbVar = null;
            }
            if (yvbVar != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                j(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    iwb iwbVar = (iwb) arrayList.get(i);
                    canvas.save();
                    canvas.translate(iwbVar.getX(), iwbVar.getY());
                    yvbVar.Y(canvas, this, i);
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
        wsb wsbVar = this.G;
        if (wsbVar == null || i <= 0 || i - 1 >= wsbVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.G.g.get(i2);
    }

    public ru9 getGrid() {
        return this.w;
    }

    public wsb getModel() {
        return this.G;
    }

    public wl0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.I;
    }

    public vo9 getTitleEditText() {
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
                        i = Math.max(i, wsb.n(pagetablecell) + this.G.a(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                wsb wsbVar = this.G;
                if (wsbVar.b != 0 && (i2 = wsbVar.c) != 0) {
                    if (i < 0) {
                        i3 = 0;
                    } else {
                        i3 = i;
                    }
                    if (i3 <= i2) {
                        i2 = i3;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[wsbVar.b];
                    ArrayList arrayList = wsbVar.g;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = wsbVar.b(pagetablecell2);
                        int a = wsbVar.a(pagetablecell2);
                        int o = wsb.o(pagetablecell2);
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
                            for (int i9 = b; i9 < b + o && i9 < wsbVar.b; i9++) {
                                zArr[i9] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{b, i6, o, i8});
                    }
                    int i10 = 1;
                    int i11 = 0;
                    while (true) {
                        i4 = wsbVar.b;
                        if (i11 >= i4) {
                            break;
                        }
                        if (zArr[i11]) {
                            i5 = i10;
                        } else {
                            i5 = i10;
                            identityHashMap.put(wsb.f(), new int[]{i11, i2, i5, i5});
                        }
                        i11++;
                        i10 = i5;
                    }
                    wsbVar.j(identityHashMap, i4);
                    wsbVar.i();
                } else {
                    TL_iv.pageBlockTable pageblocktable = wsbVar.a;
                    if (pageblocktable.rows.isEmpty()) {
                        TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                        ArrayList<TL_iv.pageTableCell> arrayList2 = new ArrayList<>();
                        pagetablerow.cells = arrayList2;
                        arrayList2.add(wsb.f());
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
                            arrayList4.add(wsb.f());
                        }
                    }
                    wsbVar.i();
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
        ru9 ru9Var = this.w;
        if (ru9Var != null) {
            ru9Var.invalidate();
        }
    }

    @Override
    public final void j(ArrayList arrayList) {
        vo9 vo9Var;
        Layout layout;
        if (this.G != null) {
            vo9 vo9Var2 = this.r;
            Layout layout2 = vo9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new ku9(this, layout2, vo9Var2.getPaddingLeft() + vo9Var2.getLeft(), vo9Var2.getPaddingTop() + vo9Var2.getTop()));
            }
            int size = this.G.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.G.g.get(i);
                ru9 ru9Var = this.w;
                su9 m = ru9Var.m(pagetablecell);
                if (m != null && (layout = (vo9Var = m.a).getLayout()) != null) {
                    kr9 kr9Var = this.s;
                    int left = kr9Var.getLeft();
                    ou9 ou9Var = this.x;
                    int paddingLeft = vo9Var.getPaddingLeft() + vo9Var.getLeft() + m.getLeft() + ((ru9Var.getLeft() + (ou9Var.getLeft() + left)) - kr9Var.getScrollX());
                    int top = kr9Var.getTop();
                    arrayList.add(new lu9(layout, paddingLeft, vo9Var.getPaddingTop() + vo9Var.getTop() + m.getTop() + ru9Var.getTop() + ou9Var.getTop() + top, this.G.b(pagetablecell) + 10, pagetablecell));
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
                        i = Math.max(i, wsb.o(pagetablecell) + this.G.b(pagetablecell));
                    }
                }
                linkedHashSet.clear();
                wsb wsbVar = this.G;
                int i5 = wsbVar.b;
                if (i5 != 0 && wsbVar.c != 0) {
                    if (i < 0) {
                        i2 = 0;
                    } else {
                        i2 = i;
                    }
                    if (i2 <= i5) {
                        i5 = i2;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[wsbVar.c];
                    ArrayList arrayList = wsbVar.g;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                        int b = wsbVar.b(pagetablecell2);
                        int a = wsbVar.a(pagetablecell2);
                        int o = wsb.o(pagetablecell2);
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
                            for (int i8 = a; i8 < a + i7 && i8 < wsbVar.c; i8++) {
                                zArr[i8] = true;
                            }
                        }
                        identityHashMap.put(pagetablecell2, new int[]{i4, a, o, i7});
                    }
                    int i9 = 1;
                    int i10 = 0;
                    while (i10 < wsbVar.c) {
                        if (zArr[i10]) {
                            i3 = i9;
                        } else {
                            i3 = i9;
                            identityHashMap.put(wsb.f(), new int[]{i5, i10, i3, i3});
                        }
                        i10++;
                        i9 = i3;
                    }
                    wsbVar.j(identityHashMap, wsbVar.b + i9);
                    wsbVar.i();
                } else {
                    TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                    pagetablerow.cells = new ArrayList<>();
                    int max = Math.max(wsbVar.c, 1);
                    for (int i11 = 0; i11 < max; i11++) {
                        pagetablerow.cells.add(wsb.f());
                    }
                    wsbVar.a.rows.add(pagetablerow);
                    wsbVar.i();
                }
                x();
                s(i, 0);
                v();
            }
        }
    }

    public final int l(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        wsb wsbVar = this.G;
        if (wsbVar == null || (indexOf = wsbVar.g.indexOf(pagetablecell)) < 0) {
            return -1;
        }
        return indexOf + 1;
    }

    public final vo9 n(int i) {
        su9 m;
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
            kr9 kr9Var = this.s;
            int left = i - kr9Var.getLeft();
            ou9 ou9Var = this.x;
            ru9 ru9Var = this.w;
            int scrollX = kr9Var.getScrollX() + ((left - ou9Var.getLeft()) - ru9Var.getLeft());
            int top = ((i2 - kr9Var.getTop()) - ou9Var.getTop()) - ru9Var.getTop();
            for (int i3 = 0; i3 < ru9Var.getChildCount(); i3++) {
                View childAt = ru9Var.getChildAt(i3);
                if (childAt instanceof su9) {
                    su9 su9Var = (su9) childAt;
                    if (scrollX >= su9Var.getLeft() && scrollX < su9Var.getRight() && top >= su9Var.getTop() && top < su9Var.getBottom()) {
                        return su9Var.b;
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
        int d = s8f.d(this.a);
        if (!this.E) {
            d = i7;
            i7 = d;
        }
        vo9 vo9Var = this.r;
        int measuredHeight = vo9Var.getMeasuredHeight();
        wl0 wl0Var = this.a;
        int i8 = 0;
        if (wl0Var != null && (i5 = wl0Var.l) > 0) {
            i8 = bm.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        vo9Var.layout(bm.M(16.0f) + d, i8, o40.d(16.0f, i9, bm.M(16.0f) + d), i10);
        int M = bm.M(9.0f) + i10;
        kr9 kr9Var = this.s;
        kr9Var.layout(d, M, i9, kr9Var.getMeasuredHeight() + M);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        int i6 = 0;
        int max = Math.max(0, (size - this.c) - s8f.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (bm.M(16.0f) << 1)), 1073741824);
        vo9 vo9Var = this.r;
        vo9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = vo9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        kr9 kr9Var = this.s;
        kr9Var.measure(makeMeasureSpec2, 0);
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
        setMeasuredDimension(size, kr9Var.getMeasuredHeight() + bm.M(9.0f) + i6 + i3 + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.G != null) {
            kr9 kr9Var = this.s;
            int left = i - kr9Var.getLeft();
            ou9 ou9Var = this.x;
            ru9 ru9Var = this.w;
            int scrollX = kr9Var.getScrollX() + ((left - ou9Var.getLeft()) - ru9Var.getLeft());
            int top = ((i2 - kr9Var.getTop()) - ou9Var.getTop()) - ru9Var.getTop();
            wsb wsbVar = ru9Var.a;
            if (wsbVar != null && top >= (i3 = ru9Var.f[wsbVar.b])) {
                if (top < bm.M(4.0f) + bm.M(16.0f) + i3) {
                    int i4 = 1;
                    if (ru9Var.u()) {
                        int j = ru9Var.j();
                        int q = ru9Var.q();
                        if (j >= 0) {
                            int[] iArr = ru9Var.e;
                            if (scrollX >= iArr[j] && scrollX < iArr[q + 1]) {
                                return j;
                            }
                            return -1;
                        }
                        return -1;
                    }
                    TL_iv.pageTableCell a2 = ru9Var.a();
                    if (a2 != null && (a = ru9Var.a.a(a2)) >= 0) {
                        int i5 = a2.colspan;
                        if (i5 != 0) {
                            i4 = i5;
                        }
                        int[] iArr2 = ru9Var.e;
                        int i6 = iArr2[a];
                        int i7 = iArr2[Math.min(i4 + a, ru9Var.a.c)];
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

    public final su9 q(vo9 vo9Var) {
        for (ViewParent parent = vo9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof su9) {
                return (su9) parent;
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
            kr9 kr9Var = this.s;
            int left = i - kr9Var.getLeft();
            ou9 ou9Var = this.x;
            ru9 ru9Var = this.w;
            int scrollX = kr9Var.getScrollX() + ((left - ou9Var.getLeft()) - ru9Var.getLeft());
            int top = ((i2 - kr9Var.getTop()) - ou9Var.getTop()) - ru9Var.getTop();
            if (ru9Var.a != null && scrollX >= (ru9Var.e[0] - bm.M(16.0f)) - bm.M(4.0f) && scrollX < ru9Var.e[0]) {
                int i3 = 1;
                if (ru9Var.v()) {
                    int k = ru9Var.k();
                    int r = ru9Var.r();
                    if (k >= 0) {
                        int[] iArr = ru9Var.f;
                        if (top >= iArr[k] && top < iArr[r + 1]) {
                            return k;
                        }
                        return -1;
                    }
                    return -1;
                }
                TL_iv.pageTableCell a = ru9Var.a();
                if (a != null && (b = ru9Var.a.b(a)) >= 0) {
                    int i4 = a.rowspan;
                    if (i4 != 0) {
                        i3 = i4;
                    }
                    int[] iArr2 = ru9Var.f;
                    int i5 = iArr2[b];
                    int i6 = iArr2[Math.min(i3 + b, ru9Var.a.b)];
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
        wsb wsbVar = this.G;
        if (wsbVar != null && (i3 = wsbVar.b) != 0 && wsbVar.c != 0) {
            TL_iv.pageTableCell pagetablecell = this.G.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.G.c - 1))];
            if (pagetablecell != null) {
                post(new ak9(this, pagetablecell, (byte) 19));
            }
        }
    }

    public void setCellSelectionListener(mu9 mu9Var) {
        this.J = mu9Var;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            ru9 ru9Var = this.w;
            if (i < ru9Var.getChildCount()) {
                View childAt = ru9Var.getChildAt(i);
                if (childAt instanceof su9) {
                    ((su9) childAt).setLocked(z);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean t() {
        wsb wsbVar = this.G;
        if (wsbVar == null || wsbVar.g.isEmpty()) {
            return false;
        }
        su9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(0));
        if (m == null) {
            return false;
        }
        vo9 vo9Var = m.a;
        vo9Var.P();
        vo9Var.setSelection(0);
        return true;
    }

    public final boolean u(su9 su9Var, boolean z) {
        int indexOf;
        int i;
        wsb wsbVar = this.G;
        if (wsbVar != null && (indexOf = wsbVar.g.indexOf(su9Var.b)) >= 0) {
            if (z) {
                i = indexOf - 1;
            } else {
                i = indexOf + 1;
            }
            if (i >= 0 && i < this.G.g.size()) {
                su9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(i));
                if (m != null) {
                    vo9 vo9Var = m.a;
                    vo9Var.P();
                    vo9Var.setSelection(vo9Var.length());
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
        ru9 ru9Var;
        vo9 vo9Var = this.r;
        vo9Var.updateColors();
        int i = vxb.A6;
        rxb rxbVar = this.n;
        int u0 = vxb.u0(i, rxbVar);
        vo9Var.setTextColor(u0);
        vo9Var.setHintTextColor(vxb.p1(0.35f, u0));
        int i2 = 0;
        while (true) {
            ru9Var = this.w;
            if (i2 >= ru9Var.getChildCount()) {
                break;
            }
            View childAt = ru9Var.getChildAt(i2);
            if (childAt instanceof su9) {
                ((su9) childAt).a.updateColors();
            }
            i2++;
        }
        ru9Var.b();
        try {
            if (getBackground() instanceof mp9) {
                ((mp9) getBackground()).a(vxb.u0(vxb.X5, rxbVar));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public final void v() {
        z();
        mu9 mu9Var = this.J;
        if (mu9Var != null) {
            gr9 gr9Var = ((gq9) mu9Var).a;
            if (this == gr9Var.r4) {
                if (this.I.isEmpty()) {
                    gr9Var.P2();
                } else if (!gr9Var.K3) {
                    gr9Var.O4(this);
                }
            }
        }
    }

    public final void w() {
        wl0 wl0Var = this.a;
        if (wl0Var != null) {
            TL_iv.PageBlock pageBlock = wl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = ev9.f(this.r.getText());
            }
        }
    }

    public final void x() {
        ru9 ru9Var = this.w;
        ru9Var.s();
        ru9Var.requestLayout();
        ru9Var.invalidate();
        A();
        oq9 oq9Var = this.F;
        if (oq9Var != null && this.a != null) {
            oq9Var.a();
        }
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        wsb wsbVar = this.G;
        if (wsbVar != null && pagetablecell != null) {
            int b = wsbVar.b(pagetablecell);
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
                            wsb wsbVar2 = this.G;
                            TL_iv.pageTableCell pagetablecell3 = wsbVar2.d[min][min2];
                            int i11 = wsbVar2.e[min][min2];
                            int i12 = wsbVar2.f[min][min2];
                            int min5 = Math.min(wsbVar2.b - 1, (wsb.o(pagetablecell3) + i11) - 1);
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
