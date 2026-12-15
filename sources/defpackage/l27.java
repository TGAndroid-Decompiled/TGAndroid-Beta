package defpackage;

import android.animation.ValueAnimator;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public class l27 {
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

    public l27(w55 w55Var, n27 n27Var, f27 f27Var, int i, n27 n27Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.k = null;
        this.c = false;
        this.d = false;
        this.j = new WeakReference(w55Var);
        this.g = n27Var;
        this.e = f27Var;
        this.b = i;
        this.f = w55Var.d;
        this.h = n27Var2;
        this.i = arrayList != null ? new ArrayList(arrayList) : null;
        w55Var.a.postDelayed(new k27(this, (byte) 1), 15000L);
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
                ValueAnimator valueAnimator = (ValueAnimator) this.g;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                eg9 eg9Var = (eg9) obj;
                eg9Var.setVerticalScrollBarEnabled(true);
                eg9Var.W1 = false;
                jg9 adapter = eg9Var.getAdapter();
                if (adapter instanceof gf9) {
                    ((gf9) adapter).E();
                }
                this.g = null;
                int childCount = eg9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = eg9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof zq5) {
                        ((zq5) childAt).b(false, false);
                    }
                }
                return;
        }
    }

    public final void b() {
        jb1 jb1Var;
        n27 n27Var = (n27) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.j;
        p27.b();
        if (!this.c && !this.d) {
            w55 w55Var = (w55) weakReference.get();
            if (w55Var != null && w55Var.g == this && ((jb1Var = (jb1) this.k) == null || !jb1Var.isCancelled())) {
                this.c = true;
                w55Var.g = null;
                w55 w55Var2 = (w55) weakReference.get();
                if (w55Var2 != null) {
                    HashMap hashMap = w55Var2.b;
                    if (w55Var2.d == n27Var) {
                        Message obtainMessage = w55Var2.a.obtainMessage(263, n27Var);
                        obtainMessage.arg1 = i;
                        obtainMessage.sendToTarget();
                        f27 f27Var = w55Var2.e;
                        if (f27Var != null) {
                            f27Var.h(i);
                            w55Var2.e.d();
                        }
                        if (!hashMap.isEmpty()) {
                            for (f27 f27Var2 : hashMap.values()) {
                                f27Var2.h(i);
                                f27Var2.d();
                            }
                            hashMap.clear();
                        }
                        w55Var2.e = null;
                    }
                }
                w55 w55Var3 = (w55) weakReference.get();
                if (w55Var3 != null) {
                    n27 n27Var2 = (n27) this.g;
                    w55Var3.d = n27Var2;
                    w55Var3.e = (f27) this.e;
                    n27 n27Var3 = (n27) this.h;
                    t55 t55Var = w55Var3.a;
                    if (n27Var3 == null) {
                        Message obtainMessage2 = t55Var.obtainMessage(262, new h68(n27Var, n27Var2));
                        obtainMessage2.arg1 = i;
                        obtainMessage2.sendToTarget();
                    } else {
                        Message obtainMessage3 = t55Var.obtainMessage(264, new h68(n27Var3, n27Var2));
                        obtainMessage3.arg1 = i;
                        obtainMessage3.sendToTarget();
                    }
                    w55Var3.b.clear();
                    w55Var3.g();
                    w55Var3.l();
                    ArrayList arrayList = (ArrayList) this.i;
                    if (arrayList != null) {
                        w55Var3.d.n(arrayList);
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
        gf9 gf9Var;
        jg9 jg9Var;
        long j;
        HashMap hashMap = (HashMap) this.k;
        SparseArray sparseArray = (SparseArray) this.j;
        ob6 ob6Var = (ob6) this.f;
        eg9 eg9Var = (eg9) this.e;
        if (!eg9Var.W1) {
            if (eg9Var.getItemAnimator() != null) {
                if (z2) {
                    og9 itemAnimator = eg9Var.getItemAnimator();
                    ef9 ef9Var = new ef9(this, i, i2, z);
                    if (!itemAnimator.k()) {
                        d(i, i2, z, false);
                    } else {
                        itemAnimator.b.add(ef9Var);
                        return;
                    }
                } else if (eg9Var.getItemAnimator().k()) {
                    return;
                }
            }
            if (this.b == -1) {
                ob6Var.h1(i, i2, z);
                return;
            }
            int childCount = eg9Var.getChildCount();
            if (childCount != 0 && eg9Var.getVisibility() == 0 && mj7.e1().getBoolean("view_animations", true)) {
                if (this.b == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                eg9Var.setScrollEnabled(false);
                ArrayList arrayList = new ArrayList();
                sparseArray.clear();
                jg9 adapter = eg9Var.getAdapter();
                hashMap.clear();
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = eg9Var.getChildAt(i3);
                    arrayList.add(childAt);
                    ob6Var.getClass();
                    sparseArray.put(qg9.G(childAt), childAt);
                    if (adapter != null && (adapter.b || this.c)) {
                        if (this.c) {
                            int b = ((rg9) childAt.getLayoutParams()).a.b();
                            if (b < 0) {
                                jg9Var = adapter;
                                i3++;
                                adapter = jg9Var;
                            } else {
                                jg9Var = adapter;
                                j = adapter.c(b);
                            }
                        } else {
                            jg9Var = adapter;
                            j = ((rg9) childAt.getLayoutParams()).a.e;
                        }
                        hashMap.put(Long.valueOf(j), childAt);
                    } else {
                        jg9Var = adapter;
                    }
                    if (childAt instanceof zq5) {
                        ((zq5) childAt).b(true, true);
                    }
                    i3++;
                    adapter = jg9Var;
                }
                jg9 jg9Var2 = adapter;
                eg9Var.H0();
                eg9Var.t0();
                la laVar = eg9Var.d;
                laVar.l((ArrayList) laVar.d);
                laVar.l((ArrayList) laVar.e);
                laVar.b = 0;
                yj2 yj2Var = eg9Var.b;
                jg9 jg9Var3 = eg9Var.x;
                yj2Var.e(jg9Var3, jg9Var3);
                eg9Var.v0.f = true;
                eg9Var.e.f0();
                yj2Var.m();
                if (jg9Var2 instanceof gf9) {
                    gf9Var = (gf9) jg9Var2;
                } else {
                    gf9Var = null;
                }
                gf9 gf9Var2 = gf9Var;
                ob6Var.h1(i, i2, z);
                if (jg9Var2 != null) {
                    jg9Var2.f();
                }
                eg9Var.H0();
                eg9Var.setVerticalScrollBarEnabled(false);
                u8f u8fVar = (u8f) this.i;
                if (u8fVar != null) {
                    u8fVar.c();
                }
                eg9Var.W1 = true;
                if (gf9Var2 != null) {
                    gf9Var2.c = true;
                    gf9Var2.d = false;
                    gf9Var2.e.clear();
                    gf9Var2.f.clear();
                }
                eg9Var.addOnLayoutChangeListener(new ff9(this, jg9Var2, arrayList, z3, gf9Var2));
                return;
            }
            ob6Var.h1(i, i2, z);
        }
    }

    public void e(int i) {
        this.b = i;
    }

    public l27(eg9 eg9Var, ob6 ob6Var) {
        this.a = (byte) 1;
        this.j = new SparseArray();
        this.k = new HashMap();
        this.e = eg9Var;
        this.f = ob6Var;
    }
}
