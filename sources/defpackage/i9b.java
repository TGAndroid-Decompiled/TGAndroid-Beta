package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class i9b extends LinearLayout implements nv7 {
    public final int a;
    public final dtc b;
    public final h9b c;
    public final FrameLayout d;
    public final hua e;
    public final long f;

    public i9b(Context context, int i, boolean z, long j, int i2, yxb yxbVar, hua huaVar) {
        super(context);
        dtc gg9Var;
        gg9 gg9Var2;
        int i3;
        this.e = huaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (huaVar == null) {
            gg9Var = new dtc(context, null);
        } else {
            gg9Var = new gg9(context, yxbVar, huaVar);
        }
        dtc dtcVar = gg9Var;
        this.b = dtcVar;
        h9b h9bVar = new h9b(context, i, z, j, i2, yxbVar);
        this.c = h9bVar;
        if (huaVar == null) {
            gg9Var2 = null;
        } else {
            gg9Var2 = (gg9) dtcVar;
        }
        h9bVar.g = gg9Var2;
        dtcVar.setAdapter(h9bVar);
        if (huaVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View l = dtcVar.l(i3, true);
        View view = new View(context);
        ezb.h(cyb.X6, yxbVar, view);
        if (huaVar == null) {
            this.d = null;
            addView(l, h3f.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(h3f.z(-1.0f), h3f.z(1.0f / bm.p)));
            setBackgroundColor(cyb.u0(cyb.b5, yxbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            frameLayout.addView(l, h3f.e(-1, 48, 48));
        }
        addView(dtcVar, h3f.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        dtc dtcVar = this.b;
        hua huaVar = this.e;
        h9b h9bVar = this.c;
        if (huaVar == null) {
            h9bVar.i();
            dtcVar.m(z);
            return;
        }
        ArrayList arrayList = h9bVar.i;
        ArrayList arrayList2 = h9bVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((gic) arrayList.get(i3)).A;
        }
        View currentView = dtcVar.getCurrentView();
        if (currentView instanceof g9b) {
            i = ((g9b) currentView).d;
        } else {
            i = 0;
        }
        h9bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((gic) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            dtcVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((gic) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            dtcVar.setPosition(i6);
            dtcVar.J();
            dtcVar.m(false);
            huaVar.s();
        } else if (!z) {
            dtcVar.m(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.C3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == rv7.G3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public dg9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof g9b)) {
            return null;
        }
        return ((g9b) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public dtc getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        rv7 f = rv7.f(this.a);
        if (this.f == 0) {
            i = rv7.C3;
        } else {
            i = rv7.G3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        rv7 f = rv7.f(this.a);
        if (this.f == 0) {
            i = rv7.C3;
        } else {
            i = rv7.G3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(l45 l45Var) {
        View[] viewPages;
        if (l45Var != null) {
            h9b h9bVar = this.c;
            if (h9bVar.h != l45Var) {
                h9bVar.h = l45Var;
                dtc dtcVar = this.b;
                l45Var.c(dtcVar);
                for (View view : dtcVar.getViewPages()) {
                    if (view instanceof g9b) {
                        l45Var.b(((g9b) view).a);
                    }
                }
            }
        }
    }
}
