package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class e5b extends LinearLayout implements as7 {
    public final int a;
    public final woc b;
    public final d5b c;
    public final FrameLayout d;
    public final nqa e;
    public final long f;

    public e5b(Context context, int i, boolean z, long j, int i2, stb stbVar, nqa nqaVar) {
        super(context);
        woc qc9Var;
        qc9 qc9Var2;
        int i3;
        this.e = nqaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (nqaVar == null) {
            qc9Var = new woc(context, null);
        } else {
            qc9Var = new qc9(context, stbVar, nqaVar);
        }
        woc wocVar = qc9Var;
        this.b = wocVar;
        d5b d5bVar = new d5b(context, i, z, j, i2, stbVar);
        this.c = d5bVar;
        if (nqaVar == null) {
            qc9Var2 = null;
        } else {
            qc9Var2 = (qc9) wocVar;
        }
        d5bVar.g = qc9Var2;
        wocVar.setAdapter(d5bVar);
        if (nqaVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View k = wocVar.k(i3, true);
        View view = new View(context);
        uub.h(wtb.d7, stbVar, view);
        if (nqaVar == null) {
            this.d = null;
            addView(k, sye.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(sye.z(-1.0f), sye.z(1.0f / pl.p)));
            setBackgroundColor(wtb.v0(wtb.h5, stbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
            frameLayout.addView(k, sye.e(-1, 48, 48));
        }
        addView(wocVar, sye.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        woc wocVar = this.b;
        nqa nqaVar = this.e;
        d5b d5bVar = this.c;
        if (nqaVar == null) {
            d5bVar.i();
            wocVar.l(z);
            return;
        }
        ArrayList arrayList = d5bVar.i;
        ArrayList arrayList2 = d5bVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((cec) arrayList.get(i3)).A;
        }
        View currentView = wocVar.getCurrentView();
        if (currentView instanceof c5b) {
            i = ((c5b) currentView).d;
        } else {
            i = 0;
        }
        d5bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((cec) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            wocVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((cec) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            wocVar.setPosition(i6);
            wocVar.I();
            wocVar.l(false);
            nqaVar.s();
        } else if (!z) {
            wocVar.l(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.A3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == es7.E3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public mc9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof c5b)) {
            return null;
        }
        return ((c5b) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public woc getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        es7 f = es7.f(this.a);
        if (this.f == 0) {
            i = es7.A3;
        } else {
            i = es7.E3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        es7 f = es7.f(this.a);
        if (this.f == 0) {
            i = es7.A3;
        } else {
            i = es7.E3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(f25 f25Var) {
        View[] viewPages;
        if (f25Var != null) {
            d5b d5bVar = this.c;
            if (d5bVar.h != f25Var) {
                d5bVar.h = f25Var;
                woc wocVar = this.b;
                f25Var.c(wocVar);
                for (View view : wocVar.getViewPages()) {
                    if (view instanceof c5b) {
                        f25Var.b(((c5b) view).a);
                    }
                }
            }
        }
    }
}
