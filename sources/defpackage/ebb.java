package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class ebb extends LinearLayout implements tw7 {
    public final int a;
    public final owc b;
    public final dbb c;
    public final FrameLayout d;
    public final bwa e;
    public final long f;

    public ebb(Context context, int i, boolean z, long j, int i2, k0c k0cVar, bwa bwaVar) {
        super(context);
        owc ei9Var;
        ei9 ei9Var2;
        int i3;
        this.e = bwaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (bwaVar == null) {
            ei9Var = new owc(context, null);
        } else {
            ei9Var = new ei9(context, k0cVar, bwaVar);
        }
        owc owcVar = ei9Var;
        this.b = owcVar;
        dbb dbbVar = new dbb(context, i, z, j, i2, k0cVar);
        this.c = dbbVar;
        if (bwaVar == null) {
            ei9Var2 = null;
        } else {
            ei9Var2 = (ei9) owcVar;
        }
        dbbVar.g = ei9Var2;
        owcVar.setAdapter(dbbVar);
        if (bwaVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View n = owcVar.n(i3, true);
        View view = new View(context);
        r1c.h(p0c.X6, k0cVar, view);
        if (bwaVar == null) {
            this.d = null;
            addView(n, n6f.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(n6f.z(-1.0f), n6f.z(1.0f / bm.p)));
            setBackgroundColor(p0c.u0(p0c.b5, k0cVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            frameLayout.addView(n, n6f.e(-1, 48, 48));
        }
        addView(owcVar, n6f.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        owc owcVar = this.b;
        bwa bwaVar = this.e;
        dbb dbbVar = this.c;
        if (bwaVar == null) {
            dbbVar.i();
            owcVar.o(z);
            return;
        }
        ArrayList arrayList = dbbVar.i;
        ArrayList arrayList2 = dbbVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((ykc) arrayList.get(i3)).A;
        }
        View currentView = owcVar.getCurrentView();
        if (currentView instanceof cbb) {
            i = ((cbb) currentView).d;
        } else {
            i = 0;
        }
        dbbVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((ykc) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            owcVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((ykc) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            owcVar.setPosition(i6);
            owcVar.J();
            owcVar.o(false);
            bwaVar.s();
        } else if (!z) {
            owcVar.o(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.F3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == xw7.J3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public bi9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof cbb)) {
            return null;
        }
        return ((cbb) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public owc getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        xw7 f = xw7.f(this.a);
        if (this.f == 0) {
            i = xw7.F3;
        } else {
            i = xw7.J3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        xw7 f = xw7.f(this.a);
        if (this.f == 0) {
            i = xw7.F3;
        } else {
            i = xw7.J3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(x45 x45Var) {
        View[] viewPages;
        if (x45Var != null) {
            dbb dbbVar = this.c;
            if (dbbVar.h != x45Var) {
                dbbVar.h = x45Var;
                owc owcVar = this.b;
                x45Var.c(owcVar);
                for (View view : owcVar.getViewPages()) {
                    if (view instanceof cbb) {
                        x45Var.b(((cbb) view).a);
                    }
                }
            }
        }
    }
}
