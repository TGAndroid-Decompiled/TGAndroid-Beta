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
public class my6 implements u47 {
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

    public my6(s15 s15Var, oy6 oy6Var, gy6 gy6Var, int i, oy6 oy6Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.w = null;
        this.c = false;
        this.d = false;
        this.s = new WeakReference(s15Var);
        this.h = oy6Var;
        this.e = gy6Var;
        this.b = i;
        this.f = s15Var.d;
        this.n = oy6Var2;
        this.r = arrayList != null ? new ArrayList(arrayList) : null;
        s15Var.a.postDelayed(new ly6(this, (byte) 1), 15000L);
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(mpa mpaVar, r7 r7Var) {
        boolean z;
        if (mpaVar != null) {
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

    public final void e() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                gy6 gy6Var = (gy6) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (gy6Var != null) {
                        gy6Var.h(0);
                        gy6Var.d();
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
                ra9 ra9Var = (ra9) obj;
                ra9Var.setVerticalScrollBarEnabled(true);
                ra9Var.W1 = false;
                xa9 adapter = ra9Var.getAdapter();
                if (adapter instanceof u99) {
                    ((u99) adapter).E();
                }
                this.h = null;
                int childCount = ra9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = ra9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof sm5) {
                        ((sm5) childAt).b(false, false);
                    }
                }
                return;
        }
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final boolean g() {
        return false;
    }

    @Override
    public final int getButtonsGlassBackgroundColor() {
        ol0 ol0Var = (ol0) this.n;
        return ol0Var.a(ol0Var.e);
    }

    @Override
    public final bl0 getButtonsGlassColorProvider() {
        return (ol0) this.n;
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
    public final bl0 getMenuGlassColorProvider() {
        return (ol0) this.n;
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
    public final trb getMenuResourcesProvider() {
        return (trb) this.h;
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
    public final mpa getOpenMenuOverlay() {
        if (this.c) {
            return (mpa) this.e;
        }
        return null;
    }

    @Override
    public final boolean h() {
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
                i = hl.q.y / 2;
            }
            if ((((View) this.r).getHeight() / 2) + iArr[1] > i) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final jl0 i(mpa mpaVar) {
        jl0 c = ((eg0) this.f).d.c(mpaVar, null, false);
        c.q((ol0) this.n);
        tn8.r(c, hl.M(21.0f), 6.0f);
        return c;
    }

    public final void j() {
        x91 x91Var;
        oy6 oy6Var = (oy6) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.s;
        qy6.b();
        if (!this.c && !this.d) {
            s15 s15Var = (s15) weakReference.get();
            if (s15Var != null && s15Var.g == this && ((x91Var = (x91) this.w) == null || !x91Var.isCancelled())) {
                this.c = true;
                s15Var.g = null;
                s15 s15Var2 = (s15) weakReference.get();
                if (s15Var2 != null) {
                    HashMap hashMap = s15Var2.b;
                    if (s15Var2.d == oy6Var) {
                        Message obtainMessage = s15Var2.a.obtainMessage(263, oy6Var);
                        obtainMessage.arg1 = i;
                        obtainMessage.sendToTarget();
                        gy6 gy6Var = s15Var2.e;
                        if (gy6Var != null) {
                            gy6Var.h(i);
                            s15Var2.e.d();
                        }
                        if (!hashMap.isEmpty()) {
                            for (gy6 gy6Var2 : hashMap.values()) {
                                gy6Var2.h(i);
                                gy6Var2.d();
                            }
                            hashMap.clear();
                        }
                        s15Var2.e = null;
                    }
                }
                s15 s15Var3 = (s15) weakReference.get();
                if (s15Var3 != null) {
                    oy6 oy6Var2 = (oy6) this.h;
                    s15Var3.d = oy6Var2;
                    s15Var3.e = (gy6) this.e;
                    oy6 oy6Var3 = (oy6) this.n;
                    p15 p15Var = s15Var3.a;
                    if (oy6Var3 == null) {
                        Message obtainMessage2 = p15Var.obtainMessage(262, new w08(oy6Var, oy6Var2));
                        obtainMessage2.arg1 = i;
                        obtainMessage2.sendToTarget();
                    } else {
                        Message obtainMessage3 = p15Var.obtainMessage(264, new w08(oy6Var3, oy6Var2));
                        obtainMessage3.arg1 = i;
                        obtainMessage3.sendToTarget();
                    }
                    s15Var3.b.clear();
                    s15Var3.g();
                    s15Var3.l();
                    ArrayList arrayList = (ArrayList) this.r;
                    if (arrayList != null) {
                        s15Var3.d.n(arrayList);
                        return;
                    }
                    return;
                }
                return;
            }
            e();
        }
    }

    public final void k(int i, int i2, boolean z, boolean z2) {
        boolean z3;
        u99 u99Var;
        xa9 xa9Var;
        long j;
        HashMap hashMap = (HashMap) this.w;
        SparseArray sparseArray = (SparseArray) this.s;
        e76 e76Var = (e76) this.f;
        ra9 ra9Var = (ra9) this.e;
        if (!ra9Var.W1) {
            if (ra9Var.getItemAnimator() != null) {
                if (z2) {
                    cb9 itemAnimator = ra9Var.getItemAnimator();
                    r99 r99Var = new r99(this, i, i2, z);
                    if (!itemAnimator.k()) {
                        k(i, i2, z, false);
                    } else {
                        itemAnimator.b.add(r99Var);
                        return;
                    }
                } else if (ra9Var.getItemAnimator().k()) {
                    return;
                }
            }
            if (this.b == -1) {
                e76Var.h1(i, i2, z);
                return;
            }
            int childCount = ra9Var.getChildCount();
            if (childCount != 0 && ra9Var.getVisibility() == 0 && ef7.e1().getBoolean("view_animations", true)) {
                if (this.b == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                ra9Var.setScrollEnabled(false);
                ArrayList arrayList = new ArrayList();
                sparseArray.clear();
                xa9 adapter = ra9Var.getAdapter();
                hashMap.clear();
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = ra9Var.getChildAt(i3);
                    arrayList.add(childAt);
                    e76Var.getClass();
                    sparseArray.put(fb9.G(childAt), childAt);
                    if (adapter != null && (adapter.b || this.c)) {
                        if (this.c) {
                            int b = ((gb9) childAt.getLayoutParams()).a.b();
                            if (b < 0) {
                                xa9Var = adapter;
                                i3++;
                                adapter = xa9Var;
                            } else {
                                xa9Var = adapter;
                                j = adapter.c(b);
                            }
                        } else {
                            xa9Var = adapter;
                            j = ((gb9) childAt.getLayoutParams()).a.e;
                        }
                        hashMap.put(Long.valueOf(j), childAt);
                    } else {
                        xa9Var = adapter;
                    }
                    if (childAt instanceof sm5) {
                        ((sm5) childAt).b(true, true);
                    }
                    i3++;
                    adapter = xa9Var;
                }
                xa9 xa9Var2 = adapter;
                ra9Var.F0();
                ra9Var.s0();
                ia iaVar = ra9Var.d;
                iaVar.l((ArrayList) iaVar.d);
                iaVar.l((ArrayList) iaVar.e);
                iaVar.b = 0;
                xh2 xh2Var = ra9Var.b;
                xa9 xa9Var3 = ra9Var.x;
                xh2Var.e(xa9Var3, xa9Var3);
                ra9Var.v0.f = true;
                ra9Var.e.e0();
                xh2Var.m();
                if (xa9Var2 instanceof u99) {
                    u99Var = (u99) xa9Var2;
                } else {
                    u99Var = null;
                }
                u99 u99Var2 = u99Var;
                e76Var.h1(i, i2, z);
                if (xa9Var2 != null) {
                    xa9Var2.f();
                }
                ra9Var.F0();
                ra9Var.setVerticalScrollBarEnabled(false);
                v1f v1fVar = (v1f) this.r;
                if (v1fVar != null) {
                    v1fVar.c();
                }
                ra9Var.W1 = true;
                if (u99Var2 != null) {
                    u99Var2.c = true;
                    u99Var2.d = false;
                    u99Var2.e.clear();
                    u99Var2.f.clear();
                }
                ra9Var.addOnLayoutChangeListener(new t99(this, xa9Var2, arrayList, z3, u99Var2));
                return;
            }
            e76Var.h1(i, i2, z);
        }
    }

    public void l(int i) {
        this.b = i;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        h15 h15Var = ((eg0) this.f).e;
        if (h15Var != null) {
            h15Var.k(f);
        }
    }

    public my6(ra9 ra9Var, e76 e76Var) {
        this.a = (byte) 1;
        this.s = new SparseArray();
        this.w = new HashMap();
        this.e = ra9Var;
        this.f = e76Var;
    }

    public my6(mpa mpaVar, eg0 eg0Var, trb trbVar) {
        this.a = (byte) 2;
        this.b = 0;
        this.s = new int[2];
        this.w = new Rect();
        this.e = mpaVar;
        this.f = eg0Var;
        this.h = trbVar;
        this.n = cyd.l(trbVar);
    }
}
