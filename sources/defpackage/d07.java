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
public class d07 implements l67 {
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

    public d07(j35 j35Var, f07 f07Var, wz6 wz6Var, int i, f07 f07Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.w = null;
        this.c = false;
        this.d = false;
        this.s = new WeakReference(j35Var);
        this.h = f07Var;
        this.e = wz6Var;
        this.b = i;
        this.f = j35Var.d;
        this.n = f07Var2;
        this.r = arrayList != null ? new ArrayList(arrayList) : null;
        j35Var.a.postDelayed(new c07(this, (byte) 1), 15000L);
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(jra jraVar, r7 r7Var) {
        boolean z;
        if (jraVar != null) {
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
                wz6 wz6Var = (wz6) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (wz6Var != null) {
                        wz6Var.h(0);
                        wz6Var.d();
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
                lc9 lc9Var = (lc9) obj;
                lc9Var.setVerticalScrollBarEnabled(true);
                lc9Var.W1 = false;
                rc9 adapter = lc9Var.getAdapter();
                if (adapter instanceof nb9) {
                    ((nb9) adapter).E();
                }
                this.h = null;
                int childCount = lc9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = lc9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof jo5) {
                        ((jo5) childAt).b(false, false);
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
        lm0 lm0Var = (lm0) this.n;
        return lm0Var.a(lm0Var.e);
    }

    @Override
    public final yl0 getButtonsGlassColorProvider() {
        return (lm0) this.n;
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
    public final yl0 getMenuGlassColorProvider() {
        return (lm0) this.n;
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
    public final rtb getMenuResourcesProvider() {
        return (rtb) this.h;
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
    public final jra getOpenMenuOverlay() {
        if (this.c) {
            return (jra) this.e;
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
                i = ol.q.y / 2;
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
    public final gm0 k(jra jraVar) {
        gm0 c = ((ch0) this.f).d.c(jraVar, null, false);
        c.q((lm0) this.n);
        np8.r(c, ol.M(21.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void m() {
        va1 va1Var;
        f07 f07Var = (f07) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.s;
        h07.b();
        if (!this.c && !this.d) {
            j35 j35Var = (j35) weakReference.get();
            if (j35Var != null && j35Var.g == this && ((va1Var = (va1) this.w) == null || !va1Var.isCancelled())) {
                this.c = true;
                j35Var.g = null;
                j35 j35Var2 = (j35) weakReference.get();
                if (j35Var2 != null) {
                    HashMap hashMap = j35Var2.b;
                    if (j35Var2.d == f07Var) {
                        Message obtainMessage = j35Var2.a.obtainMessage(263, f07Var);
                        obtainMessage.arg1 = i;
                        obtainMessage.sendToTarget();
                        wz6 wz6Var = j35Var2.e;
                        if (wz6Var != null) {
                            wz6Var.h(i);
                            j35Var2.e.d();
                        }
                        if (!hashMap.isEmpty()) {
                            for (wz6 wz6Var2 : hashMap.values()) {
                                wz6Var2.h(i);
                                wz6Var2.d();
                            }
                            hashMap.clear();
                        }
                        j35Var2.e = null;
                    }
                }
                j35 j35Var3 = (j35) weakReference.get();
                if (j35Var3 != null) {
                    f07 f07Var2 = (f07) this.h;
                    j35Var3.d = f07Var2;
                    j35Var3.e = (wz6) this.e;
                    f07 f07Var3 = (f07) this.n;
                    g35 g35Var = j35Var3.a;
                    if (f07Var3 == null) {
                        Message obtainMessage2 = g35Var.obtainMessage(262, new q28(f07Var, f07Var2));
                        obtainMessage2.arg1 = i;
                        obtainMessage2.sendToTarget();
                    } else {
                        Message obtainMessage3 = g35Var.obtainMessage(264, new q28(f07Var3, f07Var2));
                        obtainMessage3.arg1 = i;
                        obtainMessage3.sendToTarget();
                    }
                    j35Var3.b.clear();
                    j35Var3.g();
                    j35Var3.l();
                    ArrayList arrayList = (ArrayList) this.r;
                    if (arrayList != null) {
                        j35Var3.d.n(arrayList);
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
        nb9 nb9Var;
        rc9 rc9Var;
        long j;
        HashMap hashMap = (HashMap) this.w;
        SparseArray sparseArray = (SparseArray) this.s;
        u86 u86Var = (u86) this.f;
        lc9 lc9Var = (lc9) this.e;
        if (!lc9Var.W1) {
            if (lc9Var.getItemAnimator() != null) {
                if (z2) {
                    wc9 itemAnimator = lc9Var.getItemAnimator();
                    lb9 lb9Var = new lb9(this, i, i2, z);
                    if (!itemAnimator.k()) {
                        o(i, i2, z, false);
                    } else {
                        itemAnimator.b.add(lb9Var);
                        return;
                    }
                } else if (lc9Var.getItemAnimator().k()) {
                    return;
                }
            }
            if (this.b == -1) {
                u86Var.h1(i, i2, z);
                return;
            }
            int childCount = lc9Var.getChildCount();
            if (childCount != 0 && lc9Var.getVisibility() == 0 && yg7.e1().getBoolean("view_animations", true)) {
                if (this.b == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                lc9Var.setScrollEnabled(false);
                ArrayList arrayList = new ArrayList();
                sparseArray.clear();
                rc9 adapter = lc9Var.getAdapter();
                hashMap.clear();
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = lc9Var.getChildAt(i3);
                    arrayList.add(childAt);
                    u86Var.getClass();
                    sparseArray.put(zc9.G(childAt), childAt);
                    if (adapter != null && (adapter.b || this.c)) {
                        if (this.c) {
                            int b = ((ad9) childAt.getLayoutParams()).a.b();
                            if (b < 0) {
                                rc9Var = adapter;
                                i3++;
                                adapter = rc9Var;
                            } else {
                                rc9Var = adapter;
                                j = adapter.c(b);
                            }
                        } else {
                            rc9Var = adapter;
                            j = ((ad9) childAt.getLayoutParams()).a.e;
                        }
                        hashMap.put(Long.valueOf(j), childAt);
                    } else {
                        rc9Var = adapter;
                    }
                    if (childAt instanceof jo5) {
                        ((jo5) childAt).b(true, true);
                    }
                    i3++;
                    adapter = rc9Var;
                }
                rc9 rc9Var2 = adapter;
                lc9Var.G0();
                lc9Var.s0();
                ia iaVar = lc9Var.d;
                iaVar.l((ArrayList) iaVar.d);
                iaVar.l((ArrayList) iaVar.e);
                iaVar.b = 0;
                dj2 dj2Var = lc9Var.b;
                rc9 rc9Var3 = lc9Var.x;
                dj2Var.e(rc9Var3, rc9Var3);
                lc9Var.v0.f = true;
                lc9Var.e.j0();
                dj2Var.m();
                if (rc9Var2 instanceof nb9) {
                    nb9Var = (nb9) rc9Var2;
                } else {
                    nb9Var = null;
                }
                nb9 nb9Var2 = nb9Var;
                u86Var.h1(i, i2, z);
                if (rc9Var2 != null) {
                    rc9Var2.f();
                }
                lc9Var.G0();
                lc9Var.setVerticalScrollBarEnabled(false);
                x3f x3fVar = (x3f) this.r;
                if (x3fVar != null) {
                    x3fVar.c();
                }
                lc9Var.W1 = true;
                if (nb9Var2 != null) {
                    nb9Var2.c = true;
                    nb9Var2.d = false;
                    nb9Var2.e.clear();
                    nb9Var2.f.clear();
                }
                lc9Var.addOnLayoutChangeListener(new mb9(this, rc9Var2, arrayList, z3, nb9Var2));
                return;
            }
            u86Var.h1(i, i2, z);
        }
    }

    public void p(int i) {
        this.b = i;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        y25 y25Var = ((ch0) this.f).e;
        if (y25Var != null) {
            y25Var.k(f);
        }
    }

    public d07(lc9 lc9Var, u86 u86Var) {
        this.a = (byte) 1;
        this.s = new SparseArray();
        this.w = new HashMap();
        this.e = lc9Var;
        this.f = u86Var;
    }

    public d07(jra jraVar, ch0 ch0Var, rtb rtbVar) {
        this.a = (byte) 2;
        this.b = 0;
        this.s = new int[2];
        this.w = new Rect();
        this.e = jraVar;
        this.f = ch0Var;
        this.h = rtbVar;
        this.n = h0e.l(rtbVar);
    }
}
