package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;
public final class utc extends la9 {
    public wa a;
    public wa c;
    public boolean d;
    public boolean e;
    public boolean f;
    public float g;
    public float h;
    public final ytc j;
    public final p62 b = new p62(this);
    public final boc i = new boc(this, (byte) 10);

    public utc(ytc ytcVar) {
        this.j = ytcVar;
    }

    @Override
    public final boolean a(int r7, int r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.utc.a(int, int):boolean");
    }

    public final void b(wa waVar) {
        wa waVar2 = this.c;
        if (waVar2 != null) {
            waVar2.removeCallbacks(this.i);
        }
        this.c = waVar;
        wa waVar3 = this.a;
        if (waVar3 != waVar) {
            p62 p62Var = this.b;
            if (waVar3 != null) {
                ArrayList arrayList = waVar3.x0;
                if (arrayList != null) {
                    arrayList.remove(p62Var);
                }
                this.a.setOnFlingListener(null);
            }
            this.a = waVar;
            if (waVar != null) {
                if (waVar.getOnFlingListener() == null) {
                    this.a.j(p62Var);
                    this.a.setOnFlingListener(this);
                    new Scroller(this.a.getContext(), new DecelerateInterpolator());
                    f();
                    return;
                }
                okb.g("An instance of OnFlingListener already set.");
            }
        }
    }

    public final void c() {
        this.e = false;
        this.f = false;
        this.d = false;
        wa waVar = this.c;
        if (waVar != null) {
            waVar.removeCallbacks(this.i);
        }
    }

    public final View d(ia9 ia9Var) {
        wa waVar;
        if (!this.e && (waVar = this.c) != null && waVar.getScrollState() == 0) {
            ytc ytcVar = this.j;
            scc r0 = ytcVar.r0();
            if ((r0 == null || r0.getScrollState() == 0) && this.d) {
                this.d = false;
                if (ytcVar.t0()) {
                    View m = ia9Var.m(0);
                    View m2 = ia9Var.m(ia9Var.A() - 1);
                    if (m == null) {
                        return m2;
                    }
                    if (m2 == null || Math.abs(new int[]{0, ia9.y(m) - ia9Var.E()}[1]) < Math.abs(new int[]{0, ia9.y(m2) - ia9Var.E()}[1])) {
                        return m;
                    }
                    return m2;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final void e(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            c();
            this.e = true;
            this.g = motionEvent.getX();
            this.h = motionEvent.getY();
        } else if (actionMasked == 3) {
            c();
        } else if (actionMasked == 2 || actionMasked == 1) {
            float abs = Math.abs(motionEvent.getX() - this.g);
            float abs2 = Math.abs(motionEvent.getY() - this.h);
            if (abs2 > ViewConfiguration.get(this.c.getContext()).getScaledTouchSlop() && abs2 > abs * 1.5f) {
                z = true;
            } else {
                z = false;
            }
            this.f = z;
            if (!z) {
                this.d = false;
            }
            if (actionMasked == 1) {
                this.e = false;
            }
        }
    }

    public final void f() {
        ia9 layoutManager;
        View d;
        wa waVar = this.a;
        if (waVar != null && (layoutManager = waVar.getLayoutManager()) != null && (d = d(layoutManager)) != null) {
            int[] iArr = {0, ia9.y(d) - layoutManager.E()};
            int i = iArr[0];
            if (i == 0 && iArr[1] == 0) {
                return;
            }
            this.a.y0(i, iArr[1], null);
        }
    }
}
