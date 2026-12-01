package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
public class kz6 implements s57 {
    public final byte a;
    public int b;
    public boolean c;
    public boolean d;
    public final Object e;
    public final Object f;
    public Object h;
    public Object n;
    public Object r;
    public final Object s;
    public Object w;

    public kz6(p25 p25Var, mz6 mz6Var, dz6 dz6Var, int i, mz6 mz6Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.w = null;
        this.c = false;
        this.d = false;
        this.s = new WeakReference(p25Var);
        this.h = mz6Var;
        this.e = dz6Var;
        this.b = i;
        this.f = p25Var.d;
        this.n = mz6Var2;
        this.r = arrayList != null ? new ArrayList(arrayList) : null;
        p25Var.a.postDelayed(new jz6(this, (byte) 1), 15000L);
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(uqa uqaVar, r7 r7Var) {
        boolean z;
        if (uqaVar != null) {
            z = true;
        } else {
            z = false;
        }
        if (this.c != z) {
            this.c = z;
            View view = (View) this.r;
            if (z) {
                this.b = view.getVisibility();
                ((View) this.r).setVisibility(4);
            } else if (view.getVisibility() == 4) {
                ((View) this.r).setVisibility(this.b);
            }
        }
    }

    @Override
    public final boolean c(r7 r7Var, RectF rectF) {
        rectF.set(0.0f, 0.0f, ((View) this.r).getWidth(), ((View) this.r).getHeight());
        return true;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final boolean e(r7 r7Var) {
        return false;
    }

    public final void f() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                dz6 dz6Var = (dz6) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (dz6Var != null) {
                        dz6Var.h(0);
                        dz6Var.d();
                        return;
                    }
                    return;
                }
                return;
            default:
                ValueAnimator valueAnimator = (ValueAnimator) this.h;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ub9 ub9Var = (ub9) obj;
                ub9Var.setVerticalScrollBarEnabled(true);
                ub9Var.W1 = false;
                cc9 adapter = ub9Var.getAdapter();
                if (adapter instanceof wa9) {
                    ((wa9) adapter).E();
                }
                this.h = null;
                int childCount = ub9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = ub9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof pn5) {
                        ((pn5) childAt).b(false, false);
                    }
                }
                return;
        }
    }

    @Override
    public final boolean g() {
        return true;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        zl0 zl0Var = (zl0) this.n;
        return zl0Var.a(zl0Var.e);
    }

    @Override
    public final ml0 getButtonsGlassColorProvider() {
        return (zl0) this.n;
    }

    @Override
    public final int getMenuAnchorTint() {
        return 0;
    }

    @Override
    public final int getMenuDimAlpha() {
        return -1;
    }

    @Override
    public final int getMenuExtraBelow() {
        return 0;
    }

    @Override
    public final ml0 getMenuGlassColorProvider() {
        return (zl0) this.n;
    }

    @Override
    public final View getMenuHostView() {
        return (View) this.r;
    }

    @Override
    public final int getMenuMaxHeight() {
        return 0;
    }

    @Override
    public final atb getMenuResourcesProvider() {
        return (atb) this.h;
    }

    @Override
    public final int getMenuRise() {
        return 0;
    }

    @Override
    public final View getMenuView() {
        return (View) this.r;
    }

    @Override
    public final uqa getOpenMenuOverlay() {
        if (this.c) {
            return (uqa) this.e;
        }
        return null;
    }

    @Override
    public final boolean h() {
        return false;
    }

    @Override
    public final boolean i() {
        int i;
        int[] iArr = (int[]) this.s;
        Rect rect = (Rect) this.w;
        View view = (View) this.r;
        if (view != null && !this.d) {
            view.getLocationOnScreen(iArr);
            ((View) this.r).getWindowVisibleDisplayFrame(rect);
            if (rect.height() > 0) {
                i = rect.centerY();
            } else {
                i = gl.q.y / 2;
            }
            if ((((View) this.r).getHeight() / 2) + iArr[1] > i) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean j(r7 r7Var) {
        return true;
    }

    @Override
    public final ul0 k(uqa uqaVar) {
        ul0 c = ((pg0) this.f).d.c(uqaVar, null, false);
        c.q((zl0) this.n);
        zo8.r(c, gl.M(21.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void m() {
        ja1 ja1Var;
        mz6 mz6Var = (mz6) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.s;
        oz6.b();
        if (!this.c && !this.d) {
            p25 p25Var = (p25) weakReference.get();
            if (p25Var != null && p25Var.g == this && ((ja1Var = (ja1) this.w) == null || !ja1Var.isCancelled())) {
                this.c = true;
                p25Var.g = null;
                p25 p25Var2 = (p25) weakReference.get();
                if (p25Var2 != null) {
                    HashMap hashMap = p25Var2.b;
                    if (p25Var2.d == mz6Var) {
                        Message obtainMessage = p25Var2.a.obtainMessage(263, mz6Var);
                        obtainMessage.arg1 = i;
                        obtainMessage.sendToTarget();
                        dz6 dz6Var = p25Var2.e;
                        if (dz6Var != null) {
                            dz6Var.h(i);
                            p25Var2.e.d();
                        }
                        if (!hashMap.isEmpty()) {
                            for (dz6 dz6Var2 : hashMap.values()) {
                                dz6Var2.h(i);
                                dz6Var2.d();
                            }
                            hashMap.clear();
                        }
                        p25Var2.e = null;
                    }
                }
                p25 p25Var3 = (p25) weakReference.get();
                if (p25Var3 != null) {
                    mz6 mz6Var2 = (mz6) this.h;
                    p25Var3.d = mz6Var2;
                    p25Var3.e = (dz6) this.e;
                    mz6 mz6Var3 = (mz6) this.n;
                    m25 m25Var = p25Var3.a;
                    if (mz6Var3 == null) {
                        Message obtainMessage2 = m25Var.obtainMessage(262, new b28(mz6Var, mz6Var2));
                        obtainMessage2.arg1 = i;
                        obtainMessage2.sendToTarget();
                    } else {
                        Message obtainMessage3 = m25Var.obtainMessage(264, new b28(mz6Var3, mz6Var2));
                        obtainMessage3.arg1 = i;
                        obtainMessage3.sendToTarget();
                    }
                    p25Var3.b.clear();
                    p25Var3.g();
                    p25Var3.l();
                    ArrayList arrayList = (ArrayList) this.r;
                    if (arrayList != null) {
                        p25Var3.d.n(arrayList);
                        return;
                    }
                    return;
                }
                return;
            }
            f();
        }
    }

    public final void n(int i, int i2, boolean z) {
        o(i, i2, z, false);
    }

    public final void o(int i, int i2, boolean z, boolean z2) {
        boolean z3;
        wa9 wa9Var;
        cc9 cc9Var;
        long j;
        HashMap hashMap = (HashMap) this.w;
        SparseArray sparseArray = (SparseArray) this.s;
        a86 a86Var = (a86) this.f;
        ub9 ub9Var = (ub9) this.e;
        if (!ub9Var.W1) {
            if (ub9Var.getItemAnimator() != null) {
                if (z2) {
                    hc9 itemAnimator = ub9Var.getItemAnimator();
                    ua9 ua9Var = new ua9(this, i, i2, z);
                    if (!itemAnimator.k()) {
                        o(i, i2, z, false);
                    } else {
                        itemAnimator.b.add(ua9Var);
                        return;
                    }
                } else if (ub9Var.getItemAnimator().k()) {
                    return;
                }
            }
            if (this.b == -1) {
                a86Var.h1(i, i2, z);
                return;
            }
            int childCount = ub9Var.getChildCount();
            if (childCount != 0 && ub9Var.getVisibility() == 0 && fg7.e1().getBoolean("view_animations", true)) {
                if (this.b == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ub9Var.setScrollEnabled(false);
                ArrayList arrayList = new ArrayList();
                sparseArray.clear();
                cc9 adapter = ub9Var.getAdapter();
                hashMap.clear();
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = ub9Var.getChildAt(i3);
                    arrayList.add(childAt);
                    a86Var.getClass();
                    sparseArray.put(kc9.G(childAt), childAt);
                    if (adapter != null && (adapter.b || this.c)) {
                        if (this.c) {
                            int b = ((lc9) childAt.getLayoutParams()).a.b();
                            if (b < 0) {
                                cc9Var = adapter;
                                i3++;
                                adapter = cc9Var;
                            } else {
                                cc9Var = adapter;
                                j = adapter.c(b);
                            }
                        } else {
                            cc9Var = adapter;
                            j = ((lc9) childAt.getLayoutParams()).a.e;
                        }
                        hashMap.put(Long.valueOf(j), childAt);
                    } else {
                        cc9Var = adapter;
                    }
                    if (childAt instanceof pn5) {
                        ((pn5) childAt).b(true, true);
                    }
                    i3++;
                    adapter = cc9Var;
                }
                cc9 cc9Var2 = adapter;
                ub9Var.G0();
                ub9Var.s0();
                ha haVar = ub9Var.d;
                haVar.l((ArrayList) haVar.d);
                haVar.l((ArrayList) haVar.e);
                haVar.b = 0;
                qi2 qi2Var = ub9Var.b;
                cc9 cc9Var3 = ub9Var.x;
                qi2Var.e(cc9Var3, cc9Var3);
                ub9Var.v0.f = true;
                ub9Var.e.i0();
                qi2Var.m();
                if (cc9Var2 instanceof wa9) {
                    wa9Var = (wa9) cc9Var2;
                } else {
                    wa9Var = null;
                }
                wa9 wa9Var2 = wa9Var;
                a86Var.h1(i, i2, z);
                if (cc9Var2 != null) {
                    cc9Var2.f();
                }
                ub9Var.G0();
                ub9Var.setVerticalScrollBarEnabled(false);
                a3f a3fVar = (a3f) this.r;
                if (a3fVar != null) {
                    a3fVar.c();
                }
                ub9Var.W1 = true;
                if (wa9Var2 != null) {
                    wa9Var2.c = true;
                    wa9Var2.d = false;
                    wa9Var2.e.clear();
                    wa9Var2.f.clear();
                }
                ub9Var.addOnLayoutChangeListener(new va9(this, cc9Var2, arrayList, z3, wa9Var2));
                return;
            }
            a86Var.h1(i, i2, z);
        }
    }

    public void p(int i) {
        this.b = i;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        e25 e25Var = ((pg0) this.f).e;
        if (e25Var != null) {
            e25Var.k(f);
        }
    }

    public kz6(ub9 ub9Var, a86 a86Var) {
        this.a = (byte) 1;
        this.s = new SparseArray();
        this.w = new HashMap();
        this.e = ub9Var;
        this.f = a86Var;
    }

    public kz6(uqa uqaVar, pg0 pg0Var, atb atbVar) {
        this.a = (byte) 2;
        this.b = 0;
        this.s = new int[2];
        this.w = new Rect();
        this.e = uqaVar;
        this.f = pg0Var;
        this.h = atbVar;
        this.n = izd.l(atbVar);
    }
}
