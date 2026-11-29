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
public class ey6 implements m47 {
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

    public ey6(t15 t15Var, gy6 gy6Var, yx6 yx6Var, int i, gy6 gy6Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.w = null;
        this.c = false;
        this.d = false;
        this.s = new WeakReference(t15Var);
        this.h = gy6Var;
        this.e = yx6Var;
        this.b = i;
        this.f = t15Var.d;
        this.n = gy6Var2;
        this.r = arrayList != null ? new ArrayList(arrayList) : null;
        t15Var.a.postDelayed(new dy6(this, (byte) 1), 15000L);
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(ooa ooaVar, r7 r7Var) {
        boolean z;
        if (ooaVar != null) {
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
    public final boolean e() {
        return false;
    }

    public final void f() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                yx6 yx6Var = (yx6) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (yx6Var != null) {
                        yx6Var.h(0);
                        yx6Var.d();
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
                u99 u99Var = (u99) obj;
                u99Var.setVerticalScrollBarEnabled(true);
                u99Var.W1 = false;
                aa9 adapter = u99Var.getAdapter();
                if (adapter instanceof v89) {
                    ((v89) adapter).E();
                }
                this.h = null;
                int childCount = u99Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = u99Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof jm5) {
                        ((jm5) childAt).b(false, false);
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
        om0 om0Var = (om0) this.n;
        return om0Var.a(om0Var.e);
    }

    @Override
    public final bm0 getButtonsGlassColorProvider() {
        return (om0) this.n;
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
    public final bm0 getMenuGlassColorProvider() {
        return (om0) this.n;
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
    public final wqb getMenuResourcesProvider() {
        return (wqb) this.h;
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
    public final ooa getOpenMenuOverlay() {
        if (this.c) {
            return (ooa) this.e;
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
                i = hm.q.y / 2;
            }
            if ((((View) this.r).getHeight() / 2) + iArr[1] > i) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final jm0 j(ooa ooaVar) {
        jm0 c = ((fh0) this.f).d.c(ooaVar, null, false);
        c.q((om0) this.n);
        um8.r(c, hm.L(21.0f), 6.0f);
        return c;
    }

    public final void k() {
        xa1 xa1Var;
        gy6 gy6Var = (gy6) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.s;
        iy6.b();
        if (!this.c && !this.d) {
            t15 t15Var = (t15) weakReference.get();
            if (t15Var != null && t15Var.g == this && ((xa1Var = (xa1) this.w) == null || !xa1Var.isCancelled())) {
                this.c = true;
                t15Var.g = null;
                t15 t15Var2 = (t15) weakReference.get();
                if (t15Var2 != null) {
                    HashMap hashMap = t15Var2.b;
                    if (t15Var2.d == gy6Var) {
                        Message obtainMessage = t15Var2.a.obtainMessage(263, gy6Var);
                        obtainMessage.arg1 = i;
                        obtainMessage.sendToTarget();
                        yx6 yx6Var = t15Var2.e;
                        if (yx6Var != null) {
                            yx6Var.h(i);
                            t15Var2.e.d();
                        }
                        if (!hashMap.isEmpty()) {
                            for (yx6 yx6Var2 : hashMap.values()) {
                                yx6Var2.h(i);
                                yx6Var2.d();
                            }
                            hashMap.clear();
                        }
                        t15Var2.e = null;
                    }
                }
                t15 t15Var3 = (t15) weakReference.get();
                if (t15Var3 != null) {
                    gy6 gy6Var2 = (gy6) this.h;
                    t15Var3.d = gy6Var2;
                    t15Var3.e = (yx6) this.e;
                    gy6 gy6Var3 = (gy6) this.n;
                    q15 q15Var = t15Var3.a;
                    if (gy6Var3 == null) {
                        Message obtainMessage2 = q15Var.obtainMessage(262, new b08(gy6Var, gy6Var2));
                        obtainMessage2.arg1 = i;
                        obtainMessage2.sendToTarget();
                    } else {
                        Message obtainMessage3 = q15Var.obtainMessage(264, new b08(gy6Var3, gy6Var2));
                        obtainMessage3.arg1 = i;
                        obtainMessage3.sendToTarget();
                    }
                    t15Var3.b.clear();
                    t15Var3.g();
                    t15Var3.l();
                    ArrayList arrayList = (ArrayList) this.r;
                    if (arrayList != null) {
                        t15Var3.d.n(arrayList);
                        return;
                    }
                    return;
                }
                return;
            }
            f();
        }
    }

    public final void l(int i, int i2, boolean z) {
        m(i, i2, z, false);
    }

    public final void m(int i, int i2, boolean z, boolean z2) {
        boolean z3;
        v89 v89Var;
        aa9 aa9Var;
        long j;
        HashMap hashMap = (HashMap) this.w;
        SparseArray sparseArray = (SparseArray) this.s;
        v66 v66Var = (v66) this.f;
        u99 u99Var = (u99) this.e;
        if (!u99Var.W1) {
            if (u99Var.getItemAnimator() != null) {
                if (z2) {
                    fa9 itemAnimator = u99Var.getItemAnimator();
                    s89 s89Var = new s89(this, i, i2, z);
                    if (!itemAnimator.k()) {
                        m(i, i2, z, false);
                    } else {
                        itemAnimator.b.add(s89Var);
                        return;
                    }
                } else if (u99Var.getItemAnimator().k()) {
                    return;
                }
            }
            if (this.b == -1) {
                v66Var.h1(i, i2, z);
                return;
            }
            int childCount = u99Var.getChildCount();
            if (childCount != 0 && u99Var.getVisibility() == 0 && ye7.f1().getBoolean("view_animations", true)) {
                if (this.b == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                u99Var.setScrollEnabled(false);
                ArrayList arrayList = new ArrayList();
                sparseArray.clear();
                aa9 adapter = u99Var.getAdapter();
                hashMap.clear();
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = u99Var.getChildAt(i3);
                    arrayList.add(childAt);
                    v66Var.getClass();
                    sparseArray.put(ia9.G(childAt), childAt);
                    if (adapter != null && (adapter.b || this.c)) {
                        if (this.c) {
                            int b = ((ja9) childAt.getLayoutParams()).a.b();
                            if (b < 0) {
                                aa9Var = adapter;
                                i3++;
                                adapter = aa9Var;
                            } else {
                                aa9Var = adapter;
                                j = adapter.c(b);
                            }
                        } else {
                            aa9Var = adapter;
                            j = ((ja9) childAt.getLayoutParams()).a.e;
                        }
                        hashMap.put(Long.valueOf(j), childAt);
                    } else {
                        aa9Var = adapter;
                    }
                    if (childAt instanceof jm5) {
                        ((jm5) childAt).b(true, true);
                    }
                    i3++;
                    adapter = aa9Var;
                }
                aa9 aa9Var2 = adapter;
                u99Var.E0();
                u99Var.r0();
                ia iaVar = u99Var.d;
                iaVar.l((ArrayList) iaVar.d);
                iaVar.l((ArrayList) iaVar.e);
                iaVar.b = 0;
                vi2 vi2Var = u99Var.b;
                aa9 aa9Var3 = u99Var.x;
                vi2Var.e(aa9Var3, aa9Var3);
                u99Var.v0.f = true;
                u99Var.e.e0();
                vi2Var.m();
                if (aa9Var2 instanceof v89) {
                    v89Var = (v89) aa9Var2;
                } else {
                    v89Var = null;
                }
                v89 v89Var2 = v89Var;
                v66Var.h1(i, i2, z);
                if (aa9Var2 != null) {
                    aa9Var2.f();
                }
                u99Var.E0();
                u99Var.setVerticalScrollBarEnabled(false);
                m0f m0fVar = (m0f) this.r;
                if (m0fVar != null) {
                    m0fVar.c();
                }
                u99Var.W1 = true;
                if (v89Var2 != null) {
                    v89Var2.c = true;
                    v89Var2.d = false;
                    v89Var2.e.clear();
                    v89Var2.f.clear();
                }
                u99Var.addOnLayoutChangeListener(new u89(this, aa9Var2, arrayList, z3, v89Var2));
                return;
            }
            v66Var.h1(i, i2, z);
        }
    }

    public void n(int i) {
        this.b = i;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        i15 i15Var = ((fh0) this.f).e;
        if (i15Var != null) {
            i15Var.k(f);
        }
    }

    public ey6(u99 u99Var, v66 v66Var) {
        this.a = (byte) 1;
        this.s = new SparseArray();
        this.w = new HashMap();
        this.e = u99Var;
        this.f = v66Var;
    }

    public ey6(ooa ooaVar, fh0 fh0Var, wqb wqbVar) {
        this.a = (byte) 2;
        this.b = 0;
        this.s = new int[2];
        this.w = new Rect();
        this.e = ooaVar;
        this.f = fh0Var;
        this.h = wqbVar;
        this.n = swd.l(wqbVar);
    }
}
