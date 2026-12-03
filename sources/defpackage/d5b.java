package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class d5b extends LinearLayout implements zr7 {
    public final int a;
    public final voc b;
    public final c5b c;
    public final FrameLayout d;
    public final mqa e;
    public final long f;

    public d5b(Context context, int i, boolean z, long j, int i2, rtb rtbVar, mqa mqaVar) {
        super(context);
        voc pc9Var;
        pc9 pc9Var2;
        int i3;
        this.e = mqaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (mqaVar == null) {
            pc9Var = new voc(context, null);
        } else {
            pc9Var = new pc9(context, rtbVar, mqaVar);
        }
        voc vocVar = pc9Var;
        this.b = vocVar;
        c5b c5bVar = new c5b(context, i, z, j, i2, rtbVar);
        this.c = c5bVar;
        if (mqaVar == null) {
            pc9Var2 = null;
        } else {
            pc9Var2 = (pc9) vocVar;
        }
        c5bVar.g = pc9Var2;
        vocVar.setAdapter(c5bVar);
        if (mqaVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View k = vocVar.k(i3, true);
        View view = new View(context);
        uub.h(wtb.d7, rtbVar, view);
        if (mqaVar == null) {
            this.d = null;
            addView(k, sye.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(sye.z(-1.0f), sye.z(1.0f / ol.p)));
            setBackgroundColor(wtb.v0(wtb.h5, rtbVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
            frameLayout.addView(k, sye.e(-1, 48, 48));
        }
        addView(vocVar, sye.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        voc vocVar = this.b;
        mqa mqaVar = this.e;
        c5b c5bVar = this.c;
        if (mqaVar == null) {
            c5bVar.i();
            vocVar.l(z);
            return;
        }
        ArrayList arrayList = c5bVar.i;
        ArrayList arrayList2 = c5bVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((bec) arrayList.get(i3)).A;
        }
        View currentView = vocVar.getCurrentView();
        if (currentView instanceof b5b) {
            i = ((b5b) currentView).d;
        } else {
            i = 0;
        }
        c5bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((bec) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            vocVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((bec) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            vocVar.setPosition(i6);
            vocVar.I();
            vocVar.l(false);
            mqaVar.s();
        } else if (!z) {
            vocVar.l(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ds7.A3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == ds7.E3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public lc9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof b5b)) {
            return null;
        }
        return ((b5b) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public voc getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        ds7 f = ds7.f(this.a);
        if (this.f == 0) {
            i = ds7.A3;
        } else {
            i = ds7.E3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        ds7 f = ds7.f(this.a);
        if (this.f == 0) {
            i = ds7.A3;
        } else {
            i = ds7.E3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(d25 d25Var) {
        View[] viewPages;
        if (d25Var != null) {
            c5b c5bVar = this.c;
            if (c5bVar.h != d25Var) {
                c5bVar.h = d25Var;
                voc vocVar = this.b;
                d25Var.c(vocVar);
                for (View view : vocVar.getViewPages()) {
                    if (view instanceof b5b) {
                        d25Var.b(((b5b) view).a);
                    }
                }
            }
        }
    }
}
