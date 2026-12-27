package defpackage;

import android.animation.ValueAnimator;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public class j97 {
    public final byte a;
    public int b;
    public boolean c;
    public boolean d;
    public final Object e;
    public final Object f;
    public Object g;
    public Object h;
    public Object i;
    public final Object j;
    public Object k;

    public j97(pb5 pb5Var, l97 l97Var, d97 d97Var, int i, l97 l97Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.k = null;
        this.c = false;
        this.d = false;
        this.j = new WeakReference(pb5Var);
        this.g = l97Var;
        this.e = d97Var;
        this.b = i;
        this.f = pb5Var.d;
        this.h = l97Var2;
        this.i = arrayList != null ? new ArrayList(arrayList) : null;
        pb5Var.a.postDelayed(new i97(this, (byte) 1), 15000L);
    }

    public final void a() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                d97 d97Var = (d97) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (d97Var != null) {
                        d97Var.h(0);
                        d97Var.d();
                        return;
                    }
                    return;
                }
                return;
            default:
                oo9 oo9Var = (oo9) obj;
                ValueAnimator valueAnimator = (ValueAnimator) this.g;
                if (valueAnimator == null) {
                    if (!oo9Var.Z1) {
                        return;
                    }
                } else {
                    valueAnimator.cancel();
                }
                oo9Var.setVerticalScrollBarEnabled(true);
                oo9Var.Z1 = false;
                to9 adapter = oo9Var.getAdapter();
                if (adapter instanceof rn9) {
                    ((rn9) adapter).E();
                }
                this.g = null;
                int childCount = oo9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = oo9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof rw5) {
                        ((rw5) childAt).b(false, false);
                    }
                }
                return;
        }
    }

    public final void b() {
        tc1 tc1Var;
        l97 l97Var = (l97) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.j;
        n97.b();
        if (!this.c && !this.d) {
            pb5 pb5Var = (pb5) weakReference.get();
            if (pb5Var != null && pb5Var.g == this && ((tc1Var = (tc1) this.k) == null || !tc1Var.isCancelled())) {
                this.c = true;
                pb5Var.g = null;
                pb5 pb5Var2 = (pb5) weakReference.get();
                if (pb5Var2 != null) {
                    HashMap hashMap = pb5Var2.b;
                    if (pb5Var2.d == l97Var) {
                        Message obtainMessage = pb5Var2.a.obtainMessage(263, l97Var);
                        obtainMessage.arg1 = i;
                        obtainMessage.sendToTarget();
                        d97 d97Var = pb5Var2.e;
                        if (d97Var != null) {
                            d97Var.h(i);
                            pb5Var2.e.d();
                        }
                        if (!hashMap.isEmpty()) {
                            for (d97 d97Var2 : hashMap.values()) {
                                d97Var2.h(i);
                                d97Var2.d();
                            }
                            hashMap.clear();
                        }
                        pb5Var2.e = null;
                    }
                }
                pb5 pb5Var3 = (pb5) weakReference.get();
                if (pb5Var3 != null) {
                    l97 l97Var2 = (l97) this.g;
                    pb5Var3.d = l97Var2;
                    pb5Var3.e = (d97) this.e;
                    l97 l97Var3 = (l97) this.h;
                    mb5 mb5Var = pb5Var3.a;
                    if (l97Var3 == null) {
                        Message obtainMessage2 = mb5Var.obtainMessage(262, new he8(l97Var, l97Var2));
                        obtainMessage2.arg1 = i;
                        obtainMessage2.sendToTarget();
                    } else {
                        Message obtainMessage3 = mb5Var.obtainMessage(264, new he8(l97Var3, l97Var2));
                        obtainMessage3.arg1 = i;
                        obtainMessage3.sendToTarget();
                    }
                    pb5Var3.b.clear();
                    pb5Var3.g();
                    pb5Var3.l();
                    ArrayList arrayList = (ArrayList) this.i;
                    if (arrayList != null) {
                        pb5Var3.d.n(arrayList);
                        return;
                    }
                    return;
                }
                return;
            }
            a();
        }
    }

    public final void c(int i, int i2, boolean z) {
        d(i, i2, z, false);
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        boolean z3;
        rn9 rn9Var;
        to9 to9Var;
        long j;
        HashMap hashMap = (HashMap) this.k;
        SparseArray sparseArray = (SparseArray) this.j;
        xh6 xh6Var = (xh6) this.f;
        oo9 oo9Var = (oo9) this.e;
        if (!oo9Var.Z1) {
            if (oo9Var.getItemAnimator() != null) {
                if (z2) {
                    yo9 itemAnimator = oo9Var.getItemAnimator();
                    pn9 pn9Var = new pn9(this, i, i2, z);
                    if (!itemAnimator.k()) {
                        d(i, i2, z, false);
                    } else {
                        itemAnimator.b.add(pn9Var);
                        return;
                    }
                } else if (oo9Var.getItemAnimator().k()) {
                    return;
                }
            }
            if (this.b == -1) {
                xh6Var.h1(i, i2, z);
                return;
            }
            int childCount = oo9Var.getChildCount();
            if (childCount != 0 && oo9Var.getVisibility() == 0 && kq7.g1().getBoolean("view_animations", true)) {
                if (this.b == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                oo9Var.setScrollEnabled(false);
                ArrayList arrayList = new ArrayList();
                sparseArray.clear();
                to9 adapter = oo9Var.getAdapter();
                hashMap.clear();
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = oo9Var.getChildAt(i3);
                    arrayList.add(childAt);
                    xh6Var.getClass();
                    sparseArray.put(ap9.G(childAt), childAt);
                    if (adapter != null && (adapter.b || this.c)) {
                        if (this.c) {
                            int b = ((bp9) childAt.getLayoutParams()).a.b();
                            if (b < 0) {
                                to9Var = adapter;
                                i3++;
                                adapter = to9Var;
                            } else {
                                to9Var = adapter;
                                j = adapter.c(b);
                            }
                        } else {
                            to9Var = adapter;
                            j = ((bp9) childAt.getLayoutParams()).a.e;
                        }
                        hashMap.put(Long.valueOf(j), childAt);
                    } else {
                        to9Var = adapter;
                    }
                    if (childAt instanceof rw5) {
                        ((rw5) childAt).b(true, true);
                    }
                    i3++;
                    adapter = to9Var;
                }
                to9 to9Var2 = adapter;
                oo9Var.I0();
                oo9Var.u0();
                la laVar = oo9Var.d;
                laVar.l((ArrayList) laVar.d);
                laVar.l((ArrayList) laVar.e);
                laVar.b = 0;
                vl2 vl2Var = oo9Var.b;
                to9 to9Var3 = oo9Var.x;
                vl2Var.e(to9Var3, to9Var3);
                oo9Var.y0.f = true;
                oo9Var.e.j0();
                vl2Var.m();
                if (to9Var2 instanceof rn9) {
                    rn9Var = (rn9) to9Var2;
                } else {
                    rn9Var = null;
                }
                rn9 rn9Var2 = rn9Var;
                xh6Var.h1(i, i2, z);
                if (to9Var2 != null) {
                    to9Var2.f();
                }
                oo9Var.I0();
                oo9Var.setVerticalScrollBarEnabled(false);
                i5h i5hVar = (i5h) this.i;
                if (i5hVar != null) {
                    i5hVar.c();
                }
                oo9Var.Z1 = true;
                if (rn9Var2 != null) {
                    rn9Var2.c = true;
                    rn9Var2.d = false;
                    rn9Var2.e.clear();
                    rn9Var2.f.clear();
                }
                oo9Var.addOnLayoutChangeListener(new qn9(this, to9Var2, arrayList, z3, rn9Var2));
                return;
            }
            xh6Var.h1(i, i2, z);
        }
    }

    public void e(int i) {
        this.b = i;
    }

    public j97(oo9 oo9Var, xh6 xh6Var) {
        this.a = (byte) 1;
        this.j = new SparseArray();
        this.k = new HashMap();
        this.e = oo9Var;
        this.f = xh6Var;
    }
}
