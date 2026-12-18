package defpackage;

import android.animation.ValueAnimator;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public class f87 {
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

    public f87(la5 la5Var, h87 h87Var, z77 z77Var, int i, h87 h87Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.k = null;
        this.c = false;
        this.d = false;
        this.j = new WeakReference(la5Var);
        this.g = h87Var;
        this.e = z77Var;
        this.b = i;
        this.f = la5Var.d;
        this.h = h87Var2;
        this.i = arrayList != null ? new ArrayList(arrayList) : null;
        la5Var.a.postDelayed(new e87(this, (byte) 1), 15000L);
    }

    public final void a() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                z77 z77Var = (z77) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (z77Var != null) {
                        z77Var.h(0);
                        z77Var.d();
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
                bn9 bn9Var = (bn9) obj;
                bn9Var.setVerticalScrollBarEnabled(true);
                bn9Var.Z1 = false;
                gn9 adapter = bn9Var.getAdapter();
                if (adapter instanceof dm9) {
                    ((dm9) adapter).E();
                }
                this.g = null;
                int childCount = bn9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = bn9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof tv5) {
                        ((tv5) childAt).b(false, false);
                    }
                }
                return;
        }
    }

    public final void b() {
        ac1 ac1Var;
        h87 h87Var = (h87) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.j;
        j87.b();
        if (!this.c && !this.d) {
            la5 la5Var = (la5) weakReference.get();
            if (la5Var != null && la5Var.g == this && ((ac1Var = (ac1) this.k) == null || !ac1Var.isCancelled())) {
                this.c = true;
                la5Var.g = null;
                la5 la5Var2 = (la5) weakReference.get();
                if (la5Var2 != null) {
                    HashMap hashMap = la5Var2.b;
                    if (la5Var2.d == h87Var) {
                        Message obtainMessage = la5Var2.a.obtainMessage(263, h87Var);
                        obtainMessage.arg1 = i;
                        obtainMessage.sendToTarget();
                        z77 z77Var = la5Var2.e;
                        if (z77Var != null) {
                            z77Var.h(i);
                            la5Var2.e.d();
                        }
                        if (!hashMap.isEmpty()) {
                            for (z77 z77Var2 : hashMap.values()) {
                                z77Var2.h(i);
                                z77Var2.d();
                            }
                            hashMap.clear();
                        }
                        la5Var2.e = null;
                    }
                }
                la5 la5Var3 = (la5) weakReference.get();
                if (la5Var3 != null) {
                    h87 h87Var2 = (h87) this.g;
                    la5Var3.d = h87Var2;
                    la5Var3.e = (z77) this.e;
                    h87 h87Var3 = (h87) this.h;
                    ia5 ia5Var = la5Var3.a;
                    if (h87Var3 == null) {
                        Message obtainMessage2 = ia5Var.obtainMessage(262, new xc8(h87Var, h87Var2));
                        obtainMessage2.arg1 = i;
                        obtainMessage2.sendToTarget();
                    } else {
                        Message obtainMessage3 = ia5Var.obtainMessage(264, new xc8(h87Var3, h87Var2));
                        obtainMessage3.arg1 = i;
                        obtainMessage3.sendToTarget();
                    }
                    la5Var3.b.clear();
                    la5Var3.g();
                    la5Var3.l();
                    ArrayList arrayList = (ArrayList) this.i;
                    if (arrayList != null) {
                        la5Var3.d.n(arrayList);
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
        dm9 dm9Var;
        gn9 gn9Var;
        long j;
        HashMap hashMap = (HashMap) this.k;
        SparseArray sparseArray = (SparseArray) this.j;
        ug6 ug6Var = (ug6) this.f;
        bn9 bn9Var = (bn9) this.e;
        if (!bn9Var.Z1) {
            if (bn9Var.getItemAnimator() != null) {
                if (z2) {
                    ln9 itemAnimator = bn9Var.getItemAnimator();
                    bm9 bm9Var = new bm9(this, i, i2, z);
                    if (!itemAnimator.k()) {
                        d(i, i2, z, false);
                    } else {
                        itemAnimator.b.add(bm9Var);
                        return;
                    }
                } else if (bn9Var.getItemAnimator().k()) {
                    return;
                }
            }
            if (this.b == -1) {
                ug6Var.h1(i, i2, z);
                return;
            }
            int childCount = bn9Var.getChildCount();
            if (childCount != 0 && bn9Var.getVisibility() == 0 && ep7.e1().getBoolean("view_animations", true)) {
                if (this.b == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                bn9Var.setScrollEnabled(false);
                ArrayList arrayList = new ArrayList();
                sparseArray.clear();
                gn9 adapter = bn9Var.getAdapter();
                hashMap.clear();
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = bn9Var.getChildAt(i3);
                    arrayList.add(childAt);
                    ug6Var.getClass();
                    sparseArray.put(nn9.G(childAt), childAt);
                    if (adapter != null && (adapter.b || this.c)) {
                        if (this.c) {
                            int b = ((on9) childAt.getLayoutParams()).a.b();
                            if (b < 0) {
                                gn9Var = adapter;
                                i3++;
                                adapter = gn9Var;
                            } else {
                                gn9Var = adapter;
                                j = adapter.c(b);
                            }
                        } else {
                            gn9Var = adapter;
                            j = ((on9) childAt.getLayoutParams()).a.e;
                        }
                        hashMap.put(Long.valueOf(j), childAt);
                    } else {
                        gn9Var = adapter;
                    }
                    if (childAt instanceof tv5) {
                        ((tv5) childAt).b(true, true);
                    }
                    i3++;
                    adapter = gn9Var;
                }
                gn9 gn9Var2 = adapter;
                bn9Var.I0();
                bn9Var.u0();
                la laVar = bn9Var.d;
                laVar.l((ArrayList) laVar.d);
                laVar.l((ArrayList) laVar.e);
                laVar.b = 0;
                bl2 bl2Var = bn9Var.b;
                gn9 gn9Var3 = bn9Var.x;
                bl2Var.e(gn9Var3, gn9Var3);
                bn9Var.y0.f = true;
                bn9Var.e.j0();
                bl2Var.m();
                if (gn9Var2 instanceof dm9) {
                    dm9Var = (dm9) gn9Var2;
                } else {
                    dm9Var = null;
                }
                dm9 dm9Var2 = dm9Var;
                ug6Var.h1(i, i2, z);
                if (gn9Var2 != null) {
                    gn9Var2.f();
                }
                bn9Var.I0();
                bn9Var.setVerticalScrollBarEnabled(false);
                ojf ojfVar = (ojf) this.i;
                if (ojfVar != null) {
                    ojfVar.c();
                }
                bn9Var.Z1 = true;
                if (dm9Var2 != null) {
                    dm9Var2.c = true;
                    dm9Var2.d = false;
                    dm9Var2.e.clear();
                    dm9Var2.f.clear();
                }
                bn9Var.addOnLayoutChangeListener(new cm9(this, gn9Var2, arrayList, z3, dm9Var2));
                return;
            }
            ug6Var.h1(i, i2, z);
        }
    }

    public void e(int i) {
        this.b = i;
    }

    public f87(bn9 bn9Var, ug6 ug6Var) {
        this.a = (byte) 1;
        this.j = new SparseArray();
        this.k = new HashMap();
        this.e = bn9Var;
        this.f = ug6Var;
    }
}
