package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class s6b extends LinearLayout implements nt7 {
    public final int a;
    public final mqc b;
    public final r6b c;
    public final FrameLayout d;
    public final tra e;
    public final long f;

    public s6b(Context context, int i, boolean z, long j, int i2, hvb hvbVar, tra traVar) {
        super(context);
        mqc wd9Var;
        wd9 wd9Var2;
        int i3;
        this.e = traVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (traVar == null) {
            wd9Var = new mqc(context, null);
        } else {
            wd9Var = new wd9(context, hvbVar, traVar);
        }
        mqc mqcVar = wd9Var;
        this.b = mqcVar;
        r6b r6bVar = new r6b(context, i, z, j, i2, hvbVar);
        this.c = r6bVar;
        if (traVar == null) {
            wd9Var2 = null;
        } else {
            wd9Var2 = (wd9) mqcVar;
        }
        r6bVar.g = wd9Var2;
        mqcVar.setAdapter(r6bVar);
        if (traVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View k = mqcVar.k(i3, true);
        View view = new View(context);
        jwb.h(lvb.d7, hvbVar, view);
        if (traVar == null) {
            this.d = null;
            addView(k, j0f.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(j0f.z(-1.0f), j0f.z(1.0f / pl.p)));
            setBackgroundColor(lvb.v0(lvb.h5, hvbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
            frameLayout.addView(k, j0f.e(-1, 48, 48));
        }
        addView(mqcVar, j0f.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        mqc mqcVar = this.b;
        tra traVar = this.e;
        r6b r6bVar = this.c;
        if (traVar == null) {
            r6bVar.i();
            mqcVar.l(z);
            return;
        }
        ArrayList arrayList = r6bVar.i;
        ArrayList arrayList2 = r6bVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((rfc) arrayList.get(i3)).A;
        }
        View currentView = mqcVar.getCurrentView();
        if (currentView instanceof q6b) {
            i = ((q6b) currentView).d;
        } else {
            i = 0;
        }
        r6bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((rfc) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            mqcVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((rfc) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            mqcVar.setPosition(i6);
            mqcVar.I();
            mqcVar.l(false);
            traVar.s();
        } else if (!z) {
            mqcVar.l(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rt7.C3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == rt7.G3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public td9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof q6b)) {
            return null;
        }
        return ((q6b) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public mqc getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        rt7 f = rt7.f(this.a);
        if (this.f == 0) {
            i = rt7.C3;
        } else {
            i = rt7.G3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        rt7 f = rt7.f(this.a);
        if (this.f == 0) {
            i = rt7.C3;
        } else {
            i = rt7.G3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(n25 n25Var) {
        View[] viewPages;
        if (n25Var != null) {
            r6b r6bVar = this.c;
            if (r6bVar.h != n25Var) {
                r6bVar.h = n25Var;
                mqc mqcVar = this.b;
                n25Var.c(mqcVar);
                for (View view : mqcVar.getViewPages()) {
                    if (view instanceof q6b) {
                        n25Var.b(((q6b) view).a);
                    }
                }
            }
        }
    }
}
