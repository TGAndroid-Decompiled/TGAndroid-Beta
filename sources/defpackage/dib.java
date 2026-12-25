package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class dib extends LinearLayout implements r28 {
    public final int a;
    public final o4d b;
    public final cib c;
    public final FrameLayout d;
    public final s2b e;
    public final long f;

    public dib(Context context, int i, boolean z, long j, int i2, z6c z6cVar, s2b s2bVar) {
        super(context);
        o4d xn9Var;
        xn9 xn9Var2;
        int i3;
        this.e = s2bVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (s2bVar == null) {
            xn9Var = new o4d(context, null);
        } else {
            xn9Var = new xn9(context, z6cVar, s2bVar);
        }
        o4d o4dVar = xn9Var;
        this.b = o4dVar;
        cib cibVar = new cib(context, i, z, j, i2, z6cVar);
        this.c = cibVar;
        if (s2bVar == null) {
            xn9Var2 = null;
        } else {
            xn9Var2 = (xn9) o4dVar;
        }
        cibVar.g = xn9Var2;
        o4dVar.setAdapter(cibVar);
        if (s2bVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View m = o4dVar.m(i3, true);
        View view = new View(context);
        f8c.h(d7c.X6, z6cVar, view);
        if (s2bVar == null) {
            this.d = null;
            addView(m, eff.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(eff.z(-1.0f), eff.z(1.0f / cn.p)));
            setBackgroundColor(d7c.u0(d7c.b5, z6cVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
            frameLayout.addView(m, eff.e(-1, 48, 48));
        }
        addView(o4dVar, eff.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        o4d o4dVar = this.b;
        s2b s2bVar = this.e;
        cib cibVar = this.c;
        if (s2bVar == null) {
            cibVar.i();
            o4dVar.n(z);
            return;
        }
        ArrayList arrayList = cibVar.i;
        ArrayList arrayList2 = cibVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((yrc) arrayList.get(i3)).A;
        }
        View currentView = o4dVar.getCurrentView();
        if (currentView instanceof bib) {
            i = ((bib) currentView).d;
        } else {
            i = 0;
        }
        cibVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((yrc) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            o4dVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((yrc) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            o4dVar.setPosition(i6);
            o4dVar.J();
            o4dVar.n(false);
            s2bVar.s();
        } else if (!z) {
            o4dVar.n(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.F3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == v28.J3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public un9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof bib)) {
            return null;
        }
        return ((bib) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public o4d getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        v28 f = v28.f(this.a);
        if (this.f == 0) {
            i = v28.F3;
        } else {
            i = v28.J3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        v28 f = v28.f(this.a);
        if (this.f == 0) {
            i = v28.F3;
        } else {
            i = v28.J3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(ia5 ia5Var) {
        View[] viewPages;
        if (ia5Var != null) {
            cib cibVar = this.c;
            if (cibVar.h != ia5Var) {
                cibVar.h = ia5Var;
                o4d o4dVar = this.b;
                ia5Var.c(o4dVar);
                for (View view : o4dVar.getViewPages()) {
                    if (view instanceof bib) {
                        ia5Var.b(((bib) view).a);
                    }
                }
            }
        }
    }
}
