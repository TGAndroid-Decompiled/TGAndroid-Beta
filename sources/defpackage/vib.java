package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class vib extends LinearLayout implements a38 {
    public final int a;
    public final fpe b;
    public final uib c;
    public final FrameLayout d;
    public final k3b e;
    public final long f;

    public vib(Context context, int i, boolean z, long j, int i2, krd krdVar, k3b k3bVar) {
        super(context);
        fpe ro9Var;
        ro9 ro9Var2;
        int i3;
        this.e = k3bVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (k3bVar == null) {
            ro9Var = new fpe(context, null);
        } else {
            ro9Var = new ro9(context, krdVar, k3bVar);
        }
        fpe fpeVar = ro9Var;
        this.b = fpeVar;
        uib uibVar = new uib(context, i, z, j, i2, krdVar);
        this.c = uibVar;
        if (k3bVar == null) {
            ro9Var2 = null;
        } else {
            ro9Var2 = (ro9) fpeVar;
        }
        uibVar.g = ro9Var2;
        fpeVar.setAdapter(uibVar);
        if (k3bVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View k = fpeVar.k(i3, true);
        View view = new View(context);
        qsd.h(ord.X6, krdVar, view);
        if (k3bVar == null) {
            this.d = null;
            addView(k, tzg.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(tzg.z(-1.0f), tzg.z(1.0f / an.p)));
            setBackgroundColor(ord.u0(ord.b5, krdVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(an.M(4.0f), an.M(4.0f), an.M(4.0f), an.M(4.0f));
            frameLayout.addView(k, tzg.e(-1, 48, 48));
        }
        addView(fpeVar, tzg.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        fpe fpeVar = this.b;
        k3b k3bVar = this.e;
        uib uibVar = this.c;
        if (k3bVar == null) {
            uibVar.i();
            fpeVar.m(z);
            return;
        }
        ArrayList arrayList = uibVar.i;
        ArrayList arrayList2 = uibVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((lce) arrayList.get(i3)).A;
        }
        View currentView = fpeVar.getCurrentView();
        if (currentView instanceof tib) {
            i = ((tib) currentView).d;
        } else {
            i = 0;
        }
        uibVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((lce) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            fpeVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((lce) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            fpeVar.setPosition(i6);
            fpeVar.J();
            fpeVar.m(false);
            k3bVar.s();
        } else if (!z) {
            fpeVar.m(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.F3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == e38.J3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public oo9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof tib)) {
            return null;
        }
        return ((tib) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public fpe getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        e38 f = e38.f(this.a);
        if (this.f == 0) {
            i = e38.F3;
        } else {
            i = e38.J3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        e38 f = e38.f(this.a);
        if (this.f == 0) {
            i = e38.F3;
        } else {
            i = e38.J3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(ea5 ea5Var) {
        View[] viewPages;
        if (ea5Var != null) {
            uib uibVar = this.c;
            if (uibVar.h != ea5Var) {
                uibVar.h = ea5Var;
                fpe fpeVar = this.b;
                ea5Var.c(fpeVar);
                for (View view : fpeVar.getViewPages()) {
                    if (view instanceof tib) {
                        ea5Var.b(((tib) view).a);
                    }
                }
            }
        }
    }
}
