package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class k4b extends LinearLayout implements jr7 {
    public final int a;
    public final xnc b;
    public final j4b c;
    public final FrameLayout d;
    public final wpa e;
    public final long f;

    public k4b(Context context, int i, boolean z, long j, int i2, ysb ysbVar, wpa wpaVar) {
        super(context);
        xnc yb9Var;
        yb9 yb9Var2;
        int i3;
        this.e = wpaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (wpaVar == null) {
            yb9Var = new xnc(context, null);
        } else {
            yb9Var = new yb9(context, ysbVar, wpaVar);
        }
        xnc xncVar = yb9Var;
        this.b = xncVar;
        j4b j4bVar = new j4b(context, i, z, j, i2, ysbVar);
        this.c = j4bVar;
        if (wpaVar == null) {
            yb9Var2 = null;
        } else {
            yb9Var2 = (yb9) xncVar;
        }
        j4bVar.g = yb9Var2;
        xncVar.setAdapter(j4bVar);
        if (wpaVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View k = xncVar.k(i3, true);
        View view = new View(context);
        aub.h(ctb.d7, ysbVar, view);
        if (wpaVar == null) {
            this.d = null;
            addView(k, uxe.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(uxe.z(-1.0f), uxe.z(1.0f / gl.p)));
            setBackgroundColor(ctb.v0(ctb.h5, ysbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
            frameLayout.addView(k, uxe.e(-1, 48, 48));
        }
        addView(xncVar, uxe.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        xnc xncVar = this.b;
        wpa wpaVar = this.e;
        j4b j4bVar = this.c;
        if (wpaVar == null) {
            j4bVar.i();
            xncVar.l(z);
            return;
        }
        ArrayList arrayList = j4bVar.i;
        ArrayList arrayList2 = j4bVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((fdc) arrayList.get(i3)).A;
        }
        View currentView = xncVar.getCurrentView();
        if (currentView instanceof i4b) {
            i = ((i4b) currentView).d;
        } else {
            i = 0;
        }
        j4bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((fdc) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            xncVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((fdc) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            xncVar.setPosition(i6);
            xncVar.J();
            xncVar.l(false);
            wpaVar.s();
        } else if (!z) {
            xncVar.l(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = nr7.A3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == nr7.E3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public tb9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof i4b)) {
            return null;
        }
        return ((i4b) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public xnc getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        nr7 f = nr7.f(this.a);
        if (this.f == 0) {
            i = nr7.A3;
        } else {
            i = nr7.E3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        nr7 f = nr7.f(this.a);
        if (this.f == 0) {
            i = nr7.A3;
        } else {
            i = nr7.E3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(k15 k15Var) {
        View[] viewPages;
        if (k15Var != null) {
            j4b j4bVar = this.c;
            if (j4bVar.h != k15Var) {
                j4bVar.h = k15Var;
                xnc xncVar = this.b;
                k15Var.c(xncVar);
                for (View view : xncVar.getViewPages()) {
                    if (view instanceof i4b) {
                        k15Var.b(((i4b) view).a);
                    }
                }
            }
        }
    }
}
