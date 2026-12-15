package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class f9b extends LinearLayout implements kv7 {
    public final int a;
    public final vsc b;
    public final e9b c;
    public final FrameLayout d;
    public final eua e;
    public final long f;

    public f9b(Context context, int i, boolean z, long j, int i2, rxb rxbVar, eua euaVar) {
        super(context);
        vsc dg9Var;
        dg9 dg9Var2;
        int i3;
        this.e = euaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (euaVar == null) {
            dg9Var = new vsc(context, null);
        } else {
            dg9Var = new dg9(context, rxbVar, euaVar);
        }
        vsc vscVar = dg9Var;
        this.b = vscVar;
        e9b e9bVar = new e9b(context, i, z, j, i2, rxbVar);
        this.c = e9bVar;
        if (euaVar == null) {
            dg9Var2 = null;
        } else {
            dg9Var2 = (dg9) vscVar;
        }
        e9bVar.g = dg9Var2;
        vscVar.setAdapter(e9bVar);
        if (euaVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View l = vscVar.l(i3, true);
        View view = new View(context);
        xyb.h(vxb.X6, rxbVar, view);
        if (euaVar == null) {
            this.d = null;
            addView(l, x2f.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(x2f.z(-1.0f), x2f.z(1.0f / bm.p)));
            setBackgroundColor(vxb.u0(vxb.b5, rxbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            frameLayout.addView(l, x2f.e(-1, 48, 48));
        }
        addView(vscVar, x2f.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        vsc vscVar = this.b;
        eua euaVar = this.e;
        e9b e9bVar = this.c;
        if (euaVar == null) {
            e9bVar.i();
            vscVar.m(z);
            return;
        }
        ArrayList arrayList = e9bVar.i;
        ArrayList arrayList2 = e9bVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((zhc) arrayList.get(i3)).A;
        }
        View currentView = vscVar.getCurrentView();
        if (currentView instanceof d9b) {
            i = ((d9b) currentView).d;
        } else {
            i = 0;
        }
        e9bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((zhc) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            vscVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((zhc) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            vscVar.setPosition(i6);
            vscVar.J();
            vscVar.m(false);
            euaVar.s();
        } else if (!z) {
            vscVar.m(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ov7.C3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == ov7.G3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public ag9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof d9b)) {
            return null;
        }
        return ((d9b) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public vsc getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        ov7 f = ov7.f(this.a);
        if (this.f == 0) {
            i = ov7.C3;
        } else {
            i = ov7.G3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        ov7 f = ov7.f(this.a);
        if (this.f == 0) {
            i = ov7.C3;
        } else {
            i = ov7.G3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(j45 j45Var) {
        View[] viewPages;
        if (j45Var != null) {
            e9b e9bVar = this.c;
            if (e9bVar.h != j45Var) {
                e9bVar.h = j45Var;
                vsc vscVar = this.b;
                j45Var.c(vscVar);
                for (View view : vscVar.getViewPages()) {
                    if (view instanceof d9b) {
                        j45Var.b(((d9b) view).a);
                    }
                }
            }
        }
    }
}
