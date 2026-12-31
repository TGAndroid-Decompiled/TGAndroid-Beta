package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class m2b extends LinearLayout implements ss7 {
    public final int a;
    public final urf b;
    public final l2b c;
    public final FrameLayout d;
    public final ona e;
    public final long f;

    public m2b(Context context, int i, boolean z, long j, int i2, wue wueVar, ona onaVar) {
        super(context);
        urf tb9Var;
        tb9 tb9Var2;
        int i3;
        this.e = onaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (onaVar == null) {
            tb9Var = new urf(context, null);
        } else {
            tb9Var = new tb9(context, wueVar, onaVar);
        }
        urf urfVar = tb9Var;
        this.b = urfVar;
        l2b l2bVar = new l2b(context, i, z, j, i2, wueVar);
        this.c = l2bVar;
        if (onaVar == null) {
            tb9Var2 = null;
        } else {
            tb9Var2 = (tb9) urfVar;
        }
        l2bVar.g = tb9Var2;
        urfVar.setAdapter(l2bVar);
        if (onaVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View k = urfVar.k(i3, true);
        View view = new View(context);
        bwe.h(ave.X6, wueVar, view);
        if (onaVar == null) {
            this.d = null;
            addView(k, g2i.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(g2i.z(-1.0f), g2i.z(1.0f / pm.p)));
            setBackgroundColor(ave.u0(ave.b5, wueVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(pm.M(4.0f), pm.M(4.0f), pm.M(4.0f), pm.M(4.0f));
            frameLayout.addView(k, g2i.e(-1, 48, 48));
        }
        addView(urfVar, g2i.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        urf urfVar = this.b;
        ona onaVar = this.e;
        l2b l2bVar = this.c;
        if (onaVar == null) {
            l2bVar.i();
            urfVar.l(z);
            return;
        }
        ArrayList arrayList = l2bVar.i;
        ArrayList arrayList2 = l2bVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((aff) arrayList.get(i3)).A;
        }
        View currentView = urfVar.getCurrentView();
        if (currentView instanceof k2b) {
            i = ((k2b) currentView).d;
        } else {
            i = 0;
        }
        l2bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((aff) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            urfVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((aff) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            urfVar.setPosition(i6);
            urfVar.I();
            urfVar.l(false);
            onaVar.s();
        } else if (!z) {
            urfVar.l(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.F3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == ws7.J3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public rb9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof k2b)) {
            return null;
        }
        return ((k2b) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public urf getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        ws7 f = ws7.f(this.a);
        if (this.f == 0) {
            i = ws7.F3;
        } else {
            i = ws7.J3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        ws7 f = ws7.f(this.a);
        if (this.f == 0) {
            i = ws7.F3;
        } else {
            i = ws7.J3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(j35 j35Var) {
        View[] viewPages;
        if (j35Var != null) {
            l2b l2bVar = this.c;
            if (l2bVar.h != j35Var) {
                l2bVar.h = j35Var;
                urf urfVar = this.b;
                j35Var.c(urfVar);
                for (View view : urfVar.getViewPages()) {
                    if (view instanceof k2b) {
                        j35Var.b(((k2b) view).a);
                    }
                }
            }
        }
    }
}
