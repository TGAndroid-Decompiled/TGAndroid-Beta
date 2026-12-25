package defpackage;

import android.animation.ValueAnimator;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public class c97 {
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

    public c97(sb5 sb5Var, e97 e97Var, v87 v87Var, int i, e97 e97Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.k = null;
        this.c = false;
        this.d = false;
        this.j = new WeakReference(sb5Var);
        this.g = e97Var;
        this.e = v87Var;
        this.b = i;
        this.f = sb5Var.d;
        this.h = e97Var2;
        this.i = arrayList != null ? new ArrayList(arrayList) : null;
        sb5Var.a.postDelayed(new b97(this, (byte) 1), 15000L);
    }

    public final void a() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                v87 v87Var = (v87) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (v87Var != null) {
                        v87Var.h(0);
                        v87Var.d();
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
                un9 un9Var = (un9) obj;
                un9Var.setVerticalScrollBarEnabled(true);
                un9Var.Z1 = false;
                zn9 adapter = un9Var.getAdapter();
                if (adapter instanceof xm9) {
                    ((xm9) adapter).E();
                }
                this.g = null;
                int childCount = un9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = un9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof ww5) {
                        ((ww5) childAt).b(false, false);
                    }
                }
                return;
        }
    }

    public final void b() {
        xc1 xc1Var;
        e97 e97Var = (e97) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.j;
        g97.b();
        if (!this.c && !this.d) {
            sb5 sb5Var = (sb5) weakReference.get();
            if (sb5Var != null && sb5Var.g == this && ((xc1Var = (xc1) this.k) == null || !xc1Var.isCancelled())) {
                this.c = true;
                sb5Var.g = null;
                sb5 sb5Var2 = (sb5) weakReference.get();
                if (sb5Var2 != null) {
                    HashMap hashMap = sb5Var2.b;
                    if (sb5Var2.d == e97Var) {
                        Message obtainMessage = sb5Var2.a.obtainMessage(263, e97Var);
                        obtainMessage.arg1 = i;
                        obtainMessage.sendToTarget();
                        v87 v87Var = sb5Var2.e;
                        if (v87Var != null) {
                            v87Var.h(i);
                            sb5Var2.e.d();
                        }
                        if (!hashMap.isEmpty()) {
                            for (v87 v87Var2 : hashMap.values()) {
                                v87Var2.h(i);
                                v87Var2.d();
                            }
                            hashMap.clear();
                        }
                        sb5Var2.e = null;
                    }
                }
                sb5 sb5Var3 = (sb5) weakReference.get();
                if (sb5Var3 != null) {
                    e97 e97Var2 = (e97) this.g;
                    sb5Var3.d = e97Var2;
                    sb5Var3.e = (v87) this.e;
                    e97 e97Var3 = (e97) this.h;
                    pb5 pb5Var = sb5Var3.a;
                    if (e97Var3 == null) {
                        Message obtainMessage2 = pb5Var.obtainMessage(262, new md8(e97Var, e97Var2));
                        obtainMessage2.arg1 = i;
                        obtainMessage2.sendToTarget();
                    } else {
                        Message obtainMessage3 = pb5Var.obtainMessage(264, new md8(e97Var3, e97Var2));
                        obtainMessage3.arg1 = i;
                        obtainMessage3.sendToTarget();
                    }
                    sb5Var3.b.clear();
                    sb5Var3.g();
                    sb5Var3.l();
                    ArrayList arrayList = (ArrayList) this.i;
                    if (arrayList != null) {
                        sb5Var3.d.n(arrayList);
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
        xm9 xm9Var;
        zn9 zn9Var;
        long j;
        HashMap hashMap = (HashMap) this.k;
        SparseArray sparseArray = (SparseArray) this.j;
        bi6 bi6Var = (bi6) this.f;
        un9 un9Var = (un9) this.e;
        if (!un9Var.Z1) {
            if (un9Var.getItemAnimator() != null) {
                if (z2) {
                    eo9 itemAnimator = un9Var.getItemAnimator();
                    vm9 vm9Var = new vm9(this, i, i2, z);
                    if (!itemAnimator.k()) {
                        d(i, i2, z, false);
                    } else {
                        itemAnimator.b.add(vm9Var);
                        return;
                    }
                } else if (un9Var.getItemAnimator().k()) {
                    return;
                }
            }
            if (this.b == -1) {
                bi6Var.h1(i, i2, z);
                return;
            }
            int childCount = un9Var.getChildCount();
            if (childCount != 0 && un9Var.getVisibility() == 0 && cq7.g1().getBoolean("view_animations", true)) {
                if (this.b == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                un9Var.setScrollEnabled(false);
                ArrayList arrayList = new ArrayList();
                sparseArray.clear();
                zn9 adapter = un9Var.getAdapter();
                hashMap.clear();
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = un9Var.getChildAt(i3);
                    arrayList.add(childAt);
                    bi6Var.getClass();
                    sparseArray.put(go9.G(childAt), childAt);
                    if (adapter != null && (adapter.b || this.c)) {
                        if (this.c) {
                            int b = ((ho9) childAt.getLayoutParams()).a.b();
                            if (b < 0) {
                                zn9Var = adapter;
                                i3++;
                                adapter = zn9Var;
                            } else {
                                zn9Var = adapter;
                                j = adapter.c(b);
                            }
                        } else {
                            zn9Var = adapter;
                            j = ((ho9) childAt.getLayoutParams()).a.e;
                        }
                        hashMap.put(Long.valueOf(j), childAt);
                    } else {
                        zn9Var = adapter;
                    }
                    if (childAt instanceof ww5) {
                        ((ww5) childAt).b(true, true);
                    }
                    i3++;
                    adapter = zn9Var;
                }
                zn9 zn9Var2 = adapter;
                un9Var.I0();
                un9Var.u0();
                la laVar = un9Var.d;
                laVar.l((ArrayList) laVar.d);
                laVar.l((ArrayList) laVar.e);
                laVar.b = 0;
                cm2 cm2Var = un9Var.b;
                zn9 zn9Var3 = un9Var.x;
                cm2Var.e(zn9Var3, zn9Var3);
                un9Var.y0.f = true;
                un9Var.e.m0();
                cm2Var.m();
                if (zn9Var2 instanceof xm9) {
                    xm9Var = (xm9) zn9Var2;
                } else {
                    xm9Var = null;
                }
                xm9 xm9Var2 = xm9Var;
                bi6Var.h1(i, i2, z);
                if (zn9Var2 != null) {
                    zn9Var2.f();
                }
                un9Var.I0();
                un9Var.setVerticalScrollBarEnabled(false);
                tkf tkfVar = (tkf) this.i;
                if (tkfVar != null) {
                    tkfVar.c();
                }
                un9Var.Z1 = true;
                if (xm9Var2 != null) {
                    xm9Var2.c = true;
                    xm9Var2.d = false;
                    xm9Var2.e.clear();
                    xm9Var2.f.clear();
                }
                un9Var.addOnLayoutChangeListener(new wm9(this, zn9Var2, arrayList, z3, xm9Var2));
                return;
            }
            bi6Var.h1(i, i2, z);
        }
    }

    public void e(int i) {
        this.b = i;
    }

    public c97(un9 un9Var, bi6 bi6Var) {
        this.a = (byte) 1;
        this.j = new SparseArray();
        this.k = new HashMap();
        this.e = un9Var;
        this.f = bi6Var;
    }
}
