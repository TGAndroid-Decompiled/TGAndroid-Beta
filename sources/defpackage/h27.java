package defpackage;

import android.animation.ValueAnimator;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public class h27 {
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

    public h27(t55 t55Var, j27 j27Var, b27 b27Var, int i, j27 j27Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.k = null;
        this.c = false;
        this.d = false;
        this.j = new WeakReference(t55Var);
        this.g = j27Var;
        this.e = b27Var;
        this.b = i;
        this.f = t55Var.d;
        this.h = j27Var2;
        this.i = arrayList != null ? new ArrayList(arrayList) : null;
        t55Var.a.postDelayed(new g27(this, (byte) 1), 15000L);
    }

    public final void a() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                b27 b27Var = (b27) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (b27Var != null) {
                        b27Var.h(0);
                        b27Var.d();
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
                ag9 ag9Var = (ag9) obj;
                ag9Var.setVerticalScrollBarEnabled(true);
                ag9Var.W1 = false;
                fg9 adapter = ag9Var.getAdapter();
                if (adapter instanceof cf9) {
                    ((cf9) adapter).E();
                }
                this.g = null;
                int childCount = ag9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = ag9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof wq5) {
                        ((wq5) childAt).b(false, false);
                    }
                }
                return;
        }
    }

    public final void b() {
        jb1 jb1Var;
        j27 j27Var = (j27) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.j;
        l27.b();
        if (!this.c && !this.d) {
            t55 t55Var = (t55) weakReference.get();
            if (t55Var != null && t55Var.g == this && ((jb1Var = (jb1) this.k) == null || !jb1Var.isCancelled())) {
                this.c = true;
                t55Var.g = null;
                t55 t55Var2 = (t55) weakReference.get();
                if (t55Var2 != null) {
                    HashMap hashMap = t55Var2.b;
                    if (t55Var2.d == j27Var) {
                        Message obtainMessage = t55Var2.a.obtainMessage(263, j27Var);
                        obtainMessage.arg1 = i;
                        obtainMessage.sendToTarget();
                        b27 b27Var = t55Var2.e;
                        if (b27Var != null) {
                            b27Var.h(i);
                            t55Var2.e.d();
                        }
                        if (!hashMap.isEmpty()) {
                            for (b27 b27Var2 : hashMap.values()) {
                                b27Var2.h(i);
                                b27Var2.d();
                            }
                            hashMap.clear();
                        }
                        t55Var2.e = null;
                    }
                }
                t55 t55Var3 = (t55) weakReference.get();
                if (t55Var3 != null) {
                    j27 j27Var2 = (j27) this.g;
                    t55Var3.d = j27Var2;
                    t55Var3.e = (b27) this.e;
                    j27 j27Var3 = (j27) this.h;
                    q55 q55Var = t55Var3.a;
                    if (j27Var3 == null) {
                        Message obtainMessage2 = q55Var.obtainMessage(262, new d68(j27Var, j27Var2));
                        obtainMessage2.arg1 = i;
                        obtainMessage2.sendToTarget();
                    } else {
                        Message obtainMessage3 = q55Var.obtainMessage(264, new d68(j27Var3, j27Var2));
                        obtainMessage3.arg1 = i;
                        obtainMessage3.sendToTarget();
                    }
                    t55Var3.b.clear();
                    t55Var3.g();
                    t55Var3.l();
                    ArrayList arrayList = (ArrayList) this.i;
                    if (arrayList != null) {
                        t55Var3.d.n(arrayList);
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
        cf9 cf9Var;
        fg9 fg9Var;
        long j;
        HashMap hashMap = (HashMap) this.k;
        SparseArray sparseArray = (SparseArray) this.j;
        lb6 lb6Var = (lb6) this.f;
        ag9 ag9Var = (ag9) this.e;
        if (!ag9Var.W1) {
            if (ag9Var.getItemAnimator() != null) {
                if (z2) {
                    kg9 itemAnimator = ag9Var.getItemAnimator();
                    af9 af9Var = new af9(this, i, i2, z);
                    if (!itemAnimator.k()) {
                        d(i, i2, z, false);
                    } else {
                        itemAnimator.b.add(af9Var);
                        return;
                    }
                } else if (ag9Var.getItemAnimator().k()) {
                    return;
                }
            }
            if (this.b == -1) {
                lb6Var.h1(i, i2, z);
                return;
            }
            int childCount = ag9Var.getChildCount();
            if (childCount != 0 && ag9Var.getVisibility() == 0 && ij7.e1().getBoolean("view_animations", true)) {
                if (this.b == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ag9Var.setScrollEnabled(false);
                ArrayList arrayList = new ArrayList();
                sparseArray.clear();
                fg9 adapter = ag9Var.getAdapter();
                hashMap.clear();
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = ag9Var.getChildAt(i3);
                    arrayList.add(childAt);
                    lb6Var.getClass();
                    sparseArray.put(mg9.G(childAt), childAt);
                    if (adapter != null && (adapter.b || this.c)) {
                        if (this.c) {
                            int b = ((ng9) childAt.getLayoutParams()).a.b();
                            if (b < 0) {
                                fg9Var = adapter;
                                i3++;
                                adapter = fg9Var;
                            } else {
                                fg9Var = adapter;
                                j = adapter.c(b);
                            }
                        } else {
                            fg9Var = adapter;
                            j = ((ng9) childAt.getLayoutParams()).a.e;
                        }
                        hashMap.put(Long.valueOf(j), childAt);
                    } else {
                        fg9Var = adapter;
                    }
                    if (childAt instanceof wq5) {
                        ((wq5) childAt).b(true, true);
                    }
                    i3++;
                    adapter = fg9Var;
                }
                fg9 fg9Var2 = adapter;
                ag9Var.H0();
                ag9Var.t0();
                la laVar = ag9Var.d;
                laVar.l((ArrayList) laVar.d);
                laVar.l((ArrayList) laVar.e);
                laVar.b = 0;
                yj2 yj2Var = ag9Var.b;
                fg9 fg9Var3 = ag9Var.x;
                yj2Var.e(fg9Var3, fg9Var3);
                ag9Var.v0.f = true;
                ag9Var.e.f0();
                yj2Var.m();
                if (fg9Var2 instanceof cf9) {
                    cf9Var = (cf9) fg9Var2;
                } else {
                    cf9Var = null;
                }
                cf9 cf9Var2 = cf9Var;
                lb6Var.h1(i, i2, z);
                if (fg9Var2 != null) {
                    fg9Var2.f();
                }
                ag9Var.H0();
                ag9Var.setVerticalScrollBarEnabled(false);
                i8f i8fVar = (i8f) this.i;
                if (i8fVar != null) {
                    i8fVar.c();
                }
                ag9Var.W1 = true;
                if (cf9Var2 != null) {
                    cf9Var2.c = true;
                    cf9Var2.d = false;
                    cf9Var2.e.clear();
                    cf9Var2.f.clear();
                }
                ag9Var.addOnLayoutChangeListener(new bf9(this, fg9Var2, arrayList, z3, cf9Var2));
                return;
            }
            lb6Var.h1(i, i2, z);
        }
    }

    public void e(int i) {
        this.b = i;
    }

    public h27(ag9 ag9Var, lb6 lb6Var) {
        this.a = (byte) 1;
        this.j = new SparseArray();
        this.k = new HashMap();
        this.e = ag9Var;
        this.f = lb6Var;
    }
}
