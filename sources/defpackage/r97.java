package defpackage;

import android.animation.ValueAnimator;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public class r97 {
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

    public r97(vb5 vb5Var, t97 t97Var, k97 k97Var, int i, t97 t97Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.k = null;
        this.c = false;
        this.d = false;
        this.j = new WeakReference(vb5Var);
        this.g = t97Var;
        this.e = k97Var;
        this.b = i;
        this.f = vb5Var.d;
        this.h = t97Var2;
        this.i = arrayList != null ? new ArrayList(arrayList) : null;
        vb5Var.a.postDelayed(new q97(this, (byte) 1), 15000L);
    }

    public final void a() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                k97 k97Var = (k97) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (k97Var != null) {
                        k97Var.h(0);
                        k97Var.d();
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
                uo9 uo9Var = (uo9) obj;
                uo9Var.setVerticalScrollBarEnabled(true);
                uo9Var.Z1 = false;
                zo9 adapter = uo9Var.getAdapter();
                if (adapter instanceof xn9) {
                    ((xn9) adapter).E();
                }
                this.g = null;
                int childCount = uo9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = uo9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof ax5) {
                        ((ax5) childAt).b(false, false);
                    }
                }
                return;
        }
    }

    public final void b() {
        zc1 zc1Var;
        t97 t97Var = (t97) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.j;
        v97.b();
        if (!this.c && !this.d) {
            vb5 vb5Var = (vb5) weakReference.get();
            if (vb5Var != null && vb5Var.g == this && ((zc1Var = (zc1) this.k) == null || !zc1Var.isCancelled())) {
                this.c = true;
                vb5Var.g = null;
                vb5 vb5Var2 = (vb5) weakReference.get();
                if (vb5Var2 != null) {
                    HashMap hashMap = vb5Var2.b;
                    if (vb5Var2.d == t97Var) {
                        Message obtainMessage = vb5Var2.a.obtainMessage(263, t97Var);
                        obtainMessage.arg1 = i;
                        obtainMessage.sendToTarget();
                        k97 k97Var = vb5Var2.e;
                        if (k97Var != null) {
                            k97Var.h(i);
                            vb5Var2.e.d();
                        }
                        if (!hashMap.isEmpty()) {
                            for (k97 k97Var2 : hashMap.values()) {
                                k97Var2.h(i);
                                k97Var2.d();
                            }
                            hashMap.clear();
                        }
                        vb5Var2.e = null;
                    }
                }
                vb5 vb5Var3 = (vb5) weakReference.get();
                if (vb5Var3 != null) {
                    t97 t97Var2 = (t97) this.g;
                    vb5Var3.d = t97Var2;
                    vb5Var3.e = (k97) this.e;
                    t97 t97Var3 = (t97) this.h;
                    sb5 sb5Var = vb5Var3.a;
                    if (t97Var3 == null) {
                        Message obtainMessage2 = sb5Var.obtainMessage(262, new me8(t97Var, t97Var2));
                        obtainMessage2.arg1 = i;
                        obtainMessage2.sendToTarget();
                    } else {
                        Message obtainMessage3 = sb5Var.obtainMessage(264, new me8(t97Var3, t97Var2));
                        obtainMessage3.arg1 = i;
                        obtainMessage3.sendToTarget();
                    }
                    vb5Var3.b.clear();
                    vb5Var3.g();
                    vb5Var3.l();
                    ArrayList arrayList = (ArrayList) this.i;
                    if (arrayList != null) {
                        vb5Var3.d.n(arrayList);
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
        xn9 xn9Var;
        zo9 zo9Var;
        long j;
        HashMap hashMap = (HashMap) this.k;
        SparseArray sparseArray = (SparseArray) this.j;
        di6 di6Var = (di6) this.f;
        uo9 uo9Var = (uo9) this.e;
        if (!uo9Var.Z1) {
            if (uo9Var.getItemAnimator() != null) {
                if (z2) {
                    ep9 itemAnimator = uo9Var.getItemAnimator();
                    vn9 vn9Var = new vn9(this, i, i2, z);
                    if (!itemAnimator.k()) {
                        d(i, i2, z, false);
                    } else {
                        itemAnimator.b.add(vn9Var);
                        return;
                    }
                } else if (uo9Var.getItemAnimator().k()) {
                    return;
                }
            }
            if (this.b == -1) {
                di6Var.h1(i, i2, z);
                return;
            }
            int childCount = uo9Var.getChildCount();
            if (childCount != 0 && uo9Var.getVisibility() == 0 && pq7.f1().getBoolean("view_animations", true)) {
                if (this.b == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                uo9Var.setScrollEnabled(false);
                ArrayList arrayList = new ArrayList();
                sparseArray.clear();
                zo9 adapter = uo9Var.getAdapter();
                hashMap.clear();
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = uo9Var.getChildAt(i3);
                    arrayList.add(childAt);
                    di6Var.getClass();
                    sparseArray.put(gp9.G(childAt), childAt);
                    if (adapter != null && (adapter.b || this.c)) {
                        if (this.c) {
                            int b = ((hp9) childAt.getLayoutParams()).a.b();
                            if (b < 0) {
                                zo9Var = adapter;
                                i3++;
                                adapter = zo9Var;
                            } else {
                                zo9Var = adapter;
                                j = adapter.c(b);
                            }
                        } else {
                            zo9Var = adapter;
                            j = ((hp9) childAt.getLayoutParams()).a.e;
                        }
                        hashMap.put(Long.valueOf(j), childAt);
                    } else {
                        zo9Var = adapter;
                    }
                    if (childAt instanceof ax5) {
                        ((ax5) childAt).b(true, true);
                    }
                    i3++;
                    adapter = zo9Var;
                }
                zo9 zo9Var2 = adapter;
                uo9Var.I0();
                uo9Var.u0();
                la laVar = uo9Var.d;
                laVar.l((ArrayList) laVar.d);
                laVar.l((ArrayList) laVar.e);
                laVar.b = 0;
                em2 em2Var = uo9Var.b;
                zo9 zo9Var3 = uo9Var.x;
                em2Var.e(zo9Var3, zo9Var3);
                uo9Var.y0.f = true;
                uo9Var.e.m0();
                em2Var.m();
                if (zo9Var2 instanceof xn9) {
                    xn9Var = (xn9) zo9Var2;
                } else {
                    xn9Var = null;
                }
                xn9 xn9Var2 = xn9Var;
                di6Var.h1(i, i2, z);
                if (zo9Var2 != null) {
                    zo9Var2.f();
                }
                uo9Var.I0();
                uo9Var.setVerticalScrollBarEnabled(false);
                bmf bmfVar = (bmf) this.i;
                if (bmfVar != null) {
                    bmfVar.c();
                }
                uo9Var.Z1 = true;
                if (xn9Var2 != null) {
                    xn9Var2.c = true;
                    xn9Var2.d = false;
                    xn9Var2.e.clear();
                    xn9Var2.f.clear();
                }
                uo9Var.addOnLayoutChangeListener(new wn9(this, zo9Var2, arrayList, z3, xn9Var2));
                return;
            }
            di6Var.h1(i, i2, z);
        }
    }

    public void e(int i) {
        this.b = i;
    }

    public r97(uo9 uo9Var, di6 di6Var) {
        this.a = (byte) 1;
        this.j = new SparseArray();
        this.k = new HashMap();
        this.e = uo9Var;
        this.f = di6Var;
    }
}
