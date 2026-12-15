package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
public final class j9b extends LinearLayout implements ov7 {
    public final int a;
    public final ftc b;
    public final i9b c;
    public final FrameLayout d;
    public final iua e;
    public final long f;

    public j9b(Context context, int i, boolean z, long j, int i2, ayb aybVar, iua iuaVar) {
        super(context);
        ftc hg9Var;
        hg9 hg9Var2;
        int i3;
        this.e = iuaVar;
        this.a = i;
        this.f = j;
        setOrientation(1);
        if (iuaVar == null) {
            hg9Var = new ftc(context, null);
        } else {
            hg9Var = new hg9(context, aybVar, iuaVar);
        }
        ftc ftcVar = hg9Var;
        this.b = ftcVar;
        i9b i9bVar = new i9b(context, i, z, j, i2, aybVar);
        this.c = i9bVar;
        if (iuaVar == null) {
            hg9Var2 = null;
        } else {
            hg9Var2 = (hg9) ftcVar;
        }
        i9bVar.g = hg9Var2;
        ftcVar.setAdapter(i9bVar);
        if (iuaVar == null) {
            i3 = 3;
        } else {
            i3 = -2;
        }
        View l = ftcVar.l(i3, true);
        View view = new View(context);
        gzb.h(eyb.X6, aybVar, view);
        if (iuaVar == null) {
            this.d = null;
            addView(l, j3f.o(-1, 48));
            addView(view, new LinearLayout.LayoutParams(j3f.z(-1.0f), j3f.z(1.0f / bm.p)));
            setBackgroundColor(eyb.u0(eyb.b5, aybVar));
        } else {
            setClipChildren(false);
            setClipToPadding(false);
            FrameLayout frameLayout = new FrameLayout(context);
            this.d = frameLayout;
            frameLayout.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            frameLayout.addView(l, j3f.e(-1, 48, 48));
        }
        addView(ftcVar, j3f.o(-1, -1));
    }

    public final void a(boolean z) {
        int i;
        ftc ftcVar = this.b;
        iua iuaVar = this.e;
        i9b i9bVar = this.c;
        if (iuaVar == null) {
            i9bVar.i();
            ftcVar.m(z);
            return;
        }
        ArrayList arrayList = i9bVar.i;
        ArrayList arrayList2 = i9bVar.i;
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            i2 |= 1 << ((iic) arrayList.get(i3)).A;
        }
        View currentView = ftcVar.getCurrentView();
        if (currentView instanceof h9b) {
            i = ((h9b) currentView).d;
        } else {
            i = 0;
        }
        i9bVar.i();
        int i4 = 0;
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            i4 |= 1 << ((iic) arrayList2.get(i5)).A;
        }
        if (i2 != i4) {
            ftcVar.onTouchEvent(null);
            int i6 = 0;
            while (true) {
                if (i6 < arrayList2.size()) {
                    if (((iic) arrayList2.get(i6)).A == i) {
                        break;
                    }
                    i6++;
                } else {
                    i6 = 0;
                    break;
                }
            }
            ftcVar.setPosition(i6);
            ftcVar.J();
            ftcVar.m(false);
            iuaVar.s();
        } else if (!z) {
            ftcVar.m(false);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = sv7.C3;
        long j = this.f;
        if ((i == i3 && j == 0) || (i == sv7.G3 && j != 0 && ((Long) objArr[0]).longValue() == j)) {
            a(true);
        }
    }

    public eg9 getCurrentListView() {
        View currentView = this.b.getCurrentView();
        if (!(currentView instanceof h9b)) {
            return null;
        }
        return ((h9b) currentView).a;
    }

    public FrameLayout getTabsContainer() {
        return this.d;
    }

    public ftc getViewPager() {
        return this.b;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        a(false);
        sv7 f = sv7.f(this.a);
        if (this.f == 0) {
            i = sv7.C3;
        } else {
            i = sv7.G3;
        }
        f.b(this, i);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        int i;
        sv7 f = sv7.f(this.a);
        if (this.f == 0) {
            i = sv7.C3;
        } else {
            i = sv7.G3;
        }
        f.n(this, i);
        super.onDetachedFromWindow();
    }

    public void setGlassEngine(m45 m45Var) {
        View[] viewPages;
        if (m45Var != null) {
            i9b i9bVar = this.c;
            if (i9bVar.h != m45Var) {
                i9bVar.h = m45Var;
                ftc ftcVar = this.b;
                m45Var.c(ftcVar);
                for (View view : ftcVar.getViewPages()) {
                    if (view instanceof h9b) {
                        m45Var.b(((h9b) view).a);
                    }
                }
            }
        }
    }
}
