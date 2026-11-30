package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class a2b extends LinearLayout implements ap7 {
    public final int a;
    public final mlc b;
    public final z1b c;
    public final FrameLayout d;
    public final ina e;
    public final long f;

    public a2b(Context context, int i, boolean z, long j, int i2, kqb kqbVar, ina inaVar) {
        super(context);
        mlc p99Var;
        p99 p99Var2;
        int i3;
        this.e = inaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (inaVar == null) {
            p99Var = new mlc(context, null);
        } else {
            p99Var = new p99(context, kqbVar, inaVar);
        }
        mlc mlcVar = p99Var;
        this.b = mlcVar;
        z1b z1bVar = new z1b(context, i, z, j, i2, kqbVar);
        this.c = z1bVar;
        if (inaVar == null) {
            p99Var2 = null;
        } else {
            p99Var2 = (p99) mlcVar;
        }
        z1bVar.g = p99Var2;
        mlcVar.setAdapter(z1bVar);
        if (inaVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View l = mlcVar.l(i3, true);
        View view = new View(context);
        nrb.h(pqb.d7, kqbVar, view);
        if (inaVar == null) {
            this.d = null;
            addView(l, que.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(que.z(-1.0f), que.z(1.0f / gl.p)));
            setBackgroundColor(pqb.v0(pqb.h5, kqbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
            frameLayout.addView(l, que.e(-1, 48, 48));
        }
        addView(mlcVar, que.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        mlc mlcVar = this.b;
        ina inaVar = this.e;
        z1b z1bVar = this.c;
        if (inaVar == null) {
            z1bVar.i();
            mlcVar.m(z);
            return;
        }
        ArrayList arrayList = z1bVar.i;
        ArrayList arrayList2 = z1bVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((tac) arrayList.get(i3)).A;
        }
        View currentView = mlcVar.getCurrentView();
        if (currentView instanceof y1b) {
            i = ((y1b) currentView).d;
        } else {
            i = 0;
        }
        z1bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((tac) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            mlcVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((tac) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            mlcVar.setPosition(i6);
            mlcVar.K();
            mlcVar.m(false);
            inaVar.s();
        } else if (!z) {
            mlcVar.m(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.B3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == ep7.F3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public l99 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof y1b)) {
            return null;
        }
        return ((y1b) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public mlc getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        ep7 f = ep7.f(this.a);
        if (this.f == 0) {
            i = ep7.B3;
        } else {
            i = ep7.F3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        ep7 f = ep7.f(this.a);
        if (this.f == 0) {
            i = ep7.B3;
        } else {
            i = ep7.F3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(sz4 sz4Var) {
        View[] viewPages;
        if (sz4Var != null) {
            z1b z1bVar = this.c;
            if (z1bVar.h != sz4Var) {
                z1bVar.h = sz4Var;
                mlc mlcVar = this.b;
                sz4Var.c(mlcVar);
                for (View view : mlcVar.getViewPages()) {
                    if (view instanceof y1b) {
                        sz4Var.b(((y1b) view).a);
                    }
                }
            }
        }
    }
}
