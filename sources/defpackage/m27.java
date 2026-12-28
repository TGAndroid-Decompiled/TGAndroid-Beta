package defpackage;

import android.animation.ValueAnimator;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public class m27 {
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

    public m27(m75 m75Var, o27 o27Var, f27 f27Var, int i, o27 o27Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.k = null;
        this.c = false;
        this.d = false;
        this.j = new WeakReference(m75Var);
        this.g = o27Var;
        this.e = f27Var;
        this.b = i;
        this.f = m75Var.d;
        this.h = o27Var2;
        this.i = arrayList != null ? new ArrayList(arrayList) : null;
        m75Var.a.postDelayed(new l27(this, (byte) 1), 15000L);
    }

    public final void a() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                f27 f27Var = (f27) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (f27Var != null) {
                        f27Var.h(0);
                        f27Var.d();
                        return;
                    }
                    return;
                }
                return;
            default:
                kf9 kf9Var = (kf9) obj;
                ValueAnimator valueAnimator = (ValueAnimator) this.g;
                if (valueAnimator == null) {
                    if (!kf9Var.Z1) {
                        return;
                    }
                } else {
                    valueAnimator.cancel();
                }
                kf9Var.setVerticalScrollBarEnabled(true);
                kf9Var.Z1 = false;
                of9 adapter = kf9Var.getAdapter();
                if (adapter instanceof ne9) {
                    ((ne9) adapter).E();
                }
                this.g = null;
                int childCount = kf9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = kf9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof cr5) {
                        ((cr5) childAt).b(false, false);
                    }
                }
                return;
        }
    }

    public final void b() {
        lb1 lb1Var;
        o27 o27Var = (o27) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.j;
        q27.b();
        if (!this.c && !this.d) {
            m75 m75Var = (m75) weakReference.get();
            if (m75Var != null && m75Var.g == this && ((lb1Var = (lb1) this.k) == null || !lb1Var.isCancelled())) {
                this.c = true;
                m75Var.g = null;
                m75 m75Var2 = (m75) weakReference.get();
                if (m75Var2 != null) {
                    HashMap hashMap = m75Var2.b;
                    if (m75Var2.d == o27Var) {
                        Message obtainMessage = m75Var2.a.obtainMessage(263, o27Var);
                        obtainMessage.arg1 = i;
                        obtainMessage.sendToTarget();
                        f27 f27Var = m75Var2.e;
                        if (f27Var != null) {
                            f27Var.h(i);
                            m75Var2.e.d();
                        }
                        if (!hashMap.isEmpty()) {
                            for (f27 f27Var2 : hashMap.values()) {
                                f27Var2.h(i);
                                f27Var2.d();
                            }
                            hashMap.clear();
                        }
                        m75Var2.e = null;
                    }
                }
                m75 m75Var3 = (m75) weakReference.get();
                if (m75Var3 != null) {
                    o27 o27Var2 = (o27) this.g;
                    m75Var3.d = o27Var2;
                    m75Var3.e = (f27) this.e;
                    o27 o27Var3 = (o27) this.h;
                    j75 j75Var = m75Var3.a;
                    if (o27Var3 == null) {
                        Message obtainMessage2 = j75Var.obtainMessage(262, new n68(o27Var, o27Var2));
                        obtainMessage2.arg1 = i;
                        obtainMessage2.sendToTarget();
                    } else {
                        Message obtainMessage3 = j75Var.obtainMessage(264, new n68(o27Var3, o27Var2));
                        obtainMessage3.arg1 = i;
                        obtainMessage3.sendToTarget();
                    }
                    m75Var3.b.clear();
                    m75Var3.g();
                    m75Var3.l();
                    ArrayList arrayList = (ArrayList) this.i;
                    if (arrayList != null) {
                        m75Var3.d.n(arrayList);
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
        ne9 ne9Var;
        of9 of9Var;
        long j;
        HashMap hashMap = (HashMap) this.k;
        SparseArray sparseArray = (SparseArray) this.j;
        tb6 tb6Var = (tb6) this.f;
        kf9 kf9Var = (kf9) this.e;
        if (!kf9Var.Z1) {
            if (kf9Var.getItemAnimator() != null) {
                if (z2) {
                    tf9 itemAnimator = kf9Var.getItemAnimator();
                    le9 le9Var = new le9(this, i, i2, z);
                    if (!itemAnimator.k()) {
                        d(i, i2, z, false);
                    } else {
                        itemAnimator.b.add(le9Var);
                        return;
                    }
                } else if (kf9Var.getItemAnimator().k()) {
                    return;
                }
            }
            if (this.b == -1) {
                tb6Var.h1(i, i2, z);
                return;
            }
            int childCount = kf9Var.getChildCount();
            if (childCount != 0 && kf9Var.getVisibility() == 0 && gj7.g1().getBoolean("view_animations", true)) {
                if (this.b == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                kf9Var.setScrollEnabled(false);
                ArrayList arrayList = new ArrayList();
                sparseArray.clear();
                of9 adapter = kf9Var.getAdapter();
                hashMap.clear();
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = kf9Var.getChildAt(i3);
                    arrayList.add(childAt);
                    tb6Var.getClass();
                    sparseArray.put(vf9.G(childAt), childAt);
                    if (adapter != null && (adapter.b || this.c)) {
                        if (this.c) {
                            int b = ((wf9) childAt.getLayoutParams()).a.b();
                            if (b < 0) {
                                of9Var = adapter;
                                i3++;
                                adapter = of9Var;
                            } else {
                                of9Var = adapter;
                                j = adapter.c(b);
                            }
                        } else {
                            of9Var = adapter;
                            j = ((wf9) childAt.getLayoutParams()).a.e;
                        }
                        hashMap.put(Long.valueOf(j), childAt);
                    } else {
                        of9Var = adapter;
                    }
                    if (childAt instanceof cr5) {
                        ((cr5) childAt).b(true, true);
                    }
                    i3++;
                    adapter = of9Var;
                }
                of9 of9Var2 = adapter;
                kf9Var.I0();
                kf9Var.u0();
                ja jaVar = kf9Var.d;
                jaVar.l((ArrayList) jaVar.d);
                jaVar.l((ArrayList) jaVar.e);
                jaVar.b = 0;
                ij2 ij2Var = kf9Var.b;
                of9 of9Var3 = kf9Var.x;
                ij2Var.e(of9Var3, of9Var3);
                kf9Var.y0.f = true;
                kf9Var.e.c0();
                ij2Var.m();
                if (of9Var2 instanceof ne9) {
                    ne9Var = (ne9) of9Var2;
                } else {
                    ne9Var = null;
                }
                ne9 ne9Var2 = ne9Var;
                tb6Var.h1(i, i2, z);
                if (of9Var2 != null) {
                    of9Var2.f();
                }
                kf9Var.I0();
                kf9Var.setVerticalScrollBarEnabled(false);
                awh awhVar = (awh) this.i;
                if (awhVar != null) {
                    awhVar.c();
                }
                kf9Var.Z1 = true;
                if (ne9Var2 != null) {
                    ne9Var2.c = true;
                    ne9Var2.d = false;
                    ne9Var2.e.clear();
                    ne9Var2.f.clear();
                }
                kf9Var.addOnLayoutChangeListener(new me9(this, of9Var2, arrayList, z3, ne9Var2));
                return;
            }
            tb6Var.h1(i, i2, z);
        }
    }

    public void e(int i) {
        this.b = i;
    }

    public m27(kf9 kf9Var, tb6 tb6Var) {
        this.a = (byte) 1;
        this.j = new SparseArray();
        this.k = new HashMap();
        this.e = kf9Var;
        this.f = tb6Var;
    }
}
