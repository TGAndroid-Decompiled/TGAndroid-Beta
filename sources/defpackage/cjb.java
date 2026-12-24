package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class cjb extends LinearLayout implements f38 {
    public final int a;
    public final z5d b;
    public final bjb c;
    public final FrameLayout d;
    public final s3b e;
    public final long f;

    public cjb(Context context, int i, boolean z, long j, int i2, h8c h8cVar, s3b s3bVar) {
        super(context);
        z5d xo9Var;
        xo9 xo9Var2;
        int i3;
        this.e = s3bVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (s3bVar == null) {
            xo9Var = new z5d(context, null);
        } else {
            xo9Var = new xo9(context, h8cVar, s3bVar);
        }
        z5d z5dVar = xo9Var;
        this.b = z5dVar;
        bjb bjbVar = new bjb(context, i, z, j, i2, h8cVar);
        this.c = bjbVar;
        if (s3bVar == null) {
            xo9Var2 = null;
        } else {
            xo9Var2 = (xo9) z5dVar;
        }
        bjbVar.g = xo9Var2;
        z5dVar.setAdapter(bjbVar);
        if (s3bVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View m = z5dVar.m(i3, true);
        View view = new View(context);
        n9c.h(l8c.X6, h8cVar, view);
        if (s3bVar == null) {
            this.d = null;
            addView(m, mgf.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(mgf.z(-1.0f), mgf.z(1.0f / cn.p)));
            setBackgroundColor(l8c.u0(l8c.b5, h8cVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
            frameLayout.addView(m, mgf.e(-1, 48, 48));
        }
        addView(z5dVar, mgf.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        z5d z5dVar = this.b;
        s3b s3bVar = this.e;
        bjb bjbVar = this.c;
        if (s3bVar == null) {
            bjbVar.i();
            z5dVar.n(z);
            return;
        }
        ArrayList arrayList = bjbVar.i;
        ArrayList arrayList2 = bjbVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((htc) arrayList.get(i3)).A;
        }
        View currentView = z5dVar.getCurrentView();
        if (currentView instanceof ajb) {
            i = ((ajb) currentView).d;
        } else {
            i = 0;
        }
        bjbVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((htc) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            z5dVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((htc) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            z5dVar.setPosition(i6);
            z5dVar.J();
            z5dVar.n(false);
            s3bVar.s();
        } else if (!z) {
            z5dVar.n(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.F3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == j38.J3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public uo9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof ajb)) {
            return null;
        }
        return ((ajb) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public z5d getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        j38 f = j38.f(this.a);
        if (this.f == 0) {
            i = j38.F3;
        } else {
            i = j38.J3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        j38 f = j38.f(this.a);
        if (this.f == 0) {
            i = j38.F3;
        } else {
            i = j38.J3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(ka5 ka5Var) {
        View[] viewPages;
        if (ka5Var != null) {
            bjb bjbVar = this.c;
            if (bjbVar.h != ka5Var) {
                bjbVar.h = ka5Var;
                z5d z5dVar = this.b;
                ka5Var.c(z5dVar);
                for (View view : z5dVar.getViewPages()) {
                    if (view instanceof ajb) {
                        ka5Var.b(((ajb) view).a);
                    }
                }
            }
        }
    }
}
