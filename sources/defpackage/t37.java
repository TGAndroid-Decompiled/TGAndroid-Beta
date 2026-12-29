package defpackage;

import android.animation.ValueAnimator;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public class t37 {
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

    public t37(n75 n75Var, v37 v37Var, m37 m37Var, int i, v37 v37Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.k = null;
        this.c = false;
        this.d = false;
        this.j = new WeakReference(n75Var);
        this.g = v37Var;
        this.e = m37Var;
        this.b = i;
        this.f = n75Var.d;
        this.h = v37Var2;
        this.i = arrayList != null ? new ArrayList(arrayList) : null;
        n75Var.a.postDelayed(new s37(this, (byte) 1), 15000L);
    }

    public final void a() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                m37 m37Var = (m37) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (m37Var != null) {
                        m37Var.h(0);
                        m37Var.d();
                        return;
                    }
                    return;
                }
                return;
            default:
                ch9 ch9Var = (ch9) obj;
                ValueAnimator valueAnimator = (ValueAnimator) this.g;
                if (valueAnimator == null) {
                    if (!ch9Var.Z1) {
                        return;
                    }
                } else {
                    valueAnimator.cancel();
                }
                ch9Var.setVerticalScrollBarEnabled(true);
                ch9Var.Z1 = false;
                gh9 adapter = ch9Var.getAdapter();
                if (adapter instanceof fg9) {
                    ((fg9) adapter).E();
                }
                this.g = null;
                int childCount = ch9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = ch9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof er5) {
                        ((er5) childAt).b(false, false);
                    }
                }
                return;
        }
    }

    public final void b() {
        mb1 mb1Var;
        v37 v37Var = (v37) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.j;
        x37.b();
        if (!this.c && !this.d) {
            n75 n75Var = (n75) weakReference.get();
            if (n75Var != null && n75Var.g == this && ((mb1Var = (mb1) this.k) == null || !mb1Var.isCancelled())) {
                this.c = true;
                n75Var.g = null;
                n75 n75Var2 = (n75) weakReference.get();
                if (n75Var2 != null) {
                    HashMap hashMap = n75Var2.b;
                    if (n75Var2.d == v37Var) {
                        Message obtainMessage = n75Var2.a.obtainMessage(263, v37Var);
                        obtainMessage.arg1 = i;
                        obtainMessage.sendToTarget();
                        m37 m37Var = n75Var2.e;
                        if (m37Var != null) {
                            m37Var.h(i);
                            n75Var2.e.d();
                        }
                        if (!hashMap.isEmpty()) {
                            for (m37 m37Var2 : hashMap.values()) {
                                m37Var2.h(i);
                                m37Var2.d();
                            }
                            hashMap.clear();
                        }
                        n75Var2.e = null;
                    }
                }
                n75 n75Var3 = (n75) weakReference.get();
                if (n75Var3 != null) {
                    v37 v37Var2 = (v37) this.g;
                    n75Var3.d = v37Var2;
                    n75Var3.e = (m37) this.e;
                    v37 v37Var3 = (v37) this.h;
                    k75 k75Var = n75Var3.a;
                    if (v37Var3 == null) {
                        Message obtainMessage2 = k75Var.obtainMessage(262, new f88(v37Var, v37Var2));
                        obtainMessage2.arg1 = i;
                        obtainMessage2.sendToTarget();
                    } else {
                        Message obtainMessage3 = k75Var.obtainMessage(264, new f88(v37Var3, v37Var2));
                        obtainMessage3.arg1 = i;
                        obtainMessage3.sendToTarget();
                    }
                    n75Var3.b.clear();
                    n75Var3.g();
                    n75Var3.l();
                    ArrayList arrayList = (ArrayList) this.i;
                    if (arrayList != null) {
                        n75Var3.d.n(arrayList);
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
        fg9 fg9Var;
        gh9 gh9Var;
        long j;
        HashMap hashMap = (HashMap) this.k;
        SparseArray sparseArray = (SparseArray) this.j;
        xb6 xb6Var = (xb6) this.f;
        ch9 ch9Var = (ch9) this.e;
        if (!ch9Var.Z1) {
            if (ch9Var.getItemAnimator() != null) {
                if (z2) {
                    lh9 itemAnimator = ch9Var.getItemAnimator();
                    dg9 dg9Var = new dg9(this, i, i2, z);
                    if (!itemAnimator.k()) {
                        d(i, i2, z, false);
                    } else {
                        itemAnimator.b.add(dg9Var);
                        return;
                    }
                } else if (ch9Var.getItemAnimator().k()) {
                    return;
                }
            }
            if (this.b == -1) {
                xb6Var.h1(i, i2, z);
                return;
            }
            int childCount = ch9Var.getChildCount();
            if (childCount != 0 && ch9Var.getVisibility() == 0 && mk7.g1().getBoolean("view_animations", true)) {
                if (this.b == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ch9Var.setScrollEnabled(false);
                ArrayList arrayList = new ArrayList();
                sparseArray.clear();
                gh9 adapter = ch9Var.getAdapter();
                hashMap.clear();
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = ch9Var.getChildAt(i3);
                    arrayList.add(childAt);
                    xb6Var.getClass();
                    sparseArray.put(nh9.G(childAt), childAt);
                    if (adapter != null && (adapter.b || this.c)) {
                        if (this.c) {
                            int b = ((oh9) childAt.getLayoutParams()).a.b();
                            if (b < 0) {
                                gh9Var = adapter;
                                i3++;
                                adapter = gh9Var;
                            } else {
                                gh9Var = adapter;
                                j = adapter.c(b);
                            }
                        } else {
                            gh9Var = adapter;
                            j = ((oh9) childAt.getLayoutParams()).a.e;
                        }
                        hashMap.put(Long.valueOf(j), childAt);
                    } else {
                        gh9Var = adapter;
                    }
                    if (childAt instanceof er5) {
                        ((er5) childAt).b(true, true);
                    }
                    i3++;
                    adapter = gh9Var;
                }
                gh9 gh9Var2 = adapter;
                ch9Var.I0();
                ch9Var.u0();
                ja jaVar = ch9Var.d;
                jaVar.l((ArrayList) jaVar.d);
                jaVar.l((ArrayList) jaVar.e);
                jaVar.b = 0;
                jj2 jj2Var = ch9Var.b;
                gh9 gh9Var3 = ch9Var.x;
                jj2Var.e(gh9Var3, gh9Var3);
                ch9Var.y0.f = true;
                ch9Var.e.c0();
                jj2Var.m();
                if (gh9Var2 instanceof fg9) {
                    fg9Var = (fg9) gh9Var2;
                } else {
                    fg9Var = null;
                }
                fg9 fg9Var2 = fg9Var;
                xb6Var.h1(i, i2, z);
                if (gh9Var2 != null) {
                    gh9Var2.f();
                }
                ch9Var.I0();
                ch9Var.setVerticalScrollBarEnabled(false);
                rzh rzhVar = (rzh) this.i;
                if (rzhVar != null) {
                    rzhVar.c();
                }
                ch9Var.Z1 = true;
                if (fg9Var2 != null) {
                    fg9Var2.c = true;
                    fg9Var2.d = false;
                    fg9Var2.e.clear();
                    fg9Var2.f.clear();
                }
                ch9Var.addOnLayoutChangeListener(new eg9(this, gh9Var2, arrayList, z3, fg9Var2));
                return;
            }
            xb6Var.h1(i, i2, z);
        }
    }

    public void e(int i) {
        this.b = i;
    }

    public t37(ch9 ch9Var, xb6 xb6Var) {
        this.a = (byte) 1;
        this.j = new SparseArray();
        this.k = new HashMap();
        this.e = ch9Var;
        this.f = xb6Var;
    }
}
