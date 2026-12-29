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
public final class ov9 extends to9 implements rle, xje {
    public boolean H;
    public nr9 I;
    public dhe J;
    public boolean K;
    public final LinkedHashSet L;
    public lv9 M;
    public final e92 N;
    public final ule n;
    public final wp9 r;
    public final js9 s;
    public final qv9 w;
    public final nv9 x;
    public final ArrayList y;

    public ov9(Context context, ule uleVar) {
        super(context);
        this.y = new ArrayList();
        this.L = new LinkedHashSet();
        this.N = new e92(this, (byte) 4);
        this.n = uleVar;
        setClipChildren(false);
        setClipToPadding(false);
        wp9 wp9Var = new wp9(context, uleVar);
        this.r = wp9Var;
        wp9Var.setAllowNewlines(false);
        wp9Var.setInputType(147457);
        wp9Var.setGravity(49);
        wp9Var.setTextSize(1, Math.max(8, apa.S0 - 2));
        wp9Var.setIncludeFontPadding(false);
        wp9Var.setMinHeight(0);
        wp9Var.setBackground(null);
        wp9Var.setPadding(nm.M(2.0f), nm.M(4.0f), nm.M(2.0f), 0);
        wp9Var.setHint(fj6.M0(2131753942, null));
        wp9Var.setCenterEmptyHint(true);
        wp9Var.setListener(new h39(this, (byte) 9));
        wp9Var.setDelegate(new o79(this, (byte) 16));
        addView(wp9Var);
        js9 js9Var = new js9(this, context, (byte) 1);
        this.s = js9Var;
        js9Var.setClipChildren(false);
        js9Var.setClipToPadding(false);
        js9Var.setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
        addView(js9Var, euh.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        qv9 qv9Var = new qv9(context, uleVar);
        this.w = qv9Var;
        nv9 nv9Var = new nv9(this, context);
        this.x = nv9Var;
        nv9Var.addView(qv9Var);
        js9Var.addView(nv9Var, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            qv9 qv9Var = this.w;
            if (i < qv9Var.getChildCount()) {
                View childAt = qv9Var.getChildAt(i);
                if (childAt instanceof rv9) {
                    rv9 rv9Var = (rv9) childAt;
                    wp9 wp9Var = rv9Var.a;
                    wp9Var.setListener(new uk9(this, rv9Var, (byte) 2));
                    wp9Var.setDelegate(new hv9(this, rv9Var, (byte) 0));
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.X5));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        yje yjeVar;
        super.dispatchDraw(canvas);
        if (this.J != null) {
            nr9 nr9Var = this.I;
            if (nr9Var != null) {
                yjeVar = nr9Var.a.getTextSelectionHelper();
            } else {
                yjeVar = null;
            }
            if (yjeVar != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                h(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    ike ikeVar = (ike) arrayList.get(i);
                    canvas.save();
                    canvas.translate(ikeVar.getX(), ikeVar.getY());
                    yjeVar.Y(canvas, this, i);
                    canvas.restore();
                }
            }
        }
    }

    @Override
    public final void e(int i) {
        requestLayout();
    }

    public final ikc g(int i) {
        int i2;
        dhe dheVar = this.J;
        if (dheVar == null || i <= 0 || i - 1 >= dheVar.g.size()) {
            return null;
        }
        return (ikc) this.J.g.get(i2);
    }

    public qv9 getGrid() {
        return this.w;
    }

    public dhe getModel() {
        return this.J;
    }

    public nm0 getRow() {
        return this.a;
    }

    public Set<ikc> getSelectedCells() {
        return this.L;
    }

    public wp9 getTitleEditText() {
        return this.r;
    }

    @Override
    public final void h(ArrayList arrayList) {
        wp9 wp9Var;
        Layout layout;
        if (this.J != null) {
            wp9 wp9Var2 = this.r;
            Layout layout2 = wp9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new jv9(this, layout2, wp9Var2.getPaddingLeft() + wp9Var2.getLeft(), wp9Var2.getPaddingTop() + wp9Var2.getTop()));
            }
            int size = this.J.g.size();
            for (int i = 0; i < size; i++) {
                ikc ikcVar = (ikc) this.J.g.get(i);
                qv9 qv9Var = this.w;
                rv9 m = qv9Var.m(ikcVar);
                if (m != null && (layout = (wp9Var = m.a).getLayout()) != null) {
                    js9 js9Var = this.s;
                    int left = js9Var.getLeft();
                    nv9 nv9Var = this.x;
                    int paddingLeft = wp9Var.getPaddingLeft() + wp9Var.getLeft() + m.getLeft() + ((qv9Var.getLeft() + (nv9Var.getLeft() + left)) - js9Var.getScrollX());
                    int top = js9Var.getTop();
                    arrayList.add(new kv9(layout, paddingLeft, wp9Var.getPaddingTop() + wp9Var.getTop() + m.getTop() + qv9Var.getTop() + nv9Var.getTop() + top, this.J.b(ikcVar) + 10, ikcVar));
                }
            }
        }
    }

    public final void i(boolean z) {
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
                        i = Math.min(i, this.J.a((ikc) it.next()));
                    }
                } else {
                    Iterator it2 = linkedHashSet.iterator();
                    i = 0;
                    while (it2.hasNext()) {
                        ikc ikcVar = (ikc) it2.next();
                        i = Math.max(i, dhe.n(ikcVar) + this.J.a(ikcVar));
                    }
                }
                linkedHashSet.clear();
                dhe dheVar = this.J;
                if (dheVar.b != 0 && (i2 = dheVar.c) != 0) {
                    if (i < 0) {
                        i3 = 0;
                    } else {
                        i3 = i;
                    }
                    if (i3 <= i2) {
                        i2 = i3;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[dheVar.b];
                    ArrayList arrayList = dheVar.g;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        ikc ikcVar2 = (ikc) obj;
                        int b = dheVar.b(ikcVar2);
                        int a = dheVar.a(ikcVar2);
                        int o = dhe.o(ikcVar2);
                        int i8 = ikcVar2.colspan;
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
                            for (int i9 = b; i9 < b + o && i9 < dheVar.b; i9++) {
                                zArr[i9] = true;
                            }
                        }
                        identityHashMap.put(ikcVar2, new int[]{b, i6, o, i8});
                    }
                    int i10 = 1;
                    int i11 = 0;
                    while (true) {
                        i4 = dheVar.b;
                        if (i11 >= i4) {
                            break;
                        }
                        if (zArr[i11]) {
                            i5 = i10;
                        } else {
                            i5 = i10;
                            identityHashMap.put(dhe.f(), new int[]{i11, i2, i5, i5});
                        }
                        i11++;
                        i10 = i5;
                    }
                    dheVar.j(identityHashMap, i4);
                    dheVar.i();
                } else {
                    TL_iv.pageBlockTable pageblocktable = dheVar.a;
                    if (pageblocktable.rows.isEmpty()) {
                        jkc jkcVar = new jkc();
                        ArrayList<ikc> arrayList2 = new ArrayList<>();
                        jkcVar.cells = arrayList2;
                        arrayList2.add(dhe.f());
                        pageblocktable.rows.add(jkcVar);
                    } else {
                        ArrayList<jkc> arrayList3 = pageblocktable.rows;
                        int size2 = arrayList3.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            jkc jkcVar2 = arrayList3.get(i12);
                            i12++;
                            jkc jkcVar3 = jkcVar2;
                            ArrayList<ikc> arrayList4 = jkcVar3.cells;
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList<>();
                                jkcVar3.cells = arrayList4;
                            }
                            arrayList4.add(dhe.f());
                        }
                    }
                    dheVar.i();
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
        qv9 qv9Var = this.w;
        if (qv9Var != null) {
            qv9Var.invalidate();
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
                        i = Math.min(i, this.J.b((ikc) it.next()));
                    }
                } else {
                    Iterator it2 = linkedHashSet.iterator();
                    i = 0;
                    while (it2.hasNext()) {
                        ikc ikcVar = (ikc) it2.next();
                        i = Math.max(i, dhe.o(ikcVar) + this.J.b(ikcVar));
                    }
                }
                linkedHashSet.clear();
                dhe dheVar = this.J;
                int i5 = dheVar.b;
                if (i5 != 0 && dheVar.c != 0) {
                    if (i < 0) {
                        i2 = 0;
                    } else {
                        i2 = i;
                    }
                    if (i2 <= i5) {
                        i5 = i2;
                    }
                    IdentityHashMap identityHashMap = new IdentityHashMap();
                    boolean[] zArr = new boolean[dheVar.c];
                    ArrayList arrayList = dheVar.g;
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        ikc ikcVar2 = (ikc) obj;
                        int b = dheVar.b(ikcVar2);
                        int a = dheVar.a(ikcVar2);
                        int o = dhe.o(ikcVar2);
                        int i7 = ikcVar2.colspan;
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
                            for (int i8 = a; i8 < a + i7 && i8 < dheVar.c; i8++) {
                                zArr[i8] = true;
                            }
                        }
                        identityHashMap.put(ikcVar2, new int[]{i4, a, o, i7});
                    }
                    int i9 = 1;
                    int i10 = 0;
                    while (i10 < dheVar.c) {
                        if (zArr[i10]) {
                            i3 = i9;
                        } else {
                            i3 = i9;
                            identityHashMap.put(dhe.f(), new int[]{i5, i10, i3, i3});
                        }
                        i10++;
                        i9 = i3;
                    }
                    dheVar.j(identityHashMap, dheVar.b + i9);
                    dheVar.i();
                } else {
                    jkc jkcVar = new jkc();
                    jkcVar.cells = new ArrayList<>();
                    int max = Math.max(dheVar.c, 1);
                    for (int i11 = 0; i11 < max; i11++) {
                        jkcVar.cells.add(dhe.f());
                    }
                    dheVar.a.rows.add(jkcVar);
                    dheVar.i();
                }
                x();
                s(i, 0);
                v();
            }
        }
    }

    public final int l(ikc ikcVar) {
        int indexOf;
        dhe dheVar = this.J;
        if (dheVar == null || (indexOf = dheVar.g.indexOf(ikcVar)) < 0) {
            return -1;
        }
        return indexOf + 1;
    }

    public final wp9 m(int i) {
        rv9 m;
        if (i == 0) {
            return this.r;
        }
        ikc g = g(i);
        if (g == null || (m = this.w.m(g)) == null) {
            return null;
        }
        return m.a;
    }

    public final ikc o(int i, int i2) {
        if (this.J != null) {
            js9 js9Var = this.s;
            int left = i - js9Var.getLeft();
            nv9 nv9Var = this.x;
            qv9 qv9Var = this.w;
            int scrollX = js9Var.getScrollX() + ((left - nv9Var.getLeft()) - qv9Var.getLeft());
            int top = ((i2 - js9Var.getTop()) - nv9Var.getTop()) - qv9Var.getTop();
            for (int i3 = 0; i3 < qv9Var.getChildCount(); i3++) {
                View childAt = qv9Var.getChildAt(i3);
                if (childAt instanceof rv9) {
                    rv9 rv9Var = (rv9) childAt;
                    if (scrollX >= rv9Var.getLeft() && scrollX < rv9Var.getRight() && top >= rv9Var.getTop() && top < rv9Var.getBottom()) {
                        return rv9Var.b;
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
        int d = zzh.d(this.a);
        if (!this.H) {
            d = i7;
            i7 = d;
        }
        wp9 wp9Var = this.r;
        int measuredHeight = wp9Var.getMeasuredHeight();
        nm0 nm0Var = this.a;
        int i8 = 0;
        if (nm0Var != null && (i5 = nm0Var.l) > 0) {
            i8 = nm.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        wp9Var.layout(nm.M(16.0f) + d, i8, h50.d(16.0f, i9, nm.M(16.0f) + d), i10);
        int M = nm.M(9.0f) + i10;
        js9 js9Var = this.s;
        js9Var.layout(d, M, i9, js9Var.getMeasuredHeight() + M);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        int i6 = 0;
        int max = Math.max(0, (size - this.c) - zzh.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (nm.M(16.0f) << 1)), 1073741824);
        wp9 wp9Var = this.r;
        wp9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = wp9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, 1073741824);
        js9 js9Var = this.s;
        js9Var.measure(makeMeasureSpec2, 0);
        nm0 nm0Var = this.a;
        if (nm0Var == null || (i5 = nm0Var.l) <= 0) {
            i3 = 0;
        } else {
            i3 = nm.M(((i5 - 1) << 4) + 10);
        }
        nm0 nm0Var2 = this.a;
        if (nm0Var2 != null && (i4 = nm0Var2.m) > 0) {
            i6 = nm.M(((i4 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, js9Var.getMeasuredHeight() + nm.M(9.0f) + i6 + i3 + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.J != null) {
            js9 js9Var = this.s;
            int left = i - js9Var.getLeft();
            nv9 nv9Var = this.x;
            qv9 qv9Var = this.w;
            int scrollX = js9Var.getScrollX() + ((left - nv9Var.getLeft()) - qv9Var.getLeft());
            int top = ((i2 - js9Var.getTop()) - nv9Var.getTop()) - qv9Var.getTop();
            dhe dheVar = qv9Var.a;
            if (dheVar != null && top >= (i3 = qv9Var.f[dheVar.b])) {
                if (top < nm.M(4.0f) + nm.M(16.0f) + i3) {
                    int i4 = 1;
                    if (qv9Var.u()) {
                        int j = qv9Var.j();
                        int q = qv9Var.q();
                        if (j >= 0) {
                            int[] iArr = qv9Var.e;
                            if (scrollX >= iArr[j] && scrollX < iArr[q + 1]) {
                                return j;
                            }
                            return -1;
                        }
                        return -1;
                    }
                    ikc a2 = qv9Var.a();
                    if (a2 != null && (a = qv9Var.a.a(a2)) >= 0) {
                        int i5 = a2.colspan;
                        if (i5 != 0) {
                            i4 = i5;
                        }
                        int[] iArr2 = qv9Var.e;
                        int i6 = iArr2[a];
                        int i7 = iArr2[Math.min(i4 + a, qv9Var.a.c)];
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

    public final rv9 q(wp9 wp9Var) {
        for (ViewParent parent = wp9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof rv9) {
                return (rv9) parent;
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
            js9 js9Var = this.s;
            int left = i - js9Var.getLeft();
            nv9 nv9Var = this.x;
            qv9 qv9Var = this.w;
            int scrollX = js9Var.getScrollX() + ((left - nv9Var.getLeft()) - qv9Var.getLeft());
            int top = ((i2 - js9Var.getTop()) - nv9Var.getTop()) - qv9Var.getTop();
            if (qv9Var.a != null && scrollX >= (qv9Var.e[0] - nm.M(16.0f)) - nm.M(4.0f) && scrollX < qv9Var.e[0]) {
                int i3 = 1;
                if (qv9Var.v()) {
                    int k = qv9Var.k();
                    int r = qv9Var.r();
                    if (k >= 0) {
                        int[] iArr = qv9Var.f;
                        if (top >= iArr[k] && top < iArr[r + 1]) {
                            return k;
                        }
                        return -1;
                    }
                    return -1;
                }
                ikc a = qv9Var.a();
                if (a != null && (b = qv9Var.a.b(a)) >= 0) {
                    int i4 = a.rowspan;
                    if (i4 != 0) {
                        i3 = i4;
                    }
                    int[] iArr2 = qv9Var.f;
                    int i5 = iArr2[b];
                    int i6 = iArr2[Math.min(i3 + b, qv9Var.a.b)];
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
        dhe dheVar = this.J;
        if (dheVar != null && (i3 = dheVar.b) != 0 && dheVar.c != 0) {
            ikc ikcVar = this.J.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.J.c - 1))];
            if (ikcVar != null) {
                post(new po9(this, ikcVar, (byte) 7));
            }
        }
    }

    public void setCellSelectionListener(lv9 lv9Var) {
        this.M = lv9Var;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            qv9 qv9Var = this.w;
            if (i < qv9Var.getChildCount()) {
                View childAt = qv9Var.getChildAt(i);
                if (childAt instanceof rv9) {
                    ((rv9) childAt).setLocked(z);
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final boolean t() {
        dhe dheVar = this.J;
        if (dheVar == null || dheVar.g.isEmpty()) {
            return false;
        }
        rv9 m = this.w.m((ikc) this.J.g.get(0));
        if (m == null) {
            return false;
        }
        wp9 wp9Var = m.a;
        wp9Var.P();
        wp9Var.setSelection(0);
        return true;
    }

    public final boolean u(rv9 rv9Var, boolean z) {
        int indexOf;
        int i;
        dhe dheVar = this.J;
        if (dheVar != null && (indexOf = dheVar.g.indexOf(rv9Var.b)) >= 0) {
            if (z) {
                i = indexOf - 1;
            } else {
                i = indexOf + 1;
            }
            if (i >= 0 && i < this.J.g.size()) {
                rv9 m = this.w.m((ikc) this.J.g.get(i));
                if (m != null) {
                    wp9 wp9Var = m.a;
                    wp9Var.P();
                    wp9Var.setSelection(wp9Var.length());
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
        qv9 qv9Var;
        wp9 wp9Var = this.r;
        wp9Var.updateColors();
        int i = yle.A6;
        ule uleVar = this.n;
        int u0 = yle.u0(i, uleVar);
        wp9Var.setTextColor(u0);
        wp9Var.setHintTextColor(yle.q1(0.35f, u0));
        int i2 = 0;
        while (true) {
            qv9Var = this.w;
            if (i2 >= qv9Var.getChildCount()) {
                break;
            }
            View childAt = qv9Var.getChildAt(i2);
            if (childAt instanceof rv9) {
                ((rv9) childAt).a.updateColors();
            }
            i2++;
        }
        qv9Var.b();
        try {
            if (getBackground() instanceof nq9) {
                ((nq9) getBackground()).a(yle.u0(yle.X5, uleVar));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void v() {
        z();
        lv9 lv9Var = this.M;
        if (lv9Var != null) {
            fs9 fs9Var = ((gr9) lv9Var).a;
            if (this == fs9Var.t4) {
                if (this.L.isEmpty()) {
                    fs9Var.R2();
                } else if (!fs9Var.M3) {
                    fs9Var.Q4(this);
                }
            }
        }
    }

    public final void w() {
        nm0 nm0Var = this.a;
        if (nm0Var != null) {
            TL_iv.PageBlock pageBlock = nm0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = dw9.f(this.r.getText());
            }
        }
    }

    public final void x() {
        qv9 qv9Var = this.w;
        qv9Var.s();
        qv9Var.requestLayout();
        qv9Var.invalidate();
        A();
        nr9 nr9Var = this.I;
        if (nr9Var != null && this.a != null) {
            nr9Var.a();
        }
    }

    public final void y(ikc ikcVar, ikc ikcVar2) {
        int i;
        dhe dheVar = this.J;
        if (dheVar != null && ikcVar != null) {
            int b = dheVar.b(ikcVar);
            int a = this.J.a(ikcVar);
            int b2 = this.J.b(ikcVar2);
            int a2 = this.J.a(ikcVar2);
            if (b >= 0 && a >= 0 && b2 >= 0 && a2 >= 0) {
                int min = Math.min(b, b2);
                int min2 = Math.min(a, a2);
                int i2 = this.J.b - 1;
                int i3 = ikcVar.rowspan;
                if (i3 == 0) {
                    i3 = 1;
                }
                int i4 = (b + i3) - 1;
                int i5 = ikcVar2.rowspan;
                if (i5 == 0) {
                    i5 = 1;
                }
                int min3 = Math.min(i2, Math.max(i4, (b2 + i5) - 1));
                int i6 = this.J.c - 1;
                int i7 = ikcVar.colspan;
                if (i7 == 0) {
                    i7 = 1;
                }
                int i8 = (a + i7) - 1;
                int i9 = ikcVar2.colspan;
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
                            dhe dheVar2 = this.J;
                            ikc ikcVar3 = dheVar2.d[min][min2];
                            int i11 = dheVar2.e[min][min2];
                            int i12 = dheVar2.f[min][min2];
                            int min5 = Math.min(dheVar2.b - 1, (dhe.o(ikcVar3) + i11) - 1);
                            int i13 = this.J.c - 1;
                            int i14 = ikcVar3.colspan;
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
            M = nm.M(1.0f);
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
