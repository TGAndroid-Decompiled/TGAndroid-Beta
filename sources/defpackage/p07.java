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
public class p07 implements x67 {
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

    public p07(t35 t35Var, r07 r07Var, i07 i07Var, int i, r07 r07Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.w = null;
        this.c = false;
        this.d = false;
        this.s = new WeakReference(t35Var);
        this.h = r07Var;
        this.e = i07Var;
        this.b = i;
        this.f = t35Var.d;
        this.n = r07Var2;
        this.r = arrayList != null ? new ArrayList(arrayList) : null;
        t35Var.a.postDelayed(new o07(this, (byte) 1), 15000L);
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(wsa wsaVar, s7 s7Var) {
        boolean z;
        if (wsaVar != null) {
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
    public final boolean c(s7 s7Var, RectF rectF) {
        rectF.set(0.0f, 0.0f, ((View) this.r).getWidth(), ((View) this.r).getHeight());
        return true;
    }

    @Override
    public final boolean d() {
        return false;
    }

    @Override
    public final boolean e(s7 s7Var) {
        return false;
    }

    public final void f() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                i07 i07Var = (i07) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (i07Var != null) {
                        i07Var.h(0);
                        i07Var.d();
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
                td9 td9Var = (td9) obj;
                td9Var.setVerticalScrollBarEnabled(true);
                td9Var.W1 = false;
                yd9 adapter = td9Var.getAdapter();
                if (adapter instanceof wc9) {
                    ((wc9) adapter).E();
                }
                this.h = null;
                int childCount = td9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = td9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof so5) {
                        ((so5) childAt).b(false, false);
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
        mm0 mm0Var = (mm0) this.n;
        return mm0Var.a(mm0Var.e);
    }

    @Override
    public final zl0 getButtonsGlassColorProvider() {
        return (mm0) this.n;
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
    public final zl0 getMenuGlassColorProvider() {
        return (mm0) this.n;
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
    public final hvb getMenuResourcesProvider() {
        return (hvb) this.h;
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
    public final wsa getOpenMenuOverlay() {
        if (this.c) {
            return (wsa) this.e;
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
                i = pl.q.y / 2;
            }
            if ((((View) this.r).getHeight() / 2) + iArr[1] > i) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final boolean j(s7 s7Var) {
        return true;
    }

    @Override
    public final hm0 k(wsa wsaVar) {
        hm0 c = ((dh0) this.f).d.c(wsaVar, null, false);
        c.q((mm0) this.n);
        xq8.r(c, pl.M(21.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void m() {
        wa1 wa1Var;
        r07 r07Var = (r07) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.s;
        t07.b();
        if (!this.c && !this.d) {
            t35 t35Var = (t35) weakReference.get();
            if (t35Var != null && t35Var.g == this && ((wa1Var = (wa1) this.w) == null || !wa1Var.isCancelled())) {
                this.c = true;
                t35Var.g = null;
                t35 t35Var2 = (t35) weakReference.get();
                if (t35Var2 != null) {
                    HashMap hashMap = t35Var2.b;
                    if (t35Var2.d == r07Var) {
                        Message obtainMessage = t35Var2.a.obtainMessage(263, r07Var);
                        obtainMessage.arg1 = i;
                        obtainMessage.sendToTarget();
                        i07 i07Var = t35Var2.e;
                        if (i07Var != null) {
                            i07Var.h(i);
                            t35Var2.e.d();
                        }
                        if (!hashMap.isEmpty()) {
                            for (i07 i07Var2 : hashMap.values()) {
                                i07Var2.h(i);
                                i07Var2.d();
                            }
                            hashMap.clear();
                        }
                        t35Var2.e = null;
                    }
                }
                t35 t35Var3 = (t35) weakReference.get();
                if (t35Var3 != null) {
                    r07 r07Var2 = (r07) this.h;
                    t35Var3.d = r07Var2;
                    t35Var3.e = (i07) this.e;
                    r07 r07Var3 = (r07) this.n;
                    q35 q35Var = t35Var3.a;
                    if (r07Var3 == null) {
                        Message obtainMessage2 = q35Var.obtainMessage(262, new z38(r07Var, r07Var2));
                        obtainMessage2.arg1 = i;
                        obtainMessage2.sendToTarget();
                    } else {
                        Message obtainMessage3 = q35Var.obtainMessage(264, new z38(r07Var3, r07Var2));
                        obtainMessage3.arg1 = i;
                        obtainMessage3.sendToTarget();
                    }
                    t35Var3.b.clear();
                    t35Var3.g();
                    t35Var3.l();
                    ArrayList arrayList = (ArrayList) this.r;
                    if (arrayList != null) {
                        t35Var3.d.n(arrayList);
                        return;
                    }
                    return;
                }
                return;
            }
            f();
        }
    }

    public final void n(int i, int i2, boolean z, boolean z2) {
        boolean z3;
        wc9 wc9Var;
        yd9 yd9Var;
        long j;
        HashMap hashMap = (HashMap) this.w;
        SparseArray sparseArray = (SparseArray) this.s;
        g96 g96Var = (g96) this.f;
        td9 td9Var = (td9) this.e;
        if (!td9Var.W1) {
            if (td9Var.getItemAnimator() != null) {
                if (z2) {
                    de9 itemAnimator = td9Var.getItemAnimator();
                    uc9 uc9Var = new uc9(this, i, i2, z);
                    if (!itemAnimator.k()) {
                        n(i, i2, z, false);
                    } else {
                        itemAnimator.b.add(uc9Var);
                        return;
                    }
                } else if (td9Var.getItemAnimator().k()) {
                    return;
                }
            }
            if (this.b == -1) {
                g96Var.h1(i, i2, z);
                return;
            }
            int childCount = td9Var.getChildCount();
            if (childCount != 0 && td9Var.getVisibility() == 0 && kh7.e1().getBoolean("view_animations", true)) {
                if (this.b == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                td9Var.setScrollEnabled(false);
                ArrayList arrayList = new ArrayList();
                sparseArray.clear();
                yd9 adapter = td9Var.getAdapter();
                hashMap.clear();
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = td9Var.getChildAt(i3);
                    arrayList.add(childAt);
                    g96Var.getClass();
                    sparseArray.put(fe9.G(childAt), childAt);
                    if (adapter != null && (adapter.b || this.c)) {
                        if (this.c) {
                            int b = ((ge9) childAt.getLayoutParams()).a.b();
                            if (b < 0) {
                                yd9Var = adapter;
                                i3++;
                                adapter = yd9Var;
                            } else {
                                yd9Var = adapter;
                                j = adapter.c(b);
                            }
                        } else {
                            yd9Var = adapter;
                            j = ((ge9) childAt.getLayoutParams()).a.e;
                        }
                        hashMap.put(Long.valueOf(j), childAt);
                    } else {
                        yd9Var = adapter;
                    }
                    if (childAt instanceof so5) {
                        ((so5) childAt).b(true, true);
                    }
                    i3++;
                    adapter = yd9Var;
                }
                yd9 yd9Var2 = adapter;
                td9Var.G0();
                td9Var.s0();
                ia iaVar = td9Var.d;
                iaVar.l((ArrayList) iaVar.d);
                iaVar.l((ArrayList) iaVar.e);
                iaVar.b = 0;
                dj2 dj2Var = td9Var.b;
                yd9 yd9Var3 = td9Var.x;
                dj2Var.e(yd9Var3, yd9Var3);
                td9Var.v0.f = true;
                td9Var.e.j0();
                dj2Var.m();
                if (yd9Var2 instanceof wc9) {
                    wc9Var = (wc9) yd9Var2;
                } else {
                    wc9Var = null;
                }
                wc9 wc9Var2 = wc9Var;
                g96Var.h1(i, i2, z);
                if (yd9Var2 != null) {
                    yd9Var2.f();
                }
                td9Var.G0();
                td9Var.setVerticalScrollBarEnabled(false);
                u5f u5fVar = (u5f) this.r;
                if (u5fVar != null) {
                    u5fVar.c();
                }
                td9Var.W1 = true;
                if (wc9Var2 != null) {
                    wc9Var2.c = true;
                    wc9Var2.d = false;
                    wc9Var2.e.clear();
                    wc9Var2.f.clear();
                }
                td9Var.addOnLayoutChangeListener(new vc9(this, yd9Var2, arrayList, z3, wc9Var2));
                return;
            }
            g96Var.h1(i, i2, z);
        }
    }

    public void o(int i) {
        this.b = i;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        i35 i35Var = ((dh0) this.f).e;
        if (i35Var != null) {
            i35Var.k(f);
        }
    }

    public p07(td9 td9Var, g96 g96Var) {
        this.a = (byte) 1;
        this.s = new SparseArray();
        this.w = new HashMap();
        this.e = td9Var;
        this.f = g96Var;
    }

    public p07(wsa wsaVar, dh0 dh0Var, hvb hvbVar) {
        this.a = (byte) 2;
        this.b = 0;
        this.s = new int[2];
        this.w = new Rect();
        this.e = wsaVar;
        this.f = dh0Var;
        this.h = hvbVar;
        this.n = x1e.l(hvbVar);
    }
}
