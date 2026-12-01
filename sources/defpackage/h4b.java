package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class h4b extends LinearLayout implements gr7 {
    public final int a;
    public final unc b;
    public final g4b c;
    public final FrameLayout d;
    public final tpa e;
    public final long f;

    public h4b(Context context, int i, boolean z, long j, int i2, vsb vsbVar, tpa tpaVar) {
        super(context);
        unc vb9Var;
        vb9 vb9Var2;
        int i3;
        this.e = tpaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (tpaVar == null) {
            vb9Var = new unc(context, null);
        } else {
            vb9Var = new vb9(context, vsbVar, tpaVar);
        }
        unc uncVar = vb9Var;
        this.b = uncVar;
        g4b g4bVar = new g4b(context, i, z, j, i2, vsbVar);
        this.c = g4bVar;
        if (tpaVar == null) {
            vb9Var2 = null;
        } else {
            vb9Var2 = (vb9) uncVar;
        }
        g4bVar.g = vb9Var2;
        uncVar.setAdapter(g4bVar);
        if (tpaVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View k = uncVar.k(i3, true);
        View view = new View(context);
        xtb.h(zsb.d7, vsbVar, view);
        if (tpaVar == null) {
            this.d = null;
            addView(k, rxe.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(rxe.z(-1.0f), rxe.z(1.0f / gl.p)));
            setBackgroundColor(zsb.v0(zsb.h5, vsbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
            frameLayout.addView(k, rxe.e(-1, 48, 48));
        }
        addView(uncVar, rxe.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        unc uncVar = this.b;
        tpa tpaVar = this.e;
        g4b g4bVar = this.c;
        if (tpaVar == null) {
            g4bVar.i();
            uncVar.l(z);
            return;
        }
        ArrayList arrayList = g4bVar.i;
        ArrayList arrayList2 = g4bVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((cdc) arrayList.get(i3)).A;
        }
        View currentView = uncVar.getCurrentView();
        if (currentView instanceof f4b) {
            i = ((f4b) currentView).d;
        } else {
            i = 0;
        }
        g4bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((cdc) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            uncVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((cdc) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            uncVar.setPosition(i6);
            uncVar.J();
            uncVar.l(false);
            tpaVar.s();
        } else if (!z) {
            uncVar.l(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = kr7.A3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == kr7.E3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public qb9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof f4b)) {
            return null;
        }
        return ((f4b) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public unc getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        kr7 f = kr7.f(this.a);
        if (this.f == 0) {
            i = kr7.A3;
        } else {
            i = kr7.E3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        kr7 f = kr7.f(this.a);
        if (this.f == 0) {
            i = kr7.A3;
        } else {
            i = kr7.E3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(j15 j15Var) {
        View[] viewPages;
        if (j15Var != null) {
            g4b g4bVar = this.c;
            if (g4bVar.h != j15Var) {
                g4bVar.h = j15Var;
                unc uncVar = this.b;
                j15Var.c(uncVar);
                for (View view : uncVar.getViewPages()) {
                    if (view instanceof f4b) {
                        j15Var.b(((f4b) view).a);
                    }
                }
            }
        }
    }
}
