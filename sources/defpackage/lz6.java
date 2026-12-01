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
public class lz6 implements t57 {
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

    public lz6(q25 q25Var, nz6 nz6Var, ez6 ez6Var, int i, nz6 nz6Var2, ArrayList arrayList) {
        this.a = (byte) 0;
        this.w = null;
        this.c = false;
        this.d = false;
        this.s = new WeakReference(q25Var);
        this.h = nz6Var;
        this.e = ez6Var;
        this.b = i;
        this.f = q25Var.d;
        this.n = nz6Var2;
        this.r = arrayList != null ? new ArrayList(arrayList) : null;
        q25Var.a.postDelayed(new kz6(this, (byte) 1), 15000L);
    }

    @Override
    public final boolean a() {
        return false;
    }

    @Override
    public final void b(tqa tqaVar, r7 r7Var) {
        boolean z;
        if (tqaVar != null) {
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
                ez6 ez6Var = (ez6) obj;
                if (!this.c && !this.d) {
                    this.d = true;
                    if (ez6Var != null) {
                        ez6Var.h(0);
                        ez6Var.d();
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
                tb9 tb9Var = (tb9) obj;
                tb9Var.setVerticalScrollBarEnabled(true);
                tb9Var.W1 = false;
                bc9 adapter = tb9Var.getAdapter();
                if (adapter instanceof va9) {
                    ((va9) adapter).E();
                }
                this.h = null;
                int childCount = tb9Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = tb9Var.getChildAt(i);
                    childAt.setTranslationY(0.0f);
                    if (childAt instanceof qn5) {
                        ((qn5) childAt).b(false, false);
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
    public final ysb getMenuResourcesProvider() {
        return (ysb) this.h;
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
    public final tqa getOpenMenuOverlay() {
        if (this.c) {
            return (tqa) this.e;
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
    public final ul0 k(tqa tqaVar) {
        ul0 c = ((pg0) this.f).d.c(tqaVar, null, false);
        c.q((zl0) this.n);
        yo8.r(c, gl.M(21.0f), 6.0f);
        return c;
    }

    @Override
    public final boolean l() {
        return false;
    }

    public final void m() {
        ja1 ja1Var;
        nz6 nz6Var = (nz6) this.f;
        int i = this.b;
        WeakReference weakReference = (WeakReference) this.s;
        pz6.b();
        if (!this.c && !this.d) {
            q25 q25Var = (q25) weakReference.get();
            if (q25Var != null && q25Var.g == this && ((ja1Var = (ja1) this.w) == null || !ja1Var.isCancelled())) {
                this.c = true;
                q25Var.g = null;
                q25 q25Var2 = (q25) weakReference.get();
                if (q25Var2 != null) {
                    HashMap hashMap = q25Var2.b;
                    if (q25Var2.d == nz6Var) {
                        Message obtainMessage = q25Var2.a.obtainMessage(263, nz6Var);
                        obtainMessage.arg1 = i;
                        obtainMessage.sendToTarget();
                        ez6 ez6Var = q25Var2.e;
                        if (ez6Var != null) {
                            ez6Var.h(i);
                            q25Var2.e.d();
                        }
                        if (!hashMap.isEmpty()) {
                            for (ez6 ez6Var2 : hashMap.values()) {
                                ez6Var2.h(i);
                                ez6Var2.d();
                            }
                            hashMap.clear();
                        }
                        q25Var2.e = null;
                    }
                }
                q25 q25Var3 = (q25) weakReference.get();
                if (q25Var3 != null) {
                    nz6 nz6Var2 = (nz6) this.h;
                    q25Var3.d = nz6Var2;
                    q25Var3.e = (ez6) this.e;
                    nz6 nz6Var3 = (nz6) this.n;
                    n25 n25Var = q25Var3.a;
                    if (nz6Var3 == null) {
                        Message obtainMessage2 = n25Var.obtainMessage(262, new a28(nz6Var, nz6Var2));
                        obtainMessage2.arg1 = i;
                        obtainMessage2.sendToTarget();
                    } else {
                        Message obtainMessage3 = n25Var.obtainMessage(264, new a28(nz6Var3, nz6Var2));
                        obtainMessage3.arg1 = i;
                        obtainMessage3.sendToTarget();
                    }
                    q25Var3.b.clear();
                    q25Var3.g();
                    q25Var3.l();
                    ArrayList arrayList = (ArrayList) this.r;
                    if (arrayList != null) {
                        q25Var3.d.n(arrayList);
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
        va9 va9Var;
        bc9 bc9Var;
        long j;
        HashMap hashMap = (HashMap) this.w;
        SparseArray sparseArray = (SparseArray) this.s;
        b86 b86Var = (b86) this.f;
        tb9 tb9Var = (tb9) this.e;
        if (!tb9Var.W1) {
            if (tb9Var.getItemAnimator() != null) {
                if (z2) {
                    gc9 itemAnimator = tb9Var.getItemAnimator();
                    ta9 ta9Var = new ta9(this, i, i2, z);
                    if (!itemAnimator.k()) {
                        n(i, i2, z, false);
                    } else {
                        itemAnimator.b.add(ta9Var);
                        return;
                    }
                } else if (tb9Var.getItemAnimator().k()) {
                    return;
                }
            }
            if (this.b == -1) {
                b86Var.h1(i, i2, z);
                return;
            }
            int childCount = tb9Var.getChildCount();
            if (childCount != 0 && tb9Var.getVisibility() == 0 && fg7.e1().getBoolean("view_animations", true)) {
                if (this.b == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                tb9Var.setScrollEnabled(false);
                ArrayList arrayList = new ArrayList();
                sparseArray.clear();
                bc9 adapter = tb9Var.getAdapter();
                hashMap.clear();
                int i3 = 0;
                while (i3 < childCount) {
                    View childAt = tb9Var.getChildAt(i3);
                    arrayList.add(childAt);
                    b86Var.getClass();
                    sparseArray.put(jc9.G(childAt), childAt);
                    if (adapter != null && (adapter.b || this.c)) {
                        if (this.c) {
                            int b = ((kc9) childAt.getLayoutParams()).a.b();
                            if (b < 0) {
                                bc9Var = adapter;
                                i3++;
                                adapter = bc9Var;
                            } else {
                                bc9Var = adapter;
                                j = adapter.c(b);
                            }
                        } else {
                            bc9Var = adapter;
                            j = ((kc9) childAt.getLayoutParams()).a.e;
                        }
                        hashMap.put(Long.valueOf(j), childAt);
                    } else {
                        bc9Var = adapter;
                    }
                    if (childAt instanceof qn5) {
                        ((qn5) childAt).b(true, true);
                    }
                    i3++;
                    adapter = bc9Var;
                }
                bc9 bc9Var2 = adapter;
                tb9Var.G0();
                tb9Var.s0();
                ha haVar = tb9Var.d;
                haVar.l((ArrayList) haVar.d);
                haVar.l((ArrayList) haVar.e);
                haVar.b = 0;
                qi2 qi2Var = tb9Var.b;
                bc9 bc9Var3 = tb9Var.x;
                qi2Var.e(bc9Var3, bc9Var3);
                tb9Var.v0.f = true;
                tb9Var.e.i0();
                qi2Var.m();
                if (bc9Var2 instanceof va9) {
                    va9Var = (va9) bc9Var2;
                } else {
                    va9Var = null;
                }
                va9 va9Var2 = va9Var;
                b86Var.h1(i, i2, z);
                if (bc9Var2 != null) {
                    bc9Var2.f();
                }
                tb9Var.G0();
                tb9Var.setVerticalScrollBarEnabled(false);
                z2f z2fVar = (z2f) this.r;
                if (z2fVar != null) {
                    z2fVar.c();
                }
                tb9Var.W1 = true;
                if (va9Var2 != null) {
                    va9Var2.c = true;
                    va9Var2.d = false;
                    va9Var2.e.clear();
                    va9Var2.f.clear();
                }
                tb9Var.addOnLayoutChangeListener(new ua9(this, bc9Var2, arrayList, z3, va9Var2));
                return;
            }
            b86Var.h1(i, i2, z);
        }
    }

    public void o(int i) {
        this.b = i;
    }

    @Override
    public final void setMenuGlassFrostedProgress(float f) {
        f25 f25Var = ((pg0) this.f).e;
        if (f25Var != null) {
            f25Var.k(f);
        }
    }

    public lz6(tb9 tb9Var, b86 b86Var) {
        this.a = (byte) 1;
        this.s = new SparseArray();
        this.w = new HashMap();
        this.e = tb9Var;
        this.f = b86Var;
    }

    public lz6(tqa tqaVar, pg0 pg0Var, ysb ysbVar) {
        this.a = (byte) 2;
        this.b = 0;
        this.s = new int[2];
        this.w = new Rect();
        this.e = tqaVar;
        this.f = pg0Var;
        this.h = ysbVar;
        this.n = hzd.l(ysbVar);
    }
}
