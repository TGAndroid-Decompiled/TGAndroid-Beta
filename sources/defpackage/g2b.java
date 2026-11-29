package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class g2b extends LinearLayout implements kp7 {
    public final int a;
    public final xlc b;
    public final f2b c;
    public final FrameLayout d;
    public final rna e;
    public final long f;

    public g2b(Context context, int i, boolean z, long j, int i2, wqb wqbVar, rna rnaVar) {
        super(context);
        xlc y99Var;
        y99 y99Var2;
        int i3;
        this.e = rnaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (rnaVar == null) {
            y99Var = new xlc(context, null);
        } else {
            y99Var = new y99(context, wqbVar, rnaVar);
        }
        xlc xlcVar = y99Var;
        this.b = xlcVar;
        f2b f2bVar = new f2b(context, i, z, j, i2, wqbVar);
        this.c = f2bVar;
        if (rnaVar == null) {
            y99Var2 = null;
        } else {
            y99Var2 = (y99) xlcVar;
        }
        f2bVar.g = y99Var2;
        xlcVar.setAdapter(f2bVar);
        if (rnaVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View l = xlcVar.l(i3, true);
        View view = new View(context);
        asb.h(brb.d7, wqbVar, view);
        if (rnaVar == null) {
            this.d = null;
            addView(l, dve.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(dve.z(-1.0f), dve.z(1.0f / hm.p)));
            setBackgroundColor(brb.v0(brb.h5, wqbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
            frameLayout.addView(l, dve.e(-1, 48, 48));
        }
        addView(xlcVar, dve.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        xlc xlcVar = this.b;
        rna rnaVar = this.e;
        f2b f2bVar = this.c;
        if (rnaVar == null) {
            f2bVar.i();
            xlcVar.m(z);
            return;
        }
        ArrayList arrayList = f2bVar.i;
        ArrayList arrayList2 = f2bVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((ebc) arrayList.get(i3)).A;
        }
        View currentView = xlcVar.getCurrentView();
        if (currentView instanceof e2b) {
            i = ((e2b) currentView).d;
        } else {
            i = 0;
        }
        f2bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((ebc) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            xlcVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((ebc) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            xlcVar.setPosition(i6);
            xlcVar.K();
            xlcVar.m(false);
            rnaVar.s();
        } else if (!z) {
            xlcVar.m(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.A3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == op7.E3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public u99 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof e2b)) {
            return null;
        }
        return ((e2b) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public xlc getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        op7 f = op7.f(this.a);
        if (this.f == 0) {
            i = op7.A3;
        } else {
            i = op7.E3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        op7 f = op7.f(this.a);
        if (this.f == 0) {
            i = op7.A3;
        } else {
            i = op7.E3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(o05 o05Var) {
        View[] viewPages;
        if (o05Var != null) {
            f2b f2bVar = this.c;
            if (f2bVar.h != o05Var) {
                f2bVar.h = o05Var;
                xlc xlcVar = this.b;
                o05Var.c(xlcVar);
                for (View view : xlcVar.getViewPages()) {
                    if (view instanceof e2b) {
                        o05Var.b(((e2b) view).a);
                    }
                }
            }
        }
    }
}
