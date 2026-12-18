package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class ehb extends LinearLayout implements r18 {
    public final int a;
    public final p3d b;
    public final dhb c;
    public final FrameLayout d;
    public final e2b e;
    public final long f;

    public ehb(Context context, int i, boolean z, long j, int i2, f6c f6cVar, e2b e2bVar) {
        super(context);
        p3d en9Var;
        en9 en9Var2;
        int i3;
        this.e = e2bVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (e2bVar == null) {
            en9Var = new p3d(context, null);
        } else {
            en9Var = new en9(context, f6cVar, e2bVar);
        }
        p3d p3dVar = en9Var;
        this.b = p3dVar;
        dhb dhbVar = new dhb(context, i, z, j, i2, f6cVar);
        this.c = dhbVar;
        if (e2bVar == null) {
            en9Var2 = null;
        } else {
            en9Var2 = (en9) p3dVar;
        }
        dhbVar.g = en9Var2;
        p3dVar.setAdapter(dhbVar);
        if (e2bVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View n = p3dVar.n(i3, true);
        View view = new View(context);
        m7c.h(j6c.X6, f6cVar, view);
        if (e2bVar == null) {
            this.d = null;
            addView(n, zdf.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(zdf.z(-1.0f), zdf.z(1.0f / cm.p)));
            setBackgroundColor(j6c.u0(j6c.b5, f6cVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
            frameLayout.addView(n, zdf.e(-1, 48, 48));
        }
        addView(p3dVar, zdf.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        p3d p3dVar = this.b;
        e2b e2bVar = this.e;
        dhb dhbVar = this.c;
        if (e2bVar == null) {
            dhbVar.i();
            p3dVar.o(z);
            return;
        }
        ArrayList arrayList = dhbVar.i;
        ArrayList arrayList2 = dhbVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((zqc) arrayList.get(i3)).A;
        }
        View currentView = p3dVar.getCurrentView();
        if (currentView instanceof chb) {
            i = ((chb) currentView).d;
        } else {
            i = 0;
        }
        dhbVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((zqc) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            p3dVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((zqc) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            p3dVar.setPosition(i6);
            p3dVar.J();
            p3dVar.o(false);
            e2bVar.s();
        } else if (!z) {
            p3dVar.o(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.C3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == v18.G3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public bn9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof chb)) {
            return null;
        }
        return ((chb) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public p3d getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        v18 f = v18.f(this.a);
        if (this.f == 0) {
            i = v18.C3;
        } else {
            i = v18.G3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        v18 f = v18.f(this.a);
        if (this.f == 0) {
            i = v18.C3;
        } else {
            i = v18.G3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(b95 b95Var) {
        View[] viewPages;
        if (b95Var != null) {
            dhb dhbVar = this.c;
            if (dhbVar.h != b95Var) {
                dhbVar.h = b95Var;
                p3d p3dVar = this.b;
                b95Var.c(p3dVar);
                for (View view : p3dVar.getViewPages()) {
                    if (view instanceof chb) {
                        b95Var.b(((chb) view).a);
                    }
                }
            }
        }
    }
}
