package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class b7b extends LinearLayout implements ut7 {
    public final int a;
    public final tqc b;
    public final a7b c;
    public final FrameLayout d;
    public final gsa e;
    public final long f;

    public b7b(Context context, int i, boolean z, long j, int i2, nvb nvbVar, gsa gsaVar) {
        super(context);
        tqc fe9Var;
        fe9 fe9Var2;
        int i3;
        this.e = gsaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (gsaVar == null) {
            fe9Var = new tqc(context, null);
        } else {
            fe9Var = new fe9(context, nvbVar, gsaVar);
        }
        tqc tqcVar = fe9Var;
        this.b = tqcVar;
        a7b a7bVar = new a7b(context, i, z, j, i2, nvbVar);
        this.c = a7bVar;
        if (gsaVar == null) {
            fe9Var2 = null;
        } else {
            fe9Var2 = (fe9) tqcVar;
        }
        a7bVar.g = fe9Var2;
        tqcVar.setAdapter(a7bVar);
        if (gsaVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View k = tqcVar.k(i3, true);
        View view = new View(context);
        qwb.h(svb.d7, nvbVar, view);
        if (gsaVar == null) {
            this.d = null;
            addView(k, n0f.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(n0f.z(-1.0f), n0f.z(1.0f / ul.p)));
            setBackgroundColor(svb.w0(svb.h5, nvbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
            frameLayout.addView(k, n0f.e(-1, 48, 48));
        }
        addView(tqcVar, n0f.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        tqc tqcVar = this.b;
        gsa gsaVar = this.e;
        a7b a7bVar = this.c;
        if (gsaVar == null) {
            a7bVar.i();
            tqcVar.l(z);
            return;
        }
        ArrayList arrayList = a7bVar.i;
        ArrayList arrayList2 = a7bVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((yfc) arrayList.get(i3)).A;
        }
        View currentView = tqcVar.getCurrentView();
        if (currentView instanceof z6b) {
            i = ((z6b) currentView).d;
        } else {
            i = 0;
        }
        a7bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((yfc) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            tqcVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((yfc) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            tqcVar.setPosition(i6);
            tqcVar.J();
            tqcVar.l(false);
            gsaVar.s();
        } else if (!z) {
            tqcVar.l(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.C3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == yt7.G3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public ce9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof z6b)) {
            return null;
        }
        return ((z6b) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public tqc getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        yt7 f = yt7.f(this.a);
        if (this.f == 0) {
            i = yt7.C3;
        } else {
            i = yt7.G3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        yt7 f = yt7.f(this.a);
        if (this.f == 0) {
            i = yt7.C3;
        } else {
            i = yt7.G3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(t25 t25Var) {
        View[] viewPages;
        if (t25Var != null) {
            a7b a7bVar = this.c;
            if (a7bVar.h != t25Var) {
                a7bVar.h = t25Var;
                tqc tqcVar = this.b;
                t25Var.c(tqcVar);
                for (View view : tqcVar.getViewPages()) {
                    if (view instanceof z6b) {
                        t25Var.b(((z6b) view).a);
                    }
                }
            }
        }
    }
}
