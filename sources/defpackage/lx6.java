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
public class lx6 implements s37 {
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

    public lx6(x05 x05Var, nx6 nx6Var, ex6 ex6Var, int i, nx6 nx6Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.w = null;
        this.c = false;
        this.d = false;
        this.s = new WeakReference(x05Var);
        this.h = nx6Var;
        this.e = ex6Var;
        this.b = i;
        this.f = x05Var.d;
        this.n = nx6Var2;
        this.r = arrayList != null ? new ArrayList(arrayList) : null;
        x05Var.a.postDelayed(new kx6(this, (byte) 1), 15000L);
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(foa foaVar, r7 r7Var) {
        boolean z;
        if (foaVar != null) {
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
                ex6 ex6Var = (ex6) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (ex6Var != null) {
                        ex6Var.h(0);
                        ex6Var.d();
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
                l99 l99Var = (l99) obj;
                l99Var.setVerticalScrollBarEnabled(true);
                l99Var.W1 = false;
                r99 adapter = l99Var.getAdapter();
                if (adapter instanceof o89) {
                    ((o89) adapter).E();
                }
                this.h = null;
                int childCount = l99Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = l99Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof ol5) {
                        ((ol5) childAt).b(false, false);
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
    public final kqb getMenuResourcesProvider() {
        return (kqb) this.h;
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
    public final foa getOpenMenuOverlay() {
        if (this.c) {
            return (foa) this.e;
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
    public final jl0 i(foa foaVar) {
        jl0 c = ((eg0) this.f).d.c(foaVar, null, false);
        c.q((ol0) this.n);
        km8.r(c, gl.M(21.0f), 6.0f);
        return c;
    }

    public final void j() {
        x91 x91Var;
        nx6 nx6Var = (nx6) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.s;
        px6.b();
        if (!this.c && !this.d) {
            x05 x05Var = (x05) weakReference.get();
            if (x05Var != null && x05Var.g == this && ((x91Var = (x91) this.w) == null || !x91Var.isCancelled())) {
                this.c = true;
                x05Var.g = null;
                x05 x05Var2 = (x05) weakReference.get();
                if (x05Var2 != null) {
                    HashMap hashMap = x05Var2.b;
                    if (x05Var2.d == nx6Var) {
                        Message obtainMessage = x05Var2.a.obtainMessage(263, nx6Var);
                        obtainMessage.arg1 = i;
                        obtainMessage.sendToTarget();
                        ex6 ex6Var = x05Var2.e;
                        if (ex6Var != null) {
                            ex6Var.h(i);
                            x05Var2.e.d();
                        }
                        if (!hashMap.isEmpty()) {
                            for (ex6 ex6Var2 : hashMap.values()) {
                                ex6Var2.h(i);
                                ex6Var2.d();
                            }
                            hashMap.clear();
                        }
                        x05Var2.e = null;
                    }
                }
                x05 x05Var3 = (x05) weakReference.get();
                if (x05Var3 != null) {
                    nx6 nx6Var2 = (nx6) this.h;
                    x05Var3.d = nx6Var2;
                    x05Var3.e = (ex6) this.e;
                    nx6 nx6Var3 = (nx6) this.n;
                    u05 u05Var = x05Var3.a;
                    if (nx6Var3 == null) {
                        Message obtainMessage2 = u05Var.obtainMessage(262, new pz7(nx6Var, nx6Var2));
                        obtainMessage2.arg1 = i;
                        obtainMessage2.sendToTarget();
                    } else {
                        Message obtainMessage3 = u05Var.obtainMessage(264, new pz7(nx6Var3, nx6Var2));
                        obtainMessage3.arg1 = i;
                        obtainMessage3.sendToTarget();
                    }
                    x05Var3.b.clear();
                    x05Var3.g();
                    x05Var3.l();
                    ArrayList arrayList = (ArrayList) this.r;
                    if (arrayList != null) {
                        x05Var3.d.n(arrayList);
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
        o89 o89Var;
        r99 r99Var;
        long j;
        HashMap hashMap = (HashMap) this.w;
        SparseArray sparseArray = (SparseArray) this.s;
        a66 a66Var = (a66) this.f;
        l99 l99Var = (l99) this.e;
        if (!l99Var.W1) {
            if (l99Var.getItemAnimator() != null) {
                if (z2) {
                    w99 itemAnimator = l99Var.getItemAnimator();
                    l89 l89Var = new l89(this, i, i2, z);
                    if (!itemAnimator.k()) {
                        k(i, i2, z, false);
                    } else {
                        itemAnimator.b.add(l89Var);
                        return;
                    }
                } else if (l99Var.getItemAnimator().k()) {
                    return;
                }
            }
            if (this.b == -1) {
                a66Var.h1(i, i2, z);
                return;
            }
            int childCount = l99Var.getChildCount();
            if (childCount != 0 && l99Var.getVisibility() == 0 && ce7.e1().getBoolean("view_animations", true)) {
                if (this.b == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                l99Var.setScrollEnabled(false);
                ArrayList arrayList = new ArrayList();
                sparseArray.clear();
                r99 adapter = l99Var.getAdapter();
                hashMap.clear();
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = l99Var.getChildAt(i3);
                    arrayList.add(childAt);
                    a66Var.getClass();
                    sparseArray.put(y99.G(childAt), childAt);
                    if (adapter != null && (adapter.b || this.c)) {
                        if (this.c) {
                            int b = ((z99) childAt.getLayoutParams()).a.b();
                            if (b < 0) {
                                r99Var = adapter;
                                i3++;
                                adapter = r99Var;
                            } else {
                                r99Var = adapter;
                                j = adapter.c(b);
                            }
                        } else {
                            r99Var = adapter;
                            j = ((z99) childAt.getLayoutParams()).a.e;
                        }
                        hashMap.put(Long.valueOf(j), childAt);
                    } else {
                        r99Var = adapter;
                    }
                    if (childAt instanceof ol5) {
                        ((ol5) childAt).b(true, true);
                    }
                    i3++;
                    adapter = r99Var;
                }
                r99 r99Var2 = adapter;
                l99Var.F0();
                l99Var.s0();
                ha haVar = l99Var.d;
                haVar.l((ArrayList) haVar.d);
                haVar.l((ArrayList) haVar.e);
                haVar.b = 0;
                wh2 wh2Var = l99Var.b;
                r99 r99Var3 = l99Var.x;
                wh2Var.e(r99Var3, r99Var3);
                l99Var.v0.f = true;
                l99Var.e.j0();
                wh2Var.m();
                if (r99Var2 instanceof o89) {
                    o89Var = (o89) r99Var2;
                } else {
                    o89Var = null;
                }
                o89 o89Var2 = o89Var;
                a66Var.h1(i, i2, z);
                if (r99Var2 != null) {
                    r99Var2.f();
                }
                l99Var.F0();
                l99Var.setVerticalScrollBarEnabled(false);
                a0f a0fVar = (a0f) this.r;
                if (a0fVar != null) {
                    a0fVar.c();
                }
                l99Var.W1 = true;
                if (o89Var2 != null) {
                    o89Var2.c = true;
                    o89Var2.d = false;
                    o89Var2.e.clear();
                    o89Var2.f.clear();
                }
                l99Var.addOnLayoutChangeListener(new n89(this, r99Var2, arrayList, z3, o89Var2));
                return;
            }
            a66Var.h1(i, i2, z);
        }
    }

    public void l(int i) {
        this.b = i;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        m05 m05Var = ((eg0) this.f).e;
        if (m05Var != null) {
            m05Var.k(f);
        }
    }

    public lx6(l99 l99Var, a66 a66Var) {
        this.a = (byte) 1;
        this.s = new SparseArray();
        this.w = new HashMap();
        this.e = l99Var;
        this.f = a66Var;
    }

    public lx6(foa foaVar, eg0 eg0Var, kqb kqbVar) {
        this.a = (byte) 2;
        this.b = 0;
        this.s = new int[2];
        this.w = new Rect();
        this.e = foaVar;
        this.f = eg0Var;
        this.h = kqbVar;
        this.n = awd.l(kqbVar);
    }
}
