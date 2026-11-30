package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class g3b extends LinearLayout implements hq7 {
    public final int a;
    public final umc b;
    public final f3b c;
    public final FrameLayout d;
    public final poa e;
    public final long f;

    public g3b(Context context, int i, boolean z, long j, int i2, trb trbVar, poa poaVar) {
        super(context);
        umc va9Var;
        va9 va9Var2;
        int i3;
        this.e = poaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (poaVar == null) {
            va9Var = new umc(context, null);
        } else {
            va9Var = new va9(context, trbVar, poaVar);
        }
        umc umcVar = va9Var;
        this.b = umcVar;
        f3b f3bVar = new f3b(context, i, z, j, i2, trbVar);
        this.c = f3bVar;
        if (poaVar == null) {
            va9Var2 = null;
        } else {
            va9Var2 = (va9) umcVar;
        }
        f3bVar.g = va9Var2;
        umcVar.setAdapter(f3bVar);
        if (poaVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View l = umcVar.l(i3, true);
        View view = new View(context);
        vsb.h(xrb.d7, trbVar, view);
        if (poaVar == null) {
            this.d = null;
            addView(l, rwe.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(rwe.z(-1.0f), rwe.z(1.0f / hl.p)));
            setBackgroundColor(xrb.v0(xrb.h5, trbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(hl.M(4.0f), hl.M(4.0f), hl.M(4.0f), hl.M(4.0f));
            frameLayout.addView(l, rwe.e(-1, 48, 48));
        }
        addView(umcVar, rwe.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        umc umcVar = this.b;
        poa poaVar = this.e;
        f3b f3bVar = this.c;
        if (poaVar == null) {
            f3bVar.i();
            umcVar.m(z);
            return;
        }
        ArrayList arrayList = f3bVar.i;
        ArrayList arrayList2 = f3bVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((acc) arrayList.get(i3)).A;
        }
        View currentView = umcVar.getCurrentView();
        if (currentView instanceof e3b) {
            i = ((e3b) currentView).d;
        } else {
            i = 0;
        }
        f3bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((acc) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            umcVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((acc) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            umcVar.setPosition(i6);
            umcVar.K();
            umcVar.m(false);
            poaVar.s();
        } else if (!z) {
            umcVar.m(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.A3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == lq7.E3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public ra9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof e3b)) {
            return null;
        }
        return ((e3b) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public umc getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        lq7 f = lq7.f(this.a);
        if (this.f == 0) {
            i = lq7.A3;
        } else {
            i = lq7.E3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        lq7 f = lq7.f(this.a);
        if (this.f == 0) {
            i = lq7.A3;
        } else {
            i = lq7.E3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(n05 n05Var) {
        View[] viewPages;
        if (n05Var != null) {
            f3b f3bVar = this.c;
            if (f3bVar.h != n05Var) {
                f3bVar.h = n05Var;
                umc umcVar = this.b;
                n05Var.c(umcVar);
                for (View view : umcVar.getViewPages()) {
                    if (view instanceof e3b) {
                        n05Var.b(((e3b) view).a);
                    }
                }
            }
        }
    }
}
