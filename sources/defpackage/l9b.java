package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class l9b extends LinearLayout implements qv7 {
    public final int a;
    public final htc b;
    public final k9b c;
    public final FrameLayout d;
    public final kua e;
    public final long f;

    public l9b(Context context, int i, boolean z, long j, int i2, cyb cybVar, kua kuaVar) {
        super(context);
        htc jg9Var;
        jg9 jg9Var2;
        int i3;
        this.e = kuaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (kuaVar == null) {
            jg9Var = new htc(context, null);
        } else {
            jg9Var = new jg9(context, cybVar, kuaVar);
        }
        htc htcVar = jg9Var;
        this.b = htcVar;
        k9b k9bVar = new k9b(context, i, z, j, i2, cybVar);
        this.c = k9bVar;
        if (kuaVar == null) {
            jg9Var2 = null;
        } else {
            jg9Var2 = (jg9) htcVar;
        }
        k9bVar.g = jg9Var2;
        htcVar.setAdapter(k9bVar);
        if (kuaVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View l = htcVar.l(i3, true);
        View view = new View(context);
        izb.h(gyb.X6, cybVar, view);
        if (kuaVar == null) {
            this.d = null;
            addView(l, l3f.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(l3f.z(-1.0f), l3f.z(1.0f / bm.p)));
            setBackgroundColor(gyb.u0(gyb.b5, cybVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            frameLayout.addView(l, l3f.e(-1, 48, 48));
        }
        addView(htcVar, l3f.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        htc htcVar = this.b;
        kua kuaVar = this.e;
        k9b k9bVar = this.c;
        if (kuaVar == null) {
            k9bVar.i();
            htcVar.m(z);
            return;
        }
        ArrayList arrayList = k9bVar.i;
        ArrayList arrayList2 = k9bVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((kic) arrayList.get(i3)).A;
        }
        View currentView = htcVar.getCurrentView();
        if (currentView instanceof j9b) {
            i = ((j9b) currentView).d;
        } else {
            i = 0;
        }
        k9bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((kic) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            htcVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((kic) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            htcVar.setPosition(i6);
            htcVar.J();
            htcVar.m(false);
            kuaVar.s();
        } else if (!z) {
            htcVar.m(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = uv7.C3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == uv7.G3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public gg9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof j9b)) {
            return null;
        }
        return ((j9b) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public htc getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        uv7 f = uv7.f(this.a);
        if (this.f == 0) {
            i = uv7.C3;
        } else {
            i = uv7.G3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        uv7 f = uv7.f(this.a);
        if (this.f == 0) {
            i = uv7.C3;
        } else {
            i = uv7.G3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(o45 o45Var) {
        View[] viewPages;
        if (o45Var != null) {
            k9b k9bVar = this.c;
            if (k9bVar.h != o45Var) {
                k9bVar.h = o45Var;
                htc htcVar = this.b;
                o45Var.c(htcVar);
                for (View view : htcVar.getViewPages()) {
                    if (view instanceof j9b) {
                        o45Var.b(((j9b) view).a);
                    }
                }
            }
        }
    }
}
