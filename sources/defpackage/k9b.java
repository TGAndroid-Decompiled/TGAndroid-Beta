package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class k9b extends LinearLayout implements ax7 {
    public final int a;
    public final qjf b;
    public final j9b c;
    public final FrameLayout d;
    public final fua e;
    public final long f;

    public k9b(Context context, int i, boolean z, long j, int i2, ule uleVar, fua fuaVar) {
        super(context);
        qjf eh9Var;
        eh9 eh9Var2;
        int i3;
        this.e = fuaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (fuaVar == null) {
            eh9Var = new qjf(context, null);
        } else {
            eh9Var = new eh9(context, uleVar, fuaVar);
        }
        qjf qjfVar = eh9Var;
        this.b = qjfVar;
        j9b j9bVar = new j9b(context, i, z, j, i2, uleVar);
        this.c = j9bVar;
        if (fuaVar == null) {
            eh9Var2 = null;
        } else {
            eh9Var2 = (eh9) qjfVar;
        }
        j9bVar.g = eh9Var2;
        qjfVar.setAdapter(j9bVar);
        if (fuaVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View l = qjfVar.l(i3, true);
        View view = new View(context);
        ane.h(yle.X6, uleVar, view);
        if (fuaVar == null) {
            this.d = null;
            addView(l, euh.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(euh.z(-1.0f), euh.z(1.0f / nm.p)));
            setBackgroundColor(yle.u0(yle.b5, uleVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
            frameLayout.addView(l, euh.e(-1, 48, 48));
        }
        addView(qjfVar, euh.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        qjf qjfVar = this.b;
        fua fuaVar = this.e;
        j9b j9bVar = this.c;
        if (fuaVar == null) {
            j9bVar.i();
            qjfVar.n(z);
            return;
        }
        ArrayList arrayList = j9bVar.i;
        ArrayList arrayList2 = j9bVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((v6f) arrayList.get(i3)).A;
        }
        View currentView = qjfVar.getCurrentView();
        if (currentView instanceof i9b) {
            i = ((i9b) currentView).d;
        } else {
            i = 0;
        }
        j9bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((v6f) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            qjfVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((v6f) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            qjfVar.setPosition(i6);
            qjfVar.J();
            qjfVar.n(false);
            fuaVar.s();
        } else if (!z) {
            qjfVar.n(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.F3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == ex7.J3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public ch9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof i9b)) {
            return null;
        }
        return ((i9b) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public qjf getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        ex7 f = ex7.f(this.a);
        if (this.f == 0) {
            i = ex7.F3;
        } else {
            i = ex7.J3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        ex7 f = ex7.f(this.a);
        if (this.f == 0) {
            i = ex7.F3;
        } else {
            i = ex7.J3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(d65 d65Var) {
        View[] viewPages;
        if (d65Var != null) {
            j9b j9bVar = this.c;
            if (j9bVar.h != d65Var) {
                j9bVar.h = d65Var;
                qjf qjfVar = this.b;
                d65Var.c(qjfVar);
                for (View view : qjfVar.getViewPages()) {
                    if (view instanceof i9b) {
                        d65Var.b(((i9b) view).a);
                    }
                }
            }
        }
    }
}
