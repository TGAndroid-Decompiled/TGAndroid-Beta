package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public class v07 implements d77 {
    public final byte a;
    public int b;
    public boolean c;
    public boolean d;
    public final Object e;
    public final Object f;
    public Object h;
    public Object n;
    public Object r;
    public final Object s;
    public Object w;

    public v07(z35 z35Var, x07 x07Var, o07 o07Var, int i, x07 x07Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.w = null;
        this.c = false;
        this.d = false;
        this.s = new WeakReference(z35Var);
        this.h = x07Var;
        this.e = o07Var;
        this.b = i;
        this.f = z35Var.d;
        this.n = x07Var2;
        this.r = arrayList != null ? new ArrayList(arrayList) : null;
        z35Var.a.postDelayed(new u07(this, (byte) 1), 15000L);
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(jta jtaVar, t7 t7Var) {
        boolean z;
        if (jtaVar != null) {
            z = true;
        } else {
            z = false;
        }
        if (this.c != z) {
            this.c = z;
            View view = (View) this.r;
            if (z) {
                this.b = view.getVisibility();
                ((View) this.r).setVisibility(4);
            } else if (view.getVisibility() == 4) {
                ((View) this.r).setVisibility(this.b);
            }
        }
    }

    @Override
    public final boolean c(t7 t7Var, RectF rectF) {
        rectF.set(0.0f, 0.0f, ((View) this.r).getWidth(), ((View) this.r).getHeight());
        return true;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final boolean e(t7 t7Var) {
        return false;
    }

    public final void f() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                o07 o07Var = (o07) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (o07Var != null) {
                        o07Var.h(0);
                        o07Var.d();
                        return;
                    }
                    return;
                }
                return;
            default:
                ValueAnimator valueAnimator = (ValueAnimator) this.h;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ce9 ce9Var = (ce9) obj;
                ce9Var.setVerticalScrollBarEnabled(true);
                ce9Var.W1 = false;
                ie9 adapter = ce9Var.getAdapter();
                if (adapter instanceof ed9) {
                    ((ed9) adapter).E();
                }
                this.h = null;
                int childCount = ce9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = ce9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof yo5) {
                        ((yo5) childAt).b(false, false);
                    }
                }
                return;
        }
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        rm0 rm0Var = (rm0) this.n;
        return rm0Var.a(rm0Var.e);
    }

    @Override
    public final dm0 getButtonsGlassColorProvider() {
        return (rm0) this.n;
    }

    @Override
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override
    public final dm0 getMenuGlassColorProvider() {
        return (rm0) this.n;
    }

    @Override
    public final View getMenuHostView() {
        return (View) this.r;
    }

    @Override
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public final nvb getMenuResourcesProvider() {
        return (nvb) this.h;
    }

    @Override
    public final int getMenuRise() {
        return 0;
    }

    @Override
    public final View getMenuView() {
        return (View) this.r;
    }

    @Override
    public final jta getOpenMenuOverlay() {
        if (this.c) {
            return (jta) this.e;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final boolean i() {
        int i;
        int[] iArr = (int[]) this.s;
        Rect rect = (Rect) this.w;
        View view = (View) this.r;
        if (view != null && !this.d) {
            view.getLocationOnScreen(iArr);
            ((View) this.r).getWindowVisibleDisplayFrame(rect);
            if (rect.height() > 0) {
                i = rect.centerY();
            } else {
                i = ul.q.y / 2;
            }
            if ((((View) this.r).getHeight() / 2) + iArr[1] > i) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean j(t7 t7Var) {
        return true;
    }

    @Override
    public final lm0 k(jta jtaVar) {
        lm0 c = ((hh0) this.f).d.c(jtaVar, null, false);
        c.q((rm0) this.n);
        er8.r(c, ul.M(21.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void m() {
        bb1 bb1Var;
        x07 x07Var = (x07) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.s;
        z07.b();
        if (!this.c && !this.d) {
            z35 z35Var = (z35) weakReference.get();
            if (z35Var != null && z35Var.g == this && ((bb1Var = (bb1) this.w) == null || !bb1Var.isCancelled())) {
                this.c = true;
                z35Var.g = null;
                z35 z35Var2 = (z35) weakReference.get();
                if (z35Var2 != null) {
                    HashMap hashMap = z35Var2.b;
                    if (z35Var2.d == x07Var) {
                        Message obtainMessage = z35Var2.a.obtainMessage(263, x07Var);
                        obtainMessage.arg1 = i;
                        obtainMessage.sendToTarget();
                        o07 o07Var = z35Var2.e;
                        if (o07Var != null) {
                            o07Var.h(i);
                            z35Var2.e.d();
                        }
                        if (!hashMap.isEmpty()) {
                            for (o07 o07Var2 : hashMap.values()) {
                                o07Var2.h(i);
                                o07Var2.d();
                            }
                            hashMap.clear();
                        }
                        z35Var2.e = null;
                    }
                }
                z35 z35Var3 = (z35) weakReference.get();
                if (z35Var3 != null) {
                    x07 x07Var2 = (x07) this.h;
                    z35Var3.d = x07Var2;
                    z35Var3.e = (o07) this.e;
                    x07 x07Var3 = (x07) this.n;
                    w35 w35Var = z35Var3.a;
                    if (x07Var3 == null) {
                        Message obtainMessage2 = w35Var.obtainMessage(262, new f48(x07Var, x07Var2));
                        obtainMessage2.arg1 = i;
                        obtainMessage2.sendToTarget();
                    } else {
                        Message obtainMessage3 = w35Var.obtainMessage(264, new f48(x07Var3, x07Var2));
                        obtainMessage3.arg1 = i;
                        obtainMessage3.sendToTarget();
                    }
                    z35Var3.b.clear();
                    z35Var3.g();
                    z35Var3.l();
                    ArrayList arrayList = (ArrayList) this.r;
                    if (arrayList != null) {
                        z35Var3.d.n(arrayList);
                        return;
                    }
                    return;
                }
                return;
            }
            f();
        }
    }

    public final void n(int i, int i2, boolean z) {
        o(i, i2, z, false);
    }

    public final void o(int i, int i2, boolean z, boolean z2) {
        boolean z3;
        ed9 ed9Var;
        ie9 ie9Var;
        long j;
        HashMap hashMap = (HashMap) this.w;
        SparseArray sparseArray = (SparseArray) this.s;
        l96 l96Var = (l96) this.f;
        ce9 ce9Var = (ce9) this.e;
        if (!ce9Var.W1) {
            if (ce9Var.getItemAnimator() != null) {
                if (z2) {
                    ne9 itemAnimator = ce9Var.getItemAnimator();
                    cd9 cd9Var = new cd9(this, i, i2, z);
                    if (!itemAnimator.k()) {
                        o(i, i2, z, false);
                    } else {
                        itemAnimator.b.add(cd9Var);
                        return;
                    }
                } else if (ce9Var.getItemAnimator().k()) {
                    return;
                }
            }
            if (this.b == -1) {
                l96Var.h1(i, i2, z);
                return;
            }
            int childCount = ce9Var.getChildCount();
            if (childCount != 0 && ce9Var.getVisibility() == 0 && qh7.e1().getBoolean("view_animations", true)) {
                if (this.b == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ce9Var.setScrollEnabled(false);
                ArrayList arrayList = new ArrayList();
                sparseArray.clear();
                ie9 adapter = ce9Var.getAdapter();
                hashMap.clear();
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = ce9Var.getChildAt(i3);
                    arrayList.add(childAt);
                    l96Var.getClass();
                    sparseArray.put(pe9.G(childAt), childAt);
                    if (adapter != null && (adapter.b || this.c)) {
                        if (this.c) {
                            int b = ((qe9) childAt.getLayoutParams()).a.b();
                            if (b < 0) {
                                ie9Var = adapter;
                                i3++;
                                adapter = ie9Var;
                            } else {
                                ie9Var = adapter;
                                j = adapter.c(b);
                            }
                        } else {
                            ie9Var = adapter;
                            j = ((qe9) childAt.getLayoutParams()).a.e;
                        }
                        hashMap.put(Long.valueOf(j), childAt);
                    } else {
                        ie9Var = adapter;
                    }
                    if (childAt instanceof yo5) {
                        ((yo5) childAt).b(true, true);
                    }
                    i3++;
                    adapter = ie9Var;
                }
                ie9 ie9Var2 = adapter;
                ce9Var.G0();
                ce9Var.s0();
                ka kaVar = ce9Var.d;
                kaVar.l((ArrayList) kaVar.d);
                kaVar.l((ArrayList) kaVar.e);
                kaVar.b = 0;
                ij2 ij2Var = ce9Var.b;
                ie9 ie9Var3 = ce9Var.x;
                ij2Var.e(ie9Var3, ie9Var3);
                ce9Var.v0.f = true;
                ce9Var.e.i0();
                ij2Var.m();
                if (ie9Var2 instanceof ed9) {
                    ed9Var = (ed9) ie9Var2;
                } else {
                    ed9Var = null;
                }
                ed9 ed9Var2 = ed9Var;
                l96Var.h1(i, i2, z);
                if (ie9Var2 != null) {
                    ie9Var2.f();
                }
                ce9Var.G0();
                ce9Var.setVerticalScrollBarEnabled(false);
                y5f y5fVar = (y5f) this.r;
                if (y5fVar != null) {
                    y5fVar.c();
                }
                ce9Var.W1 = true;
                if (ed9Var2 != null) {
                    ed9Var2.c = true;
                    ed9Var2.d = false;
                    ed9Var2.e.clear();
                    ed9Var2.f.clear();
                }
                ce9Var.addOnLayoutChangeListener(new dd9(this, ie9Var2, arrayList, z3, ed9Var2));
                return;
            }
            l96Var.h1(i, i2, z);
        }
    }

    public void p(int i) {
        this.b = i;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        o35 o35Var = ((hh0) this.f).e;
        if (o35Var != null) {
            o35Var.j(f);
        }
    }

    public v07(ce9 ce9Var, l96 l96Var) {
        this.a = (byte) 1;
        this.s = new SparseArray();
        this.w = new HashMap();
        this.e = ce9Var;
        this.f = l96Var;
    }

    public v07(jta jtaVar, hh0 hh0Var, nvb nvbVar) {
        this.a = (byte) 2;
        this.b = 0;
        this.s = new int[2];
        this.w = new Rect();
        this.e = jtaVar;
        this.f = hh0Var;
        this.h = nvbVar;
        this.n = c2e.l(nvbVar);
    }
}
