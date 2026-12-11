package defpackage;

import android.animation.ValueAnimator;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public class n17 {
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

    public n17(e55 e55Var, p17 p17Var, h17 h17Var, int i, p17 p17Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.k = null;
        this.c = false;
        this.d = false;
        this.j = new WeakReference(e55Var);
        this.g = p17Var;
        this.e = h17Var;
        this.b = i;
        this.f = e55Var.d;
        this.h = p17Var2;
        this.i = arrayList != null ? new ArrayList(arrayList) : null;
        e55Var.a.postDelayed(new m17(this, (byte) 1), 15000L);
    }

    public final void a() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                h17 h17Var = (h17) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (h17Var != null) {
                        h17Var.h(0);
                        h17Var.d();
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
                ye9 ye9Var = (ye9) obj;
                ye9Var.setVerticalScrollBarEnabled(true);
                ye9Var.W1 = false;
                df9 adapter = ye9Var.getAdapter();
                if (adapter instanceof ae9) {
                    ((ae9) adapter).E();
                }
                this.g = null;
                int childCount = ye9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = ye9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof bq5) {
                        ((bq5) childAt).b(false, false);
                    }
                }
                return;
        }
    }

    public final void b() {
        gb1 gb1Var;
        p17 p17Var = (p17) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.j;
        r17.b();
        if (!this.c && !this.d) {
            e55 e55Var = (e55) weakReference.get();
            if (e55Var != null && e55Var.g == this && ((gb1Var = (gb1) this.k) == null || !gb1Var.isCancelled())) {
                this.c = true;
                e55Var.g = null;
                e55 e55Var2 = (e55) weakReference.get();
                if (e55Var2 != null) {
                    HashMap hashMap = e55Var2.b;
                    if (e55Var2.d == p17Var) {
                        Message obtainMessage = e55Var2.a.obtainMessage(263, p17Var);
                        obtainMessage.arg1 = i;
                        obtainMessage.sendToTarget();
                        h17 h17Var = e55Var2.e;
                        if (h17Var != null) {
                            h17Var.h(i);
                            e55Var2.e.d();
                        }
                        if (!hashMap.isEmpty()) {
                            for (h17 h17Var2 : hashMap.values()) {
                                h17Var2.h(i);
                                h17Var2.d();
                            }
                            hashMap.clear();
                        }
                        e55Var2.e = null;
                    }
                }
                e55 e55Var3 = (e55) weakReference.get();
                if (e55Var3 != null) {
                    p17 p17Var2 = (p17) this.g;
                    e55Var3.d = p17Var2;
                    e55Var3.e = (h17) this.e;
                    p17 p17Var3 = (p17) this.h;
                    b55 b55Var = e55Var3.a;
                    if (p17Var3 == null) {
                        Message obtainMessage2 = b55Var.obtainMessage(262, new c58(p17Var, p17Var2));
                        obtainMessage2.arg1 = i;
                        obtainMessage2.sendToTarget();
                    } else {
                        Message obtainMessage3 = b55Var.obtainMessage(264, new c58(p17Var3, p17Var2));
                        obtainMessage3.arg1 = i;
                        obtainMessage3.sendToTarget();
                    }
                    e55Var3.b.clear();
                    e55Var3.g();
                    e55Var3.l();
                    ArrayList arrayList = (ArrayList) this.i;
                    if (arrayList != null) {
                        e55Var3.d.n(arrayList);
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
        ae9 ae9Var;
        df9 df9Var;
        long j;
        HashMap hashMap = (HashMap) this.k;
        SparseArray sparseArray = (SparseArray) this.j;
        pa6 pa6Var = (pa6) this.f;
        ye9 ye9Var = (ye9) this.e;
        if (!ye9Var.W1) {
            if (ye9Var.getItemAnimator() != null) {
                if (z2) {
                    if9 itemAnimator = ye9Var.getItemAnimator();
                    yd9 yd9Var = new yd9(this, i, i2, z);
                    if (!itemAnimator.k()) {
                        d(i, i2, z, false);
                    } else {
                        itemAnimator.b.add(yd9Var);
                        return;
                    }
                } else if (ye9Var.getItemAnimator().k()) {
                    return;
                }
            }
            if (this.b == -1) {
                pa6Var.h1(i, i2, z);
                return;
            }
            int childCount = ye9Var.getChildCount();
            if (childCount != 0 && ye9Var.getVisibility() == 0 && li7.e1().getBoolean("view_animations", true)) {
                if (this.b == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ye9Var.setScrollEnabled(false);
                ArrayList arrayList = new ArrayList();
                sparseArray.clear();
                df9 adapter = ye9Var.getAdapter();
                hashMap.clear();
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = ye9Var.getChildAt(i3);
                    arrayList.add(childAt);
                    pa6Var.getClass();
                    sparseArray.put(kf9.G(childAt), childAt);
                    if (adapter != null && (adapter.b || this.c)) {
                        if (this.c) {
                            int b = ((lf9) childAt.getLayoutParams()).a.b();
                            if (b < 0) {
                                df9Var = adapter;
                                i3++;
                                adapter = df9Var;
                            } else {
                                df9Var = adapter;
                                j = adapter.c(b);
                            }
                        } else {
                            df9Var = adapter;
                            j = ((lf9) childAt.getLayoutParams()).a.e;
                        }
                        hashMap.put(Long.valueOf(j), childAt);
                    } else {
                        df9Var = adapter;
                    }
                    if (childAt instanceof bq5) {
                        ((bq5) childAt).b(true, true);
                    }
                    i3++;
                    adapter = df9Var;
                }
                df9 df9Var2 = adapter;
                ye9Var.G0();
                ye9Var.s0();
                ka kaVar = ye9Var.d;
                kaVar.l((ArrayList) kaVar.d);
                kaVar.l((ArrayList) kaVar.e);
                kaVar.b = 0;
                mj2 mj2Var = ye9Var.b;
                df9 df9Var3 = ye9Var.x;
                mj2Var.e(df9Var3, df9Var3);
                ye9Var.v0.f = true;
                ye9Var.e.g0();
                mj2Var.m();
                if (df9Var2 instanceof ae9) {
                    ae9Var = (ae9) df9Var2;
                } else {
                    ae9Var = null;
                }
                ae9 ae9Var2 = ae9Var;
                pa6Var.h1(i, i2, z);
                if (df9Var2 != null) {
                    df9Var2.f();
                }
                ye9Var.G0();
                ye9Var.setVerticalScrollBarEnabled(false);
                k6f k6fVar = (k6f) this.i;
                if (k6fVar != null) {
                    k6fVar.c();
                }
                ye9Var.W1 = true;
                if (ae9Var2 != null) {
                    ae9Var2.c = true;
                    ae9Var2.d = false;
                    ae9Var2.e.clear();
                    ae9Var2.f.clear();
                }
                ye9Var.addOnLayoutChangeListener(new zd9(this, df9Var2, arrayList, z3, ae9Var2));
                return;
            }
            pa6Var.h1(i, i2, z);
        }
    }

    public void e(int i) {
        this.b = i;
    }

    public n17(ye9 ye9Var, pa6 pa6Var) {
        this.a = (byte) 1;
        this.j = new SparseArray();
        this.k = new HashMap();
        this.e = ye9Var;
        this.f = pa6Var;
    }
}
