package defpackage;

import android.animation.ValueAnimator;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public class q37 {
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

    public q37(h65 h65Var, s37 s37Var, k37 k37Var, int i, s37 s37Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.k = null;
        this.c = false;
        this.d = false;
        this.j = new WeakReference(h65Var);
        this.g = s37Var;
        this.e = k37Var;
        this.b = i;
        this.f = h65Var.d;
        this.h = s37Var2;
        this.i = arrayList != null ? new ArrayList(arrayList) : null;
        h65Var.a.postDelayed(new p37(this, (byte) 1), 15000L);
    }

    public final void a() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                k37 k37Var = (k37) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (k37Var != null) {
                        k37Var.h(0);
                        k37Var.d();
                        return;
                    }
                    return;
                }
                return;
            default:
                ValueAnimator valueAnimator = (ValueAnimator) this.g;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                bi9 bi9Var = (bi9) obj;
                bi9Var.setVerticalScrollBarEnabled(true);
                bi9Var.W1 = false;
                gi9 adapter = bi9Var.getAdapter();
                if (adapter instanceof dh9) {
                    ((dh9) adapter).E();
                }
                this.g = null;
                int childCount = bi9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = bi9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof mr5) {
                        ((mr5) childAt).b(false, false);
                    }
                }
                return;
        }
    }

    public final void b() {
        gb1 gb1Var;
        s37 s37Var = (s37) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.j;
        u37.b();
        if (!this.c && !this.d) {
            h65 h65Var = (h65) weakReference.get();
            if (h65Var != null && h65Var.g == this && ((gb1Var = (gb1) this.k) == null || !gb1Var.isCancelled())) {
                this.c = true;
                h65Var.g = null;
                h65 h65Var2 = (h65) weakReference.get();
                if (h65Var2 != null) {
                    HashMap hashMap = h65Var2.b;
                    if (h65Var2.d == s37Var) {
                        Message obtainMessage = h65Var2.a.obtainMessage(263, s37Var);
                        obtainMessage.arg1 = i;
                        obtainMessage.sendToTarget();
                        k37 k37Var = h65Var2.e;
                        if (k37Var != null) {
                            k37Var.h(i);
                            h65Var2.e.d();
                        }
                        if (!hashMap.isEmpty()) {
                            for (k37 k37Var2 : hashMap.values()) {
                                k37Var2.h(i);
                                k37Var2.d();
                            }
                            hashMap.clear();
                        }
                        h65Var2.e = null;
                    }
                }
                h65 h65Var3 = (h65) weakReference.get();
                if (h65Var3 != null) {
                    s37 s37Var2 = (s37) this.g;
                    h65Var3.d = s37Var2;
                    h65Var3.e = (k37) this.e;
                    s37 s37Var3 = (s37) this.h;
                    e65 e65Var = h65Var3.a;
                    if (s37Var3 == null) {
                        Message obtainMessage2 = e65Var.obtainMessage(262, new a88(s37Var, s37Var2));
                        obtainMessage2.arg1 = i;
                        obtainMessage2.sendToTarget();
                    } else {
                        Message obtainMessage3 = e65Var.obtainMessage(264, new a88(s37Var3, s37Var2));
                        obtainMessage3.arg1 = i;
                        obtainMessage3.sendToTarget();
                    }
                    h65Var3.b.clear();
                    h65Var3.g();
                    h65Var3.l();
                    ArrayList arrayList = (ArrayList) this.i;
                    if (arrayList != null) {
                        h65Var3.d.n(arrayList);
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
        dh9 dh9Var;
        gi9 gi9Var;
        long j;
        HashMap hashMap = (HashMap) this.k;
        SparseArray sparseArray = (SparseArray) this.j;
        cc6 cc6Var = (cc6) this.f;
        bi9 bi9Var = (bi9) this.e;
        if (!bi9Var.W1) {
            if (bi9Var.getItemAnimator() != null) {
                if (z2) {
                    li9 itemAnimator = bi9Var.getItemAnimator();
                    bh9 bh9Var = new bh9(this, i, i2, z);
                    if (!itemAnimator.k()) {
                        d(i, i2, z, false);
                    } else {
                        itemAnimator.b.add(bh9Var);
                        return;
                    }
                } else if (bi9Var.getItemAnimator().k()) {
                    return;
                }
            }
            if (this.b == -1) {
                cc6Var.h1(i, i2, z);
                return;
            }
            int childCount = bi9Var.getChildCount();
            if (childCount != 0 && bi9Var.getVisibility() == 0 && pk7.e1().getBoolean("view_animations", true)) {
                if (this.b == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                bi9Var.setScrollEnabled(false);
                ArrayList arrayList = new ArrayList();
                sparseArray.clear();
                gi9 adapter = bi9Var.getAdapter();
                hashMap.clear();
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = bi9Var.getChildAt(i3);
                    arrayList.add(childAt);
                    cc6Var.getClass();
                    sparseArray.put(ni9.G(childAt), childAt);
                    if (adapter != null && (adapter.b || this.c)) {
                        if (this.c) {
                            int b = ((oi9) childAt.getLayoutParams()).a.b();
                            if (b < 0) {
                                gi9Var = adapter;
                                i3++;
                                adapter = gi9Var;
                            } else {
                                gi9Var = adapter;
                                j = adapter.c(b);
                            }
                        } else {
                            gi9Var = adapter;
                            j = ((oi9) childAt.getLayoutParams()).a.e;
                        }
                        hashMap.put(Long.valueOf(j), childAt);
                    } else {
                        gi9Var = adapter;
                    }
                    if (childAt instanceof mr5) {
                        ((mr5) childAt).b(true, true);
                    }
                    i3++;
                    adapter = gi9Var;
                }
                gi9 gi9Var2 = adapter;
                bi9Var.I0();
                bi9Var.u0();
                la laVar = bi9Var.d;
                laVar.l((ArrayList) laVar.d);
                laVar.l((ArrayList) laVar.e);
                laVar.b = 0;
                yj2 yj2Var = bi9Var.b;
                gi9 gi9Var3 = bi9Var.x;
                yj2Var.e(gi9Var3, gi9Var3);
                bi9Var.v0.f = true;
                bi9Var.e.h0();
                yj2Var.m();
                if (gi9Var2 instanceof dh9) {
                    dh9Var = (dh9) gi9Var2;
                } else {
                    dh9Var = null;
                }
                dh9 dh9Var2 = dh9Var;
                cc6Var.h1(i, i2, z);
                if (gi9Var2 != null) {
                    gi9Var2.f();
                }
                bi9Var.I0();
                bi9Var.setVerticalScrollBarEnabled(false);
                ybf ybfVar = (ybf) this.i;
                if (ybfVar != null) {
                    ybfVar.c();
                }
                bi9Var.W1 = true;
                if (dh9Var2 != null) {
                    dh9Var2.c = true;
                    dh9Var2.d = false;
                    dh9Var2.e.clear();
                    dh9Var2.f.clear();
                }
                bi9Var.addOnLayoutChangeListener(new ch9(this, gi9Var2, arrayList, z3, dh9Var2));
                return;
            }
            cc6Var.h1(i, i2, z);
        }
    }

    public void e(int i) {
        this.b = i;
    }

    public q37(bi9 bi9Var, cc6 cc6Var) {
        this.a = (byte) 1;
        this.j = new SparseArray();
        this.k = new HashMap();
        this.e = bi9Var;
        this.f = cc6Var;
    }
}
