package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class l4b extends LinearLayout implements kr7 {
    public final int a;
    public final boc b;
    public final k4b c;
    public final FrameLayout d;
    public final xpa e;
    public final long f;

    public l4b(Context context, int i, boolean z, long j, int i2, atb atbVar, xpa xpaVar) {
        super(context);
        boc zb9Var;
        zb9 zb9Var2;
        int i3;
        this.e = xpaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (xpaVar == null) {
            zb9Var = new boc(context, null);
        } else {
            zb9Var = new zb9(context, atbVar, xpaVar);
        }
        boc bocVar = zb9Var;
        this.b = bocVar;
        k4b k4bVar = new k4b(context, i, z, j, i2, atbVar);
        this.c = k4bVar;
        if (xpaVar == null) {
            zb9Var2 = null;
        } else {
            zb9Var2 = (zb9) bocVar;
        }
        k4bVar.g = zb9Var2;
        bocVar.setAdapter(k4bVar);
        if (xpaVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View k = bocVar.k(i3, true);
        View view = new View(context);
        cub.h(etb.d7, atbVar, view);
        if (xpaVar == null) {
            this.d = null;
            addView(k, vxe.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(vxe.z(-1.0f), vxe.z(1.0f / gl.p)));
            setBackgroundColor(etb.v0(etb.h5, atbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
            frameLayout.addView(k, vxe.e(-1, 48, 48));
        }
        addView(bocVar, vxe.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        boc bocVar = this.b;
        xpa xpaVar = this.e;
        k4b k4bVar = this.c;
        if (xpaVar == null) {
            k4bVar.i();
            bocVar.l(z);
            return;
        }
        ArrayList arrayList = k4bVar.i;
        ArrayList arrayList2 = k4bVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((hdc) arrayList.get(i3)).A;
        }
        View currentView = bocVar.getCurrentView();
        if (currentView instanceof j4b) {
            i = ((j4b) currentView).d;
        } else {
            i = 0;
        }
        k4bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((hdc) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            bocVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((hdc) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            bocVar.setPosition(i6);
            bocVar.J();
            bocVar.l(false);
            xpaVar.s();
        } else if (!z) {
            bocVar.l(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = or7.A3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == or7.E3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public ub9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof j4b)) {
            return null;
        }
        return ((j4b) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public boc getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        or7 f = or7.f(this.a);
        if (this.f == 0) {
            i = or7.A3;
        } else {
            i = or7.E3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        or7 f = or7.f(this.a);
        if (this.f == 0) {
            i = or7.A3;
        } else {
            i = or7.E3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(j15 j15Var) {
        View[] viewPages;
        if (j15Var != null) {
            k4b k4bVar = this.c;
            if (k4bVar.h != j15Var) {
                k4bVar.h = j15Var;
                boc bocVar = this.b;
                j15Var.c(bocVar);
                for (View view : bocVar.getViewPages()) {
                    if (view instanceof j4b) {
                        j15Var.b(((j4b) view).a);
                    }
                }
            }
        }
    }
}
