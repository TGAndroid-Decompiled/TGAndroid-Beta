package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class r7b extends LinearLayout implements uv7 {
    public final int a;
    public final tff b;
    public final q7b c;
    public final FrameLayout d;
    public final msa e;
    public final long f;

    public r7b(Context context, int i, boolean z, long j, int i2, wie wieVar, msa msaVar) {
        super(context);
        tff mf9Var;
        mf9 mf9Var2;
        int i3;
        this.e = msaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (msaVar == null) {
            mf9Var = new tff(context, null);
        } else {
            mf9Var = new mf9(context, wieVar, msaVar);
        }
        tff tffVar = mf9Var;
        this.b = tffVar;
        q7b q7bVar = new q7b(context, i, z, j, i2, wieVar);
        this.c = q7bVar;
        if (msaVar == null) {
            mf9Var2 = null;
        } else {
            mf9Var2 = (mf9) tffVar;
        }
        q7bVar.g = mf9Var2;
        tffVar.setAdapter(q7bVar);
        if (msaVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View l = tffVar.l(i3, true);
        View view = new View(context);
        cke.h(aje.X6, wieVar, view);
        if (msaVar == null) {
            this.d = null;
            addView(l, nqh.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(nqh.z(-1.0f), nqh.z(1.0f / nm.p)));
            setBackgroundColor(aje.u0(aje.b5, wieVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
            frameLayout.addView(l, nqh.e(-1, 48, 48));
        }
        addView(tffVar, nqh.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        tff tffVar = this.b;
        msa msaVar = this.e;
        q7b q7bVar = this.c;
        if (msaVar == null) {
            q7bVar.i();
            tffVar.n(z);
            return;
        }
        ArrayList arrayList = q7bVar.i;
        ArrayList arrayList2 = q7bVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((d3f) arrayList.get(i3)).A;
        }
        View currentView = tffVar.getCurrentView();
        if (currentView instanceof p7b) {
            i = ((p7b) currentView).d;
        } else {
            i = 0;
        }
        q7bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((d3f) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            tffVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((d3f) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            tffVar.setPosition(i6);
            tffVar.J();
            tffVar.n(false);
            msaVar.s();
        } else if (!z) {
            tffVar.n(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yv7.F3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == yv7.J3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public kf9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof p7b)) {
            return null;
        }
        return ((p7b) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public tff getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        yv7 f = yv7.f(this.a);
        if (this.f == 0) {
            i = yv7.F3;
        } else {
            i = yv7.J3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        yv7 f = yv7.f(this.a);
        if (this.f == 0) {
            i = yv7.F3;
        } else {
            i = yv7.J3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(c65 c65Var) {
        View[] viewPages;
        if (c65Var != null) {
            q7b q7bVar = this.c;
            if (q7bVar.h != c65Var) {
                q7bVar.h = c65Var;
                tff tffVar = this.b;
                c65Var.c(tffVar);
                for (View view : tffVar.getViewPages()) {
                    if (view instanceof p7b) {
                        c65Var.b(((p7b) view).a);
                    }
                }
            }
        }
    }
}
